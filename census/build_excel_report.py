#!/usr/bin/env python3
"""
Builds a publication-grade multi-sheet Excel workbook (.xlsx) containing the full
empirical census data for all 169 analyzed GitHub Scala repositories and extended
analytical tables for ARFATECT (RD1, RD2, RD3).
"""
import os, re, json, zipfile, shutil, statistics, collections
import openpyxl
from openpyxl.styles import Font, PatternFill, Alignment, Border, Side
from openpyxl.utils import get_column_letter
from openpyxl.worksheet.table import Table, TableStyleInfo
from openpyxl.chart import BarChart, Reference

BASE_DIR = os.path.dirname(os.path.abspath(__file__))
IN_JSON  = os.path.join(BASE_DIR, "census_100plus.json")
OUT_XLSX = os.path.join(BASE_DIR, "ARFATECT_GitHub_Scala_Census_169_Repos.xlsx")

# Clean executive palette (navy header, soft slate/tint bands, subtle semantic fills)
NAVY      = "1B365D"
SLATE     = "2C5282"
SUB_HDR   = "D9E2EC"
ZEBRA     = "F7FAFC"
BORDER_C  = "CBD5E0"
GREEN_BG  = "E6F4EA"
AMBER_BG  = "FEF7E0"
RED_BG    = "FCE8E6"
WHITE     = "FFFFFF"

F_TITLE   = Font(name="Calibri", size=14, bold=True, color=NAVY)
F_SUB     = Font(name="Calibri", size=10, italic=True, color="4A5568")
F_SEC     = Font(name="Calibri", size=11, bold=True, color=NAVY)
F_HDR     = Font(name="Calibri", size=10, bold=True, color=WHITE)
F_BODY    = Font(name="Calibri", size=10, color="1A202C")
F_BOLD    = Font(name="Calibri", size=10, bold=True, color="1A202C")
F_LINK    = Font(name="Calibri", size=10, color="0563C1", underline="single")

FILL_HDR   = PatternFill("solid", fgColor=NAVY)
FILL_SUB   = PatternFill("solid", fgColor=SUB_HDR)
FILL_GREEN = PatternFill("solid", fgColor=GREEN_BG)
FILL_AMBER = PatternFill("solid", fgColor=AMBER_BG)
FILL_RED   = PatternFill("solid", fgColor=RED_BG)

THIN_SIDE  = Side(style="thin", color=BORDER_C)
MED_NAVY   = Side(style="medium", color=NAVY)
BDR_CELL   = Border(left=THIN_SIDE, right=THIN_SIDE, top=THIN_SIDE, bottom=THIN_SIDE)
BDR_TOTAL  = Border(top=MED_NAVY, bottom=MED_NAVY, left=THIN_SIDE, right=THIN_SIDE)

FMT_INT = "#,##0"
FMT_PCT = "0.0%"
FMT_DEC = "0.0"

def safe_frac(num, den):
    return (num / den) if den else 0.0

def add_excel_table(ws, name, ref, style_name="TableStyleMedium2"):
    tab = Table(displayName=name, ref=ref)
    tab.tableStyleInfo = TableStyleInfo(
        name=style_name, showFirstColumn=False, showLastColumn=False,
        showRowStripes=True, showColumnStripes=False
    )
    ws.add_table(tab)

def style_header_row(ws, row_idx, col_start, col_end):
    ws.row_dimensions[row_idx].height = 26
    for c in range(col_start, col_end + 1):
        cell = ws.cell(row=row_idx, column=c)
        cell.font = F_HDR
        cell.fill = FILL_HDR
        cell.alignment = Alignment(horizontal="center", vertical="center", wrap_text=True)

def auto_fit_columns(ws, min_w=10, max_w=42, overrides=None):
    overrides = overrides or {}
    for col_cells in ws.columns:
        col_letter = get_column_letter(col_cells[0].column)
        if col_letter in overrides:
            ws.column_dimensions[col_letter].width = overrides[col_letter]
            continue
        best = min_w
        for cell in col_cells:
            v = cell.value
            if v is None:
                continue
            s = str(v)
            if s.startswith("="):
                best = max(best, 13)
            else:
                # cap single long title strings in row 1-2
                if cell.row <= 2 and len(s) > 45:
                    continue
                best = max(best, min(len(s) + 3, max_w))
        ws.column_dimensions[col_letter].width = best

def classify_tier(pure_loc_pct):
    if pure_loc_pct >= 50.0:
        return "Tier A (>=50% Pure LOC)"
    elif pure_loc_pct >= 20.0:
        return "Tier B (20-50% Pure LOC)"
    else:
        return "Tier C (<20% Pure LOC)"

def classify_rd_suitability(r):
    d = r["derived"]
    s = r["stats"]
    pc = r["pkg_clustering"]
    pl = d["pure_loc_pct"]
    mloc = s["main_loc"]
    pure_loc_abs = r["main_loc_by_zone"].get("Z0_strictly_pure", 0) + r["main_loc_by_zone"].get("Z1_local_var_only", 0)
    ppkg = safe_frac(pc["pure_core_ge80"], pc["pkgs_ge3"]) * 100.0 if pc["pkgs_ge3"] else pl
    tp = d["test_pure_pct"] if d["test_pure_pct"] is not None else 0.0

    # RD1: Needs cohesive pure core (>=1,500 pure LOC OR >=45% pure LOC)
    if (pl >= 45.0 and pure_loc_abs >= 1000) or (pure_loc_abs >= 5000 and ppkg >= 25.0):
        rd1 = "High"
    elif pl >= 20.0 or pure_loc_abs >= 1000:
        rd1 = "Moderate"
    else:
        rd1 = "Low"

    # RD2: Sensitive to fraction of editable code in pure zones
    if pl >= 60.0 and tp >= 60.0:
        rd2 = "High"
    elif pl >= 35.0 and tp >= 45.0:
        rd2 = "Moderate"
    else:
        rd2 = "Low"

    # RD3: Strong whenever pure-core packages or pure LOC is substantial
    if (pl >= 50.0 and ppkg >= 45.0) or (pl >= 65.0):
        rd3 = "High"
    elif pl >= 25.0 or ppkg >= 25.0:
        rd3 = "Moderate"
    else:
        rd3 = "Low"
    return rd1, rd2, rd3

def dominant_impurity(r):
    s = r["stats"]
    mf = s["main_files"] or 1
    if r["derived"]["pure_loc_pct"] >= 80.0:
        return "Predominantly Pure (>=80% LOC)"
    scores = {
        "Exceptions (try/catch/throw)": s.get("main_exc_files", 0) / mf,
        "OS/File/Net/SQL I/O":          s.get("main_io_files", 0) / mf,
        "Mutable Collections/Arrays":   s.get("main_mut_coll_files", 0) / mf,
        "Concurrency/Threads/Actors":   s.get("main_conc_files", 0) / mf,
        "Global Object Mutable State":  s.get("main_global_mut_files", 0) / mf,
    }
    top_k, top_v = max(scores.items(), key=lambda kv: kv[1])
    return top_k if top_v > 0 else "Instance Vars Only"

def main():
    data = json.load(open(IN_JSON))
    repos = data["repos"]
    meta  = data["meta"]
    n_repos = len(repos)

    wb = openpyxl.Workbook()
    # Create all 7 sheets in logical reading order
    ws_sum  = wb.active
    ws_sum.title = "Executive_Summary"
    ws_all  = wb.create_sheet("All_169_Repos")
    ws_dom  = wb.create_sheet("Domain_Analysis")
    ws_deep = wb.create_sheet("Extended_Deep_Dive")
    ws_rd   = wb.create_sheet("ARFATECT_RD_Mapping")
    ws_excl = wb.create_sheet("Excluded_And_Skipped")
    ws_meth = wb.create_sheet("Methodology_And_Definitions")

    for ws in wb.worksheets:
        ws.views.sheetView[0].showGridLines = True

    # =========================================================================
    # SHEET 2: All_169_Repos (populate first so Executive_Summary formulas point here!)
    # =========================================================================
    ws_all["A1"] = f"Complete Empirical Dataset: {n_repos} Real-World GitHub Scala Repositories (ARFATECT Study 1)"
    ws_all["A1"].font = F_TITLE
    ws_all["A2"] = "Sorted by GitHub stars descending. Every percentage is stored as an exact decimal fraction (0.0–1.0) formatted as 0.0%. Native Excel Table supports filtering and sorting."
    ws_all["A2"].font = F_SUB

    all_headers = [
        "Rank", "Repository", "GitHub_URL", "Commit_SHA", "Stars", "Domain", "Scala3",
        "ARFATECT_Tier", "RD1_Suitability", "RD2_Suitability", "RD3_Suitability", "Dominant_Impurity",
        "Main_Files", "Main_LOC", "Test_Files", "Test_LOC", "Skipped_Fixtures",
        "Files_Z0_Pure", "Files_Z1_LocVar", "Files_Z2_MutInst", "Files_Z3_ConcGlobIO", "Files_Z0_Z1_Pct",
        "LOC_Z0_Pure", "LOC_Z1_LocVar", "LOC_Z2_MutInst", "LOC_Z3_ConcGlobIO",
        "LOC_Z0_Pct", "LOC_Z0_Z1_Pct", "LOC_Z2_Pct", "LOC_Z3_Pct", "Conc_Gap_pp",
        "GlobMut_Files_Pct", "MutColl_Files_Pct", "Conc_Files_Pct", "IO_Files_Pct", "Exc_Files_Pct",
        "Defs_Total", "Defs_Pure_Pct", "Defs_LocVar_Pct", "Defs_Impure_Pct",
        "Local_Vars", "Instance_Vars", "Global_Vars", "Global_Mut_Colls",
        "Pkgs_GE3", "Pkgs_PureCore_GE80", "Pkgs_Mixed_20_80", "Pkgs_Impure_LE20", "PureCore_Pkg_Pct",
        "Test_Z0_Z1_Pct", "Test_Z2_Pct", "Test_Z3_Pct"
    ]
    HDR_ROW = 4
    for idx, h in enumerate(all_headers, start=1):
        ws_all.cell(row=HDR_ROW, column=idx, value=h)
    style_header_row(ws_all, HDR_ROW, 1, len(all_headers))

    for rank, r in enumerate(repos, start=1):
        row = HDR_ROW + rank
        s  = r["stats"]
        mz = r["main_zones"]
        ml = r["main_loc_by_zone"]
        tz = r["test_zones"]
        pc = r["pkg_clustering"]
        d  = r["derived"]

        mf   = s["main_files"] or 1
        mloc = s["main_loc"] or 1
        tf   = s.get("test_files", 0)
        dt   = s.get("defs_total", 0) or 1
        pk_n = pc["pkgs_ge3"]

        fz0 = mz.get("Z0_strictly_pure", 0)
        fz1 = mz.get("Z1_local_var_only", 0)
        fz2 = mz.get("Z2_mut_coll_inst", 0)
        fz3 = mz.get("Z3_conc_global_io", 0)

        lz0 = ml.get("Z0_strictly_pure", 0)
        lz1 = ml.get("Z1_local_var_only", 0)
        lz2 = ml.get("Z2_mut_coll_inst", 0)
        lz3 = ml.get("Z3_conc_global_io", 0)

        tz01 = tz.get("Z0_strictly_pure", 0) + tz.get("Z1_local_var_only", 0)
        tz2  = tz.get("Z2_mut_coll_inst", 0)
        tz3  = tz.get("Z3_conc_global_io", 0)

        tier = classify_tier(d["pure_loc_pct"])
        rd1, rd2, rd3 = classify_rd_suitability(r)
        dom_imp = dominant_impurity(r)

        f_z01_frac = safe_frac(fz0 + fz1, mf)
        l_z01_frac = safe_frac(lz0 + lz1, mloc)
        conc_gap_pp = round((f_z01_frac - l_z01_frac) * 100.0, 1)

        vals = [
            rank, r["full_name"], f"https://github.com/{r['full_name']}", r["sha"], r["stars"], r["domain"],
            "Yes" if r["scala3"] else "No", tier, rd1, rd2, rd3, dom_imp,
            s["main_files"], s["main_loc"], tf, s.get("test_loc", 0), s.get("skipped_files", 0),
            fz0, fz1, fz2, fz3, f_z01_frac,
            lz0, lz1, lz2, lz3,
            safe_frac(lz0, mloc), l_z01_frac, safe_frac(lz2, mloc), safe_frac(lz3, mloc), conc_gap_pp,
            safe_frac(s.get("main_global_mut_files", 0), mf),
            safe_frac(s.get("main_mut_coll_files", 0), mf),
            safe_frac(s.get("main_conc_files", 0), mf),
            safe_frac(s.get("main_io_files", 0), mf),
            safe_frac(s.get("main_exc_files", 0), mf),
            s.get("defs_total", 0),
            safe_frac(s.get("defs_pure", 0), dt),
            safe_frac(s.get("defs_local_var", 0), dt),
            safe_frac(s.get("defs_impure", 0), dt),
            s.get("local_vars", 0), s.get("instance_vars", 0), s.get("global_vars", 0), s.get("global_mut_colls", 0),
            pk_n, pc["pure_core_ge80"], pc["mixed_20_80"], pc["impure_shell_le20"],
            safe_frac(pc["pure_core_ge80"], pk_n) if pk_n else None,
            safe_frac(tz01, tf) if tf >= 5 else None,
            safe_frac(tz2, tf) if tf >= 5 else None,
            safe_frac(tz3, tf) if tf >= 5 else None,
        ]
        for c_i, val in enumerate(vals, start=1):
            cell = ws_all.cell(row=row, column=c_i, value=val)
            cell.font = F_BODY
            if c_i == 3:
                cell.hyperlink = val
                cell.font = F_LINK

        # Apply number formatting
        int_cols = [1, 5, 13, 14, 15, 16, 17, 18, 19, 20, 21, 23, 24, 25, 26, 37, 41, 42, 43, 44, 45, 46, 47, 48]
        pct_cols = [22, 27, 28, 29, 30, 32, 33, 34, 35, 36, 38, 39, 40, 49, 50, 51, 52]
        for ci in int_cols:
            ws_all.cell(row=row, column=ci).number_format = FMT_INT
        for ci in pct_cols:
            if ws_all.cell(row=row, column=ci).value is not None:
                ws_all.cell(row=row, column=ci).number_format = FMT_PCT
        ws_all.cell(row=row, column=31).number_format = "+0.0;-0.0;0.0"

        # Subtle color cues for Tier and RD suitability
        tier_cell = ws_all.cell(row=row, column=8)
        tier_cell.fill = FILL_GREEN if tier.startswith("Tier A") else (FILL_AMBER if tier.startswith("Tier B") else FILL_RED)
        for ci in (9, 10, 11):
            c = ws_all.cell(row=row, column=ci)
            c.alignment = Alignment(horizontal="center")
            c.fill = FILL_GREEN if c.value == "High" else (FILL_AMBER if c.value == "Moderate" else FILL_RED)

    LAST_REPO_ROW = HDR_ROW + n_repos
    LAST_COL_LTR  = get_column_letter(len(all_headers))
    add_excel_table(ws_all, "TblAllRepos", f"A{HDR_ROW}:{LAST_COL_LTR}{LAST_REPO_ROW}")
    ws_all.freeze_panes = "C5"
    auto_fit_columns(ws_all, min_w=11, max_w=34, overrides={"A": 7, "B": 32, "C": 36, "D": 11, "F": 26, "H": 24, "L": 28})

    # Helper column letters on All_169_Repos for live Excel formulas
    # Verify exact column mapping:
    col_map = {h: get_column_letter(i + 1) for i, h in enumerate(all_headers)}
    R0, R1 = HDR_ROW + 1, LAST_REPO_ROW
    def rng(col_name):
        L = col_map[col_name]
        return f"All_169_Repos!${L}${R0}:${L}${R1}"

    # =========================================================================
    # SHEET 1: Executive_Summary (Live Excel Formulas + Bar Chart)
    # =========================================================================
    ws_sum["A1"] = "ARFATECT Study 1 — Empirical Census of Mutation & Pure Functional Cores Across 169 GitHub Scala Repositories"
    ws_sum["A1"].font = F_TITLE
    ws_sum["A2"] = "Generated directly from shallow clones of GitHub's top non-fork, non-archived Scala repositories (<=350 MB, >=10 production .scala files). All summary metrics are dynamically computed via Excel formulas from 'All_169_Repos'."
    ws_sum["A2"].font = F_SUB

    # Table 1.1: Study Overview
    ws_sum["A4"] = "Table 1.1 — Corpus & Sampling Overview"
    ws_sum["A4"].font = F_SEC
    t11_headers = ["Metric", "Value", "Notes"]
    for i, h in enumerate(t11_headers, 1):
        ws_sum.cell(row=5, column=i, value=h)
    style_header_row(ws_sum, 5, 1, 3)

    t11_rows = [
        ("Valid Analyzed Repositories",          f"=COUNTA({rng('Repository')})",            "Top GitHub non-fork Scala repos (<=350 MB, >=10 production .scala files)"),
        ("Repositories Supporting Scala 3",      f'=COUNTIF({rng("Scala3")},"Yes")',         "Detected via scala-3 source dirs or 3.x.y build configs"),
        ("Scala 2-Only Repositories",            f'=COUNTIF({rng("Scala3")},"No")',          "Legacy Scala 2.12/2.13 repositories"),
        ("Total Production Files (main)",        f"=SUM({rng('Main_Files')})",               "Excludes test, sbt-test, benchmark, resources, docs"),
        ("Total Production LOC (non-blank)",     f"=SUM({rng('Main_LOC')})",                 "Comment-stripped and string-stripped non-blank lines"),
        ("Total Production Methods (def)",       f"=SUM({rng('Defs_Total')})",               "Concrete (non-abstract) def declarations in main files"),
        ("Total Production Packages (>=3 files)",f"=SUM({rng('Pkgs_GE3')})",                 "Packages with at least 3 production files for clustering analysis"),
        ("Total Test Files (src/test)",          f"=SUM({rng('Test_Files')})",               "Unit/spec/integration test files across corpus"),
        ("Total Test LOC (non-blank)",           f"=SUM({rng('Test_LOC')})",                 "Non-blank test lines analyzed"),
        ("Excluded Mega-Repos (>350 MB)",        len(meta.get("skipped_over_350mb", [])),    "Documented transparently in 'Excluded_And_Skipped'"),
        ("Skipped Candidates (<10 files/error)", meta.get("skipped_candidates", 0),          "16 with <10 Scala main files; 2 clone errors"),
    ]
    for idx, (m, val, note) in enumerate(t11_rows, start=6):
        ws_sum.cell(row=idx, column=1, value=m).font = F_BOLD
        c2 = ws_sum.cell(row=idx, column=2, value=val)
        c2.font = F_BODY; c2.number_format = FMT_INT; c2.alignment = Alignment(horizontal="right")
        ws_sum.cell(row=idx, column=3, value=note).font = F_BODY
    add_excel_table(ws_sum, "TblOverview", "A5:C16")

    # Table 1.2: Corpus-Wide Aggregates
    ws_sum["A18"] = "Table 1.2 — Corpus-Wide Purity & Mutation Breakdown (All 169 Repositories Combined)"
    ws_sum["A18"].font = F_SEC
    t12_headers = ["Granularity", "Total Units", "Z0: Strictly Pure", "Z1: Local-var Only", "Z0+Z1 (Pure/SSA)", "Z2: MutColl/InstVar", "Z3: Conc/Global/IO"]
    for i, h in enumerate(t12_headers, 1):
        ws_sum.cell(row=19, column=i, value=h)
    style_header_row(ws_sum, 19, 1, 7)

    t12_rows = [
        ("Production Files", f"=SUM({rng('Main_Files')})",
         f"=SUM({rng('Files_Z0_Pure')})/B20", f"=SUM({rng('Files_Z1_LocVar')})/B20",
         f"=(SUM({rng('Files_Z0_Pure')})+SUM({rng('Files_Z1_LocVar')}))/B20",
         f"=SUM({rng('Files_Z2_MutInst')})/B20", f"=SUM({rng('Files_Z3_ConcGlobIO')})/B20"),
        ("Production LOC", f"=SUM({rng('Main_LOC')})",
         f"=SUM({rng('LOC_Z0_Pure')})/B21", f"=SUM({rng('LOC_Z1_LocVar')})/B21",
         f"=(SUM({rng('LOC_Z0_Pure')})+SUM({rng('LOC_Z1_LocVar')}))/B21",
         f"=SUM({rng('LOC_Z2_MutInst')})/B21", f"=SUM({rng('LOC_Z3_ConcGlobIO')})/B21"),
        ("Production Packages (>=3 files)", f"=SUM({rng('Pkgs_GE3')})",
         None, None, f"=SUM({rng('Pkgs_PureCore_GE80')})/B22",
         f"=SUM({rng('Pkgs_Mixed_20_80')})/B22", f"=SUM({rng('Pkgs_Impure_LE20')})/B22"),
    ]
    for off, row_vals in enumerate(t12_rows):
        r_i = 20 + off
        for c_i, val in enumerate(row_vals, 1):
            cell = ws_sum.cell(row=r_i, column=c_i, value=val if val is not None else "—")
            cell.font = F_BOLD if c_i in (1, 5) else F_BODY
            if c_i == 2:
                cell.number_format = FMT_INT
            elif c_i >= 3 and val is not None:
                cell.number_format = FMT_PCT
            elif val is None:
                cell.alignment = Alignment(horizontal="center")
    # Add Test Files and Methods rows from exact corpus totals
    tot_d = data["corpus_totals"]
    tot_tz = data["corpus_test_zones"]
    tf_tot = tot_d["test_files"]
    ws_sum.cell(row=23, column=1, value="Test Files (src/test)").font = F_BOLD
    ws_sum.cell(row=23, column=2, value=f"=SUM({rng('Test_Files')})").number_format = FMT_INT
    ws_sum.cell(row=23, column=3, value=safe_frac(tot_tz.get("Z0_strictly_pure",0), tf_tot)).number_format = FMT_PCT
    ws_sum.cell(row=23, column=4, value=safe_frac(tot_tz.get("Z1_local_var_only",0), tf_tot)).number_format = FMT_PCT
    ws_sum.cell(row=23, column=5, value=safe_frac(tot_tz.get("Z0_strictly_pure",0)+tot_tz.get("Z1_local_var_only",0), tf_tot)).number_format = FMT_PCT
    ws_sum.cell(row=23, column=5).font = F_BOLD
    ws_sum.cell(row=23, column=6, value=safe_frac(tot_tz.get("Z2_mut_coll_inst",0), tf_tot)).number_format = FMT_PCT
    ws_sum.cell(row=23, column=7, value=safe_frac(tot_tz.get("Z3_conc_global_io",0), tf_tot)).number_format = FMT_PCT

    td_tot = tot_d["defs_total"]
    ws_sum.cell(row=24, column=1, value="Production Methods (def, lexical)").font = F_BOLD
    ws_sum.cell(row=24, column=2, value=f"=SUM({rng('Defs_Total')})").number_format = FMT_INT
    ws_sum.cell(row=24, column=3, value=safe_frac(tot_d["defs_pure"], td_tot)).number_format = FMT_PCT
    ws_sum.cell(row=24, column=4, value=safe_frac(tot_d["defs_local_var"], td_tot)).number_format = FMT_PCT
    ws_sum.cell(row=24, column=5, value=safe_frac(tot_d["defs_pure"]+tot_d["defs_local_var"], td_tot)).number_format = FMT_PCT
    ws_sum.cell(row=24, column=5).font = F_BOLD
    ws_sum.cell(row=24, column=6, value="—").alignment = Alignment(horizontal="center")
    ws_sum.cell(row=24, column=7, value=safe_frac(tot_d["defs_impure"], td_tot)).number_format = FMT_PCT
    add_excel_table(ws_sum, "TblCorpusAgg", "A19:G24")

    # Table 1.3: Per-Repository Distribution Quantiles (Live Excel Formulas)
    ws_sum["A26"] = "Table 1.3 — Per-Repository Distribution Quantiles (N = 169 Repositories; Test Suite n = 158)"
    ws_sum["A26"].font = F_SEC
    t13_headers = ["Per-Repository Metric", "Mean", "P10", "P25", "Median", "P75", "P90"]
    for i, h in enumerate(t13_headers, 1):
        ws_sum.cell(row=27, column=i, value=h)
    style_header_row(ws_sum, 27, 1, 7)

    q_specs = [
        ("Pure + Local-var Files (%)",   rng("Files_Z0_Z1_Pct")),
        ("Pure + Local-var LOC (%)",     rng("LOC_Z0_Z1_Pct")),
        ("Strict Pure (Z0) LOC (%)",     rng("LOC_Z0_Pct")),
        ("Z2 MutColl / InstVar LOC (%)", rng("LOC_Z2_Pct")),
        ("Z3 Conc / Global / IO LOC (%)",rng("LOC_Z3_Pct")),
        ("Files w/ Global Mutable (%)",  rng("GlobMut_Files_Pct")),
        ("Pure + Local-var Tests (%)",   rng("Test_Z0_Z1_Pct")),
    ]
    for idx, (lbl, r_str) in enumerate(q_specs, start=28):
        ws_sum.cell(row=idx, column=1, value=lbl).font = F_BOLD
        formulas = [
            f"=AVERAGE({r_str})",
            f"=PERCENTILE({r_str},0.1)",
            f"=PERCENTILE({r_str},0.25)",
            f"=MEDIAN({r_str})",
            f"=PERCENTILE({r_str},0.75)",
            f"=PERCENTILE({r_str},0.9)",
        ]
        for ci, fm in enumerate(formulas, start=2):
            c = ws_sum.cell(row=idx, column=ci, value=fm)
            c.number_format = FMT_PCT
            c.font = F_BOLD if ci == 5 else F_BODY
    add_excel_table(ws_sum, "TblQuantiles", "A27:G34")

    # Table 1.4: 5-Bucket Purity Histogram (Live COUNTIFS Formulas)
    ws_sum["A36"] = "Table 1.4 — Histogram of Repositories by Pure + Local-var Production LOC (%)"
    ws_sum["A36"].font = F_SEC
    for i, h in enumerate(["Purity Bucket (Pure + Local-var LOC %)", "Repo Count", "Share of 169 Repos", "Interpretation"], 1):
        ws_sum.cell(row=37, column=i, value=h)
    style_header_row(ws_sum, 37, 1, 4)

    lr = rng("LOC_Z0_Z1_Pct")
    hist_rows = [
        ("<20% (>=80% mutable/IO)",      f'=COUNTIF({lr},"<0.2")',                      "Worst-case heavy mutable/concurrent/IO engines"),
        ("20% - 40%",                    f'=COUNTIFS({lr},">=0.2",{lr},"<0.4")',        "Mixed architecture; partial promotion + M1 carving needed"),
        ("40% - 60%",                    f'=COUNTIFS({lr},">=0.4",{lr},"<0.6")',        "Balanced functional core + imperative/IO shell"),
        ("60% - 80%",                    f'=COUNTIFS({lr},">=0.6",{lr},"<0.8")',        "Strong functional core; high RD1/RD2/RD3 yield"),
        (">=80% (predominantly pure)",   f'=COUNTIF({lr},">=0.8")',                     "Ideal ARFATECT target; minimal boundary holes"),
    ]
    for idx, (b_lbl, fm, interp) in enumerate(hist_rows, start=38):
        ws_sum.cell(row=idx, column=1, value=b_lbl).font = F_BOLD
        c2 = ws_sum.cell(row=idx, column=2, value=fm); c2.number_format = FMT_INT
        c3 = ws_sum.cell(row=idx, column=3, value=f"=B{idx}/$B$6"); c3.number_format = FMT_PCT
        ws_sum.cell(row=idx, column=4, value=interp).font = F_BODY
    add_excel_table(ws_sum, "TblHistogram", "A37:D42")

    # Table 1.5: var Scope & Impurity Construct Breakdown
    ws_sum["A44"] = "Table 1.5 — Mutation Scope (var Declarations) & Impurity Drivers Across 82,719 Production Files"
    ws_sum["A44"].font = F_SEC
    for i, h in enumerate(["Construct / Scope Category", "Count", "Share", "ARFATECT Handling Strategy"], 1):
        ws_sum.cell(row=45, column=i, value=h)
    style_header_row(ws_sum, 45, 1, 4)

    t15_rows = [
        ("Local var (inside def bodies)",          f"=SUM({rng('Local_Vars')})",       f"=B46/(SUM({rng('Local_Vars')})+SUM({rng('Instance_Vars')})+SUM({rng('Global_Vars')}))", "Direct SSA / state-passing normalization (Zone 1)"),
        ("Instance var (inside class/trait)",      f"=SUM({rng('Instance_Vars')})",    f"=B47/(SUM({rng('Local_Vars')})+SUM({rng('Instance_Vars')})+SUM({rng('Global_Vars')}))", "Encapsulated object state; McCarthy log or boundary hole"),
        ("Global object-level var",                f"=SUM({rng('Global_Vars')})",      f"=B48/(SUM({rng('Local_Vars')})+SUM({rng('Instance_Vars')})+SUM({rng('Global_Vars')}))", "Rare (3.6% of vars); isolate via boundary holes"),
        ("Global object-level mutable collections",f"=SUM({rng('Global_Mut_Colls')})", f"=B49/SUM({rng('Main_Files')})",                                                             "Only 1,226 across 82,719 files (~1.5% ratio)"),
        ("Files with Exceptions (try/catch/throw)",tot_d["main_exc_files"],            f"=B50/SUM({rng('Main_Files')})",                                                             "Top syntactic barrier (18.2%); normalize pure throws to Either"),
        ("Files with OS/File/Net/SQL I/O",         tot_d["main_io_files"],             f"=B51/SUM({rng('Main_Files')})",                                                             "Boundary holes + recorded models (Class M1)"),
        ("Files with Mutable Collections/Arrays",  tot_d["main_mut_coll_files"],       f"=B52/SUM({rng('Main_Files')})",                                                             "Sparse McCarthy write-log (<=20 writes) or carved hole"),
        ("Files with Concurrency/Actors/Locks",    tot_d["main_conc_files"],           f"=B53/SUM({rng('Main_Files')})",                                                             "Unliftable -> isolate at shell or fallback to Unknown"),
        ("Files with Any Global Mutable State",    tot_d["main_global_mut_files"],     f"=B54/SUM({rng('Main_Files')})",                                                             "Only 2.0% of all production Scala files"),
    ]
    for idx, (lbl, cnt, sh, strat) in enumerate(t15_rows, start=46):
        ws_sum.cell(row=idx, column=1, value=lbl).font = F_BOLD
        c2 = ws_sum.cell(row=idx, column=2, value=cnt); c2.number_format = FMT_INT
        c3 = ws_sum.cell(row=idx, column=3, value=sh); c3.number_format = FMT_PCT
        ws_sum.cell(row=idx, column=4, value=strat).font = F_BODY
    add_excel_table(ws_sum, "TblVarImpurity", "A45:D54")

    # Add Native Excel Bar Chart for Table 1.4 Histogram (strict ECMA-376 / Apple Numbers safe)
    ch1 = BarChart()
    ch1.type = "col"
    ch1.grouping = "clustered"
    ch1.varyColors = False
    ch1.style = 10
    ch1.title = "Distribution of 169 Scala Repos by Pure+LocVar LOC %"
    ch1.x_axis.axPos = "b"
    ch1.y_axis.axPos = "l"
    ch1.x_axis.delete = False
    ch1.y_axis.delete = False
    ch1.x_axis.tickLblPos = "nextTo"
    ch1.y_axis.tickLblPos = "nextTo"
    ch1.y_axis.title = "Number of Repositories"
    ch1.x_axis.title = "Pure + Local-var LOC Bucket"
    ch1.legend = None
    data_ref = Reference(ws_sum, min_col=2, min_row=37, max_row=42)
    cats_ref = Reference(ws_sum, min_col=1, min_row=38, max_row=42)
    ch1.add_data(data_ref, titles_from_data=True)
    ch1.set_categories(cats_ref)
    ch1.width = 16
    ch1.height = 10
    ws_sum.add_chart(ch1, "F36")

    ws_sum.freeze_panes = "A4"
    auto_fit_columns(ws_sum, min_w=13, max_w=46, overrides={"A": 40, "B": 15, "C": 16, "D": 48, "E": 17, "F": 18, "G": 18})

    # =========================================================================
    # SHEET 3: Domain_Analysis (Domain Breakdown + Scala 3 vs Scala 2 + Chart)
    # =========================================================================
    ws_dom["A1"] = "Extended Analysis by Architectural Domain and Scala Version (N = 169 Repositories)"
    ws_dom["A1"].font = F_TITLE
    ws_dom["A2"] = "Domains sorted descending by median Pure + Local-var production LOC %. Package purity aggregates all packages with >=3 main files."
    ws_dom["A2"].font = F_SUB

    ws_dom["A4"] = "Table 3.1 — Purity, Mutation, Package Cores, and Tests by Architectural Domain"
    ws_dom["A4"].font = F_SEC
    dom_hdrs = [
        "Domain", "Repos", "Main_Files", "Main_LOC", "Mean_Pure_LOC", "Med_Pure_LOC",
        "PureCore_Pkgs_Pct", "Med_Pure_Files", "Med_Z2_LOC", "Med_Z3_LOC", "Med_GlobMut_Files",
        "Med_Pure_Tests", "Local_Vars", "Inst_Vars", "Global_Vars"
    ]
    for i, h in enumerate(dom_hdrs, 1):
        ws_dom.cell(row=5, column=i, value=h)
    style_header_row(ws_dom, 5, 1, len(dom_hdrs))

    dom_groups = collections.defaultdict(list)
    for r in repos:
        dom_groups[r["domain"]].append(r)
    dom_sorted = sorted(dom_groups.items(), key=lambda kv: -statistics.median([x["derived"]["pure_loc_pct"] for x in kv[1]]))

    for idx, (dom, rlist) in enumerate(dom_sorted, start=6):
        m_files = sum(x["stats"]["main_files"] for x in rlist)
        m_loc   = sum(x["stats"]["main_loc"] for x in rlist)
        mean_pl = statistics.mean([x["derived"]["pure_loc_pct"] for x in rlist]) / 100.0
        med_pl  = statistics.median([x["derived"]["pure_loc_pct"] for x in rlist]) / 100.0
        med_pf  = statistics.median([x["derived"]["pure_file_pct"] for x in rlist]) / 100.0
        med_z2  = statistics.median([x["derived"]["z2_loc_pct"] for x in rlist]) / 100.0
        med_z3  = statistics.median([x["derived"]["z3_loc_pct"] for x in rlist]) / 100.0
        med_gm  = statistics.median([x["derived"]["glob_mut_file_pct"] for x in rlist]) / 100.0
        pk_tot  = sum(x["pkg_clustering"]["pkgs_ge3"] for x in rlist)
        pk_pure = safe_frac(sum(x["pkg_clustering"]["pure_core_ge80"] for x in rlist), pk_tot)
        tvals   = [x["derived"]["test_pure_pct"] for x in rlist if x["derived"]["test_pure_pct"] is not None]
        med_tp  = (statistics.median(tvals) / 100.0) if tvals else None
        lv = sum(x["stats"]["local_vars"] for x in rlist)
        iv = sum(x["stats"]["instance_vars"] for x in rlist)
        gv = sum(x["stats"]["global_vars"] for x in rlist)

        row_v = [dom, len(rlist), m_files, m_loc, mean_pl, med_pl, pk_pure, med_pf, med_z2, med_z3, med_gm, med_tp, lv, iv, gv]
        for ci, val in enumerate(row_v, 1):
            c = ws_dom.cell(row=idx, column=ci, value=val)
            c.font = F_BOLD if ci in (1, 6) else F_BODY
            if ci in (2, 3, 4, 13, 14, 15): c.number_format = FMT_INT
            elif ci >= 5 and ci <= 12 and val is not None: c.number_format = FMT_PCT
    LAST_DOM_ROW = 5 + len(dom_sorted)
    add_excel_table(ws_dom, "TblDomains", f"A5:O{LAST_DOM_ROW}")

    # Table 3.2: Scala 3 vs Scala 2-Only Comparison (keep Delta row cleanly outside Table autoFilter)
    s3_start = LAST_DOM_ROW + 3
    ws_dom.cell(row=s3_start, column=1, value="Table 3.2 — Scala 3 vs. Scala 2-Only Cohort Comparison").font = F_SEC
    s3_hdrs = ["Cohort", "Repos", "Main_LOC", "Mean_Pure_LOC", "Med_Pure_LOC", "Med_Pure_Files", "Med_GlobMut_Files", "PureCore_Pkgs_Pct", "Med_Pure_Tests"]
    for i, h in enumerate(s3_hdrs, 1):
        ws_dom.cell(row=s3_start + 1, column=i, value=h)
    style_header_row(ws_dom, s3_start + 1, 1, len(s3_hdrs))

    for off, (flag, lbl) in enumerate([(True, "Supports Scala 3"), (False, "Scala 2 Only")]):
        rlist = [x for x in repos if x["scala3"] is flag]
        r_i = s3_start + 2 + off
        pk_t = sum(x["pkg_clustering"]["pkgs_ge3"] for x in rlist)
        tvals = [x["derived"]["test_pure_pct"] for x in rlist if x["derived"]["test_pure_pct"] is not None]
        vals = [
            lbl, len(rlist), sum(x["stats"]["main_loc"] for x in rlist),
            statistics.mean([x["derived"]["pure_loc_pct"] for x in rlist]) / 100.0,
            statistics.median([x["derived"]["pure_loc_pct"] for x in rlist]) / 100.0,
            statistics.median([x["derived"]["pure_file_pct"] for x in rlist]) / 100.0,
            statistics.median([x["derived"]["glob_mut_file_pct"] for x in rlist]) / 100.0,
            safe_frac(sum(x["pkg_clustering"]["pure_core_ge80"] for x in rlist), pk_t),
            statistics.median(tvals) / 100.0 if tvals else None,
        ]
        for ci, val in enumerate(vals, 1):
            c = ws_dom.cell(row=r_i, column=ci, value=val)
            c.font = F_BOLD if ci in (1, 5) else F_BODY
            if ci in (2, 3): c.number_format = FMT_INT
            elif ci >= 4 and val is not None: c.number_format = FMT_PCT
    add_excel_table(ws_dom, "TblScalaCohort", f"A{s3_start+1}:I{s3_start+3}")

    # Delta summary row cleanly outside autoFilter range (standard formats for Numbers compatibility)
    d_row = s3_start + 4
    ws_dom.cell(row=d_row, column=1, value="Delta (Scala 3 minus Scala 2)").font = F_BOLD
    ws_dom.cell(row=d_row, column=1).fill = FILL_SUB
    ws_dom.cell(row=d_row, column=2, value=f"=B{s3_start+2}-B{s3_start+3}").number_format = FMT_INT
    ws_dom.cell(row=d_row, column=2).font = F_BOLD; ws_dom.cell(row=d_row, column=2).fill = FILL_SUB
    ws_dom.cell(row=d_row, column=3, value=f"=C{s3_start+2}-C{s3_start+3}").number_format = FMT_INT
    ws_dom.cell(row=d_row, column=3).font = F_BOLD; ws_dom.cell(row=d_row, column=3).fill = FILL_SUB
    for ci in range(4, 10):
        L = get_column_letter(ci)
        c = ws_dom.cell(row=d_row, column=ci, value=f"={L}{s3_start+2}-{L}{s3_start+3}")
        c.number_format = FMT_PCT; c.font = F_BOLD; c.fill = FILL_SUB

    # Domain Column Chart: contiguous 2-column reference (F:G) with strict ECMA-376 axes
    ch2 = BarChart()
    ch2.type = "col"
    ch2.grouping = "clustered"
    ch2.varyColors = False
    ch2.style = 10
    ch2.title = "Median Pure+LocVar LOC % & Pure-Core Package % by Domain"
    ch2.x_axis.axPos = "b"
    ch2.y_axis.axPos = "l"
    ch2.x_axis.delete = False
    ch2.y_axis.delete = False
    ch2.x_axis.tickLblPos = "nextTo"
    ch2.y_axis.tickLblPos = "nextTo"
    ch2.x_axis.title = "Architectural Domain"
    ch2.y_axis.title = "Percentage"
    data_ref_dom = Reference(ws_dom, min_col=6, max_col=7, min_row=5, max_row=LAST_DOM_ROW)
    cats_ref2 = Reference(ws_dom, min_col=1, min_row=6, max_row=LAST_DOM_ROW)
    ch2.add_data(data_ref_dom, titles_from_data=True)
    ch2.set_categories(cats_ref2)
    ch2.width = 22; ch2.height = 11
    ws_dom.add_chart(ch2, f"A{d_row + 2}")

    ws_dom.freeze_panes = "A6"
    auto_fit_columns(ws_dom, min_w=12, max_w=32, overrides={"A": 30})

    # =========================================================================
    # SHEET 4: Extended_Deep_Dive (4 Top-20 Analytical Tables)
    # =========================================================================
    ws_deep["A1"] = "Extended Repository Deep-Dive Tables (Substantial Repositories >= 1,000 Production LOC)"
    ws_deep["A1"].font = F_TITLE
    ws_deep["A2"] = "Highlights the purest cores, the >=80% mutable/IO tail, the largest file-vs-LOC concentration gaps, and the top global-mutable-state repos."
    ws_deep["A2"].font = F_SUB

    big_repos = [r for r in repos if r["stats"]["main_loc"] >= 1000]

    def write_top20_table(start_row, title, tbl_name, subset, extra_col_hdr, extra_fn, extra_fmt):
        ws_deep.cell(row=start_row, column=1, value=title).font = F_SEC
        hdrs = ["#", "Repository", "Domain", "Scala3", "Main_Files", "Main_LOC", "Pure_Files_Pct", "Pure_LOC_Pct", "Z2_LOC_Pct", "Z3_LOC_Pct", "GlobMut_Pct", extra_col_hdr]
        hrow = start_row + 1
        for i, h in enumerate(hdrs, 1):
            ws_deep.cell(row=hrow, column=i, value=h)
        style_header_row(ws_deep, hrow, 1, len(hdrs))
        for k, r in enumerate(subset, 1):
            rr = hrow + k
            s = r["stats"]; d = r["derived"]
            vals = [
                k, r["full_name"], r["domain"], "Yes" if r["scala3"] else "No",
                s["main_files"], s["main_loc"],
                d["pure_file_pct"]/100.0, d["pure_loc_pct"]/100.0,
                d["z2_loc_pct"]/100.0, d["z3_loc_pct"]/100.0, d["glob_mut_file_pct"]/100.0,
                extra_fn(r)
            ]
            for ci, v in enumerate(vals, 1):
                c = ws_deep.cell(row=rr, column=ci, value=v)
                c.font = F_BOLD if ci == 2 else F_BODY
                if ci in (1, 5, 6): c.number_format = FMT_INT
                elif 7 <= ci <= 11: c.number_format = FMT_PCT
                elif ci == 12 and v is not None: c.number_format = extra_fmt
        end_r = hrow + len(subset)
        add_excel_table(ws_deep, tbl_name, f"A{hrow}:L{end_r}")
        return end_r + 3

    r_ptr = 4
    r_ptr = write_top20_table(
        r_ptr, "Table 4.1 — Top 20 Purest Substantial Scala Repositories (>=1,000 LOC)", "TblTop20Pure",
        sorted(big_repos, key=lambda x: (-x["derived"]["pure_loc_pct"], -x["stats"]["main_loc"]))[:20],
        "Pure_Tests_Pct", lambda x: (x["derived"]["test_pure_pct"]/100.0) if x["derived"]["test_pure_pct"] is not None else None, FMT_PCT
    )
    r_ptr = write_top20_table(
        r_ptr, "Table 4.2 — Top 20 Most Mutable / Concurrent / I/O Repositories (>=1,000 LOC)", "TblTop20Mutable",
        sorted(big_repos, key=lambda x: (x["derived"]["pure_loc_pct"], -x["stats"]["main_loc"]))[:20],
        "Dominant_Impurity", lambda x: dominant_impurity(x), "@"
    )
    r_ptr = write_top20_table(
        r_ptr, "Table 4.3 — Top 20 Largest File-vs-LOC Concentration Gaps ('Small Pure Files, Large Impure Engines')", "TblTop20ConcGap",
        sorted(big_repos, key=lambda x: -(x["derived"]["pure_file_pct"] - x["derived"]["pure_loc_pct"]))[:20],
        "File_minus_LOC_pp", lambda x: round(x["derived"]["pure_file_pct"] - x["derived"]["pure_loc_pct"], 1), "+0.0;-0.0;0.0"
    )
    write_top20_table(
        r_ptr, "Table 4.4 — Top 20 Repositories by Global Object-Level Mutable State Count (GlobVar + GlobCol)", "TblTop20GlobalMut",
        sorted(big_repos, key=lambda x: -(x["stats"]["global_vars"] + x["stats"]["global_mut_colls"]))[:20],
        "GlobVar_plus_GlobCol", lambda x: x["stats"]["global_vars"] + x["stats"]["global_mut_colls"], FMT_INT
    )
    ws_deep.freeze_panes = "A6"
    auto_fit_columns(ws_deep, min_w=10, max_w=36, overrides={"A": 6, "B": 34, "C": 26, "L": 28})

    # =========================================================================
    # SHEET 5: ARFATECT_RD_Mapping (Tiers, Size-vs-Purity, Dominant Drivers)
    # =========================================================================
    ws_rd["A1"] = "ARFATECT Applicability & Research-Direction Mapping (RD1, RD2, RD3)"
    ws_rd["A1"].font = F_TITLE
    ws_rd["A2"] = "Cross-tabulations linking real-world Scala repository structure to ARFATECT Tier (A/B/C), codebase size, dominant impurity drivers, and RD1/RD2/RD3 suitability."
    ws_rd["A2"].font = F_SUB

    # Table 5.1: ARFATECT Tiers A/B/C
    ws_rd["A4"] = "Table 5.1 — Corpus Breakdown by ARFATECT Purity Tier"
    ws_rd["A4"].font = F_SEC
    for i, h in enumerate(["ARFATECT Tier", "Repos", "Share of Repos", "Total Main LOC", "Share of LOC", "Med Pure LOC", "PureCore Pkgs %", "Med Pure Tests"], 1):
        ws_rd.cell(row=5, column=i, value=h)
    style_header_row(ws_rd, 5, 1, 8)

    tiers = ["Tier A (>=50% Pure LOC)", "Tier B (20-50% Pure LOC)", "Tier C (<20% Pure LOC)"]
    tot_loc_all = sum(x["stats"]["main_loc"] for x in repos)
    for idx, tname in enumerate(tiers, start=6):
        sub = [x for x in repos if classify_tier(x["derived"]["pure_loc_pct"]) == tname]
        sloc = sum(x["stats"]["main_loc"] for x in sub)
        pk_t = sum(x["pkg_clustering"]["pkgs_ge3"] for x in sub)
        tvals = [x["derived"]["test_pure_pct"] for x in sub if x["derived"]["test_pure_pct"] is not None]
        vals = [
            tname, len(sub), safe_frac(len(sub), n_repos), sloc, safe_frac(sloc, tot_loc_all),
            statistics.median([x["derived"]["pure_loc_pct"] for x in sub])/100.0 if sub else 0.0,
            safe_frac(sum(x["pkg_clustering"]["pure_core_ge80"] for x in sub), pk_t),
            statistics.median(tvals)/100.0 if tvals else None,
        ]
        for ci, v in enumerate(vals, 1):
            c = ws_rd.cell(row=idx, column=ci, value=v)
            c.font = F_BOLD if ci == 1 else F_BODY
            if ci in (2, 4): c.number_format = FMT_INT
            elif ci in (3, 5, 6, 7, 8) and v is not None: c.number_format = FMT_PCT
    add_excel_table(ws_rd, "TblTiers", "A5:H8")

    # Table 5.2: Repository Size vs Purity
    ws_rd["A11"] = "Table 5.2 — Codebase Size vs. Purity & Global Mutation"
    ws_rd["A11"].font = F_SEC
    for i, h in enumerate(["Size Bucket (Main LOC)", "Repos", "Total Main LOC", "Med Pure Files", "Med Pure LOC", "Med Conc Gap (pp)", "Med Global Mut", "PureCore Pkgs %"], 1):
        ws_rd.cell(row=12, column=i, value=h)
    style_header_row(ws_rd, 12, 1, 8)

    size_buckets = [
        ("Small (<5,000 LOC)",          lambda x: x["stats"]["main_loc"] < 5000),
        ("Medium (5,000 - 25,000 LOC)", lambda x: 5000 <= x["stats"]["main_loc"] < 25000),
        ("Large (25,000 - 100,000 LOC)",lambda x: 25000 <= x["stats"]["main_loc"] < 100000),
        ("Very Large (>=100,000 LOC)",  lambda x: x["stats"]["main_loc"] >= 100000),
    ]
    for idx, (lbl, pred) in enumerate(size_buckets, start=13):
        sub = [x for x in repos if pred(x)]
        pk_t = sum(x["pkg_clustering"]["pkgs_ge3"] for x in sub)
        vals = [
            lbl, len(sub), sum(x["stats"]["main_loc"] for x in sub),
            statistics.median([x["derived"]["pure_file_pct"] for x in sub])/100.0 if sub else 0.0,
            statistics.median([x["derived"]["pure_loc_pct"] for x in sub])/100.0 if sub else 0.0,
            round(statistics.median([x["derived"]["pure_file_pct"] - x["derived"]["pure_loc_pct"] for x in sub]), 1) if sub else 0.0,
            statistics.median([x["derived"]["glob_mut_file_pct"] for x in sub])/100.0 if sub else 0.0,
            safe_frac(sum(x["pkg_clustering"]["pure_core_ge80"] for x in sub), pk_t),
        ]
        for ci, v in enumerate(vals, 1):
            c = ws_rd.cell(row=idx, column=ci, value=v)
            c.font = F_BOLD if ci == 1 else F_BODY
            if ci in (2, 3): c.number_format = FMT_INT
            elif ci in (4, 5, 7, 8): c.number_format = FMT_PCT
            elif ci == 6: c.number_format = "+0.0;-0.0;0.0"
    add_excel_table(ws_rd, "TblSizeVsPurity", "A12:H16")

    # Table 5.3: RD1 / RD2 / RD3 Suitability Matrix (Live COUNTIF formulas!)
    ws_rd["A19"] = "Table 5.3 — Empirical RD1 / RD2 / RD3 Suitability Distribution (N = 169 Repositories)"
    ws_rd["A19"].font = F_SEC
    for i, h in enumerate(["Suitability Level", "RD1 (Compiler Testing)", "RD1 %", "RD2 (Regression Valid.)", "RD2 %", "RD3 (Client-Lib Compat.)", "RD3 %"], 1):
        ws_rd.cell(row=20, column=i, value=h)
    style_header_row(ws_rd, 20, 1, 7)

    for idx, lvl in enumerate(["High", "Moderate", "Low"], start=21):
        ws_rd.cell(row=idx, column=1, value=lvl).font = F_BOLD
        for ci, cname in [(2, "RD1_Suitability"), (4, "RD2_Suitability"), (6, "RD3_Suitability")]:
            c_cnt = ws_rd.cell(row=idx, column=ci, value=f'=COUNTIF({rng(cname)},"{lvl}")')
            c_cnt.number_format = FMT_INT
            c_pct = ws_rd.cell(row=idx, column=ci+1, value=f"={get_column_letter(ci)}{idx}/{n_repos}")
            c_pct.number_format = FMT_PCT
    add_excel_table(ws_rd, "TblRDSuitability", "A20:G23")

    # Table 5.4: Dominant Impurity Driver per Repo
    ws_rd["A26"] = "Table 5.4 — Dominant Impurity Barrier per Repository (Engineering ROI Priority)"
    ws_rd["A26"].font = F_SEC
    for i, h in enumerate(["Dominant Barrier Category", "Repos", "Share of 169 Repos", "Total Main LOC", "Recommended ARFATECT Feature"], 1):
        ws_rd.cell(row=27, column=i, value=h)
    style_header_row(ws_rd, 27, 1, 5)

    dom_imp_groups = collections.defaultdict(list)
    for r in repos:
        dom_imp_groups[dominant_impurity(r)].append(r)
    rec_map = {
        "Predominantly Pure (>=80% LOC)":  "Direct promotion + mix (RD1/RD2/RD3 core)",
        "Exceptions (try/catch/throw)":    "Pre-promotion Either/error-value normalization (high ROI)",
        "OS/File/Net/SQL I/O":             "Boundary holes + recorded models (Class M1 carving)",
        "Mutable Collections/Arrays":      "Sparse McCarthy write-log (<=20 writes) or M1 hole",
        "Concurrency/Threads/Actors":      "Wall off impure shell; fallback to Unknown / JVM tests",
        "Global Object Mutable State":     "Isolate as boundary hole; verify non-interference",
        "Instance Vars Only":              "Encapsulated state-passing normalization",
    }
    sorted_di = sorted(dom_imp_groups.items(), key=lambda kv: -len(kv[1]))
    for idx, (cat, rlist) in enumerate(sorted_di, start=28):
        ws_rd.cell(row=idx, column=1, value=cat).font = F_BOLD
        ws_rd.cell(row=idx, column=2, value=len(rlist)).number_format = FMT_INT
        ws_rd.cell(row=idx, column=3, value=safe_frac(len(rlist), n_repos)).number_format = FMT_PCT
        ws_rd.cell(row=idx, column=4, value=sum(x["stats"]["main_loc"] for x in rlist)).number_format = FMT_INT
        ws_rd.cell(row=idx, column=5, value=rec_map.get(cat, "")).font = F_BODY
    add_excel_table(ws_rd, "TblDominantDriver", f"A27:E{27 + len(sorted_di)}")

    ws_rd.freeze_panes = "A4"
    auto_fit_columns(ws_rd, min_w=13, max_w=46, overrides={"A": 34, "E": 48})

    # =========================================================================
    # SHEET 6: Excluded_And_Skipped (Full Sampling Transparency)
    # =========================================================================
    ws_excl["A1"] = "Sampling Transparency: Excluded Mega-Repositories and Skipped Candidates"
    ws_excl["A1"].font = F_TITLE
    ws_excl["A2"] = "Every repository from the top-200 GitHub Scala query that was excluded or skipped is listed verbatim below."
    ws_excl["A2"].font = F_SUB

    ws_excl["A4"] = "Table 6.1 — Mega-Repositories Excluded by 350 MB Git History Size Cap (n = 13)"
    ws_excl["A4"].font = F_SEC
    for i, h in enumerate(["#", "Repository", "GitHub_URL", "Git_Size_KB", "Stars", "Reason"], 1):
        ws_excl.cell(row=5, column=i, value=h)
    style_header_row(ws_excl, 5, 1, 6)

    mega = meta.get("skipped_over_350mb", [])
    for idx, (fn, sz_kb, stars) in enumerate(mega, start=1):
        rr = 5 + idx
        ws_excl.cell(row=rr, column=1, value=idx).number_format = FMT_INT
        ws_excl.cell(row=rr, column=2, value=fn).font = F_BOLD
        u = ws_excl.cell(row=rr, column=3, value=f"https://github.com/{fn}")
        u.hyperlink = u.value; u.font = F_LINK
        ws_excl.cell(row=rr, column=4, value=sz_kb).number_format = FMT_INT
        ws_excl.cell(row=rr, column=5, value=stars).number_format = FMT_INT
        ws_excl.cell(row=rr, column=6, value="Repository git size > 350,000 KB cap").font = F_BODY
    add_excel_table(ws_excl, "TblExcludedMega", f"A5:F{5 + len(mega)}")

    sk_start = 5 + len(mega) + 3
    ws_excl.cell(row=sk_start, column=1, value=f"Table 6.2 — Skipped Candidates (<10 Main .scala Files or Clone Failure; n = {len(data['skipped'])})").font = F_SEC
    for i, h in enumerate(["#", "Repository", "Status", "Main_Files_Found", "Details"], 1):
        ws_excl.cell(row=sk_start + 1, column=i, value=h)
    style_header_row(ws_excl, sk_start + 1, 1, 5)
    for idx, sk in enumerate(data["skipped"], start=1):
        rr = sk_start + 1 + idx
        ws_excl.cell(row=rr, column=1, value=idx).number_format = FMT_INT
        ws_excl.cell(row=rr, column=2, value=sk["full_name"]).font = F_BOLD
        ws_excl.cell(row=rr, column=3, value=sk["status"]).font = F_BODY
        mf_v = sk.get("main_files", "")
        c4 = ws_excl.cell(row=rr, column=4, value=mf_v)
        if isinstance(mf_v, int): c4.number_format = FMT_INT
        ws_excl.cell(row=rr, column=5, value=sk.get("error", "Below 10 production .scala file threshold")).font = F_BODY
    add_excel_table(ws_excl, "TblSkippedCands", f"A{sk_start+1}:E{sk_start+1+len(data['skipped'])}")
    auto_fit_columns(ws_excl, min_w=12, max_w=46, overrides={"A": 6, "B": 36, "C": 40, "F": 38})

    # =========================================================================
    # SHEET 7: Methodology_And_Definitions
    # =========================================================================
    ws_meth["A1"] = "Methodology, Metric Definitions, Classification Rules, and Threats to Validity"
    ws_meth["A1"].font = F_TITLE
    meth_rows = [
        ("Sampling Protocol", "Queried GitHub REST Search API (language:Scala fork:false archived:false, sorted by stars descending, pages 1-2 = 200 repos) on 18 Dec 2026. Filtered out awesome-lists/tutorials, capped git history size at <=350 MB (13 mega-repos logged in Excluded_And_Skipped), shallow-cloned with --depth 1 --single-branch, and retained all repositories with >=10 production .scala files (N = 169 valid repositories)."),
        ("Preprocessing", "Every .scala file was stripped of nested /* ... */ block comments, // line comments, triple-quoted strings, normal strings, and char literals before lexical and scope analysis. Non-production directories (sbt-test, resources, benchmarks, jmh, examples, docs, microsite, project, target) were excluded from main counts; test directories and *Test/*Spec/*Suite.scala files were separated into Test metrics."),
        ("Zone Z0 (Strictly Pure)", "Zero var declarations, zero mutable collections (collection.mutable, ArrayBuffer, ListBuffer, StringBuilder, java.util mutable containers, in-place Array writes), zero concurrency primitives, and zero OS/file/network/SQL I/O or reflection."),
        ("Zone Z1 (Local-var Only)", "Contains ONLY method-local var declarations inside def bodies (no instance/global vars, no mutable collections, no concurrency, no OS/IO). Externally pure and directly normalizable via SSA / state-passing."),
        ("Zone Z2 (MutColl / InstVar)", "Single-threaded files containing instance/class-level var fields, mutable collections, or in-place array updates, without concurrency, global object mutable state, or OS/IO."),
        ("Zone Z3 (Conc / Global / IO)", "Files using concurrency primitives (synchronized, @volatile, Atomic*, java.util.concurrent, Actor, Promise), global object-level mutable state (object-scoped var or mutable collection), or OS/file/network/SQL I/O & reflection. Pure marker/value types (java.io.Serializable, java.net.URI, java.nio.charset) are explicitly excluded from I/O."),
        ("Package Clustering (Topology A vs B)", "Production packages with >=3 main files (5,513 total) are grouped into Pure Core Packages (>=80% Z0+Z1 files), Mixed Packages (20%-80%), and Impure Shell Packages (<=20% Z0+Z1 files)."),
        ("RD1 / RD2 / RD3 Suitability Rules", "Deterministic heuristics on measured metrics: RD1 High if (>=45% Pure LOC & >=1,000 pure LOC) or (>=5,000 pure LOC & >=25% pure-core pkgs); RD2 High if >=60% Pure LOC & >=60% pure tests; RD3 High if (>=50% Pure LOC & >=45% pure-core pkgs) or >=65% Pure LOC."),
        ("Sensitivity Check (HDL Repos)", "Four hardware-description (Chisel/SpinalHDL) repos appeared in the top 169 (XiangShan, rocket-chip, SpinalHDL, NutShell). Excluding them shifts median Pure+LocVar LOC by only -0.2 percentage points (46.1% -> 45.9%)."),
        ("Threat to Validity 1: Lexical vs Transitive", "Static lexical analysis measures direct impurity within each file/def rather than across whole-program TASTy call graphs. File-level LOC (47.3%) is a conservative baseline and lexical def purity (95.2%) is an upper bound; exact transitive test eligibility requires full TASTy call-graph + runtime trace analysis."),
        ("Threat to Validity 2: Benign Memoization", "Lazy cache fields (e.g., private[this] var hash = 0 in immutable value classes) are conservatively counted as instance mutation (Z2)."),
        ("Threat to Validity 3: Additional ARFATECT Gates", "Higher-order function defunctionalization, compiler recursion depth (~200 steps), and singleton value representability (Assumptions A1/A5) further restrict end-to-end promotion beyond purity alone."),
    ]
    for i, h in enumerate(["Section / Term", "Specification"], 1):
        ws_meth.cell(row=3, column=i, value=h)
    style_header_row(ws_meth, 3, 1, 2)
    for idx, (k, desc) in enumerate(meth_rows, start=4):
        c1 = ws_meth.cell(row=idx, column=1, value=k); c1.font = F_BOLD; c1.alignment = Alignment(vertical="top", wrap_text=True)
        c2 = ws_meth.cell(row=idx, column=2, value=desc); c2.font = F_BODY; c2.alignment = Alignment(vertical="top", wrap_text=True)
        ws_meth.row_dimensions[idx].height = 42
    add_excel_table(ws_meth, "TblMethodology", f"A3:B{3 + len(meth_rows)}")
    ws_meth.column_dimensions["A"].width = 34
    ws_meth.column_dimensions["B"].width = 110
    ws_meth.freeze_panes = "A4"

    wb.save(OUT_XLSX)

    # Post-process openpyxl chart XML for strict ECMA-376 / Apple Numbers compatibility:
    # Replace <cat><numRef>...</numRef></cat> with <cat><strRef>...</strRef></cat> for string category axes
    tmp_xlsx = OUT_XLSX + ".tmp"
    with zipfile.ZipFile(OUT_XLSX, "r") as zin, zipfile.ZipFile(tmp_xlsx, "w", zipfile.ZIP_DEFLATED) as zout:
        for item in zin.infolist():
            raw = zin.read(item.filename)
            if item.filename.startswith("xl/charts/chart") and item.filename.endswith(".xml"):
                txt = raw.decode("utf-8")
                txt = re.sub(r"<cat><numRef>(.*?)</numRef></cat>", r"<cat><strRef>\1</strRef></cat>", txt)
                raw = txt.encode("utf-8")
            zout.writestr(item, raw)
    shutil.move(tmp_xlsx, OUT_XLSX)

    print(f"Saved Apple Numbers & Excel compatible workbook: {OUT_XLSX}")
    print("Sheets:", wb.sheetnames)
    print("Tables:", [(ws.title, [t.displayName + ':' + t.ref for t in ws.tables.values()]) for ws in wb.worksheets if ws.tables])

if __name__ == "__main__":
    main()
