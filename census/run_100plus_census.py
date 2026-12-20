#!/usr/bin/env python3
"""
Large-Scale Empirical Census (>100 Real GitHub Scala Repositories):
Distribution of Mutable State, Global State, Concurrency/IO, and Pure Functional Cores
for ARFATECT Study 1.
"""
import os, re, sys, csv, json, time, shutil, subprocess, statistics, collections
from concurrent.futures import ThreadPoolExecutor, as_completed

BASE_DIR = os.path.dirname(os.path.abspath(__file__))
if BASE_DIR not in sys.path:
    sys.path.insert(0, BASE_DIR)
import analyze_census as ac

CAND_JSON = os.path.join(BASE_DIR, "candidates.json")
WORK_DIR  = os.environ.get("ARFATECT_CENSUS_WORKDIR", os.path.join(BASE_DIR, "repos"))
OUT_DIR   = BASE_DIR
OUT_JSON  = os.path.join(OUT_DIR, "census_100plus.json")
OUT_CSV   = os.path.join(OUT_DIR, "census_100plus.csv")

MIN_MAIN_FILES = 10   # skip tiny toy/wrapper/doc repos with <10 production .scala files
MAX_CANDIDATES = 187  # attempt up to 155 candidates so we easily clear >100 valid repos

def classify_domain(full_name: str, desc: str, topics: list) -> str:
    txt = (full_name + " " + desc + " " + " ".join(topics)).lower()
    if any(k in txt for k in ["typelevel", "cats", "scalaz", "circe", "spire", "shapeless", "purely functional", "monad", "optics", "monocle", "fs2", "refined", "eff"]):
        return "Pure FP / Typelevel"
    if any(k in txt for k in ["zio", "kyo", "effect system", "direct-style"]):
        return "ZIO / Effect Systems"
    if any(k in txt for k in ["http", "web", "rest", "graphql", "grpc", "playframework", "http4s", "tapir", "finatra", "finagle", "sttp", "sangria", "endpoints", "server", "api"]):
        return "Web / HTTP / RPC"
    if any(k in txt for k in ["spark", "flink", "kafka", "pekko", "akka", "stream", "distributed", "cluster", "actor", "hadoop", "big data", "delta", "iceberg", "data pipeline", "scio", "beam"]):
        return "Distributed / Data / Actors"
    if any(k in txt for k in ["sql", "database", "jdbc", "slick", "doobie", "quill", "postgres", "cassandra", "mongo", "redis", "orm", "query", "migration", "elastic"]):
        return "Databases / Persistence"
    if any(k in txt for k in ["compiler", "sbt", "zinc", "scalafmt", "scalameta", "metals", "linter", "scalafix", "wartremover", "ast", "parser", "macro", "ide", "build tool", "testing", "scalatest", "specs2", "munit", "scalacheck", "chisel", "hardware"]):
        return "Compilers / Tools / Testing"
    if any(k in txt for k in ["json", "serializ", "protobuf", "avro", "codec", "upickle", "boopickle", "yaml", "xml", "config", "pureconfig"]):
        return "Serialization / Config"
    if any(k in txt for k in ["machine learning", "deep learning", "nlp", "math", "algebra", "breeze", "numerical", "bio", "graph", "ai", "llm"]):
        return "ML / Scientific / Math"
    return "General Libraries & Apps"

def detect_scala3(rpath: str) -> bool:
    for root, dirs, files in os.walk(rpath):
        dirs[:] = [d for d in dirs if not d.startswith('.') and d not in ('target', 'docs')]
        if any('scala-3' in d or 'scala3' in d for d in dirs):
            return True
    for fname in ("build.sbt", "build.sc", "build.mill", "project/Dependencies.scala", "project/Build.scala", "project/ScalaVersions.scala"):
        fp = os.path.join(rpath, fname)
        if os.path.exists(fp):
            try:
                txt = open(fp, encoding="utf-8", errors="ignore").read()
                if re.search(r'"3\.\d+\.\d+"', txt):
                    return True
            except Exception:
                pass
    return False

def process_repo(meta: dict):
    fn = meta["full_name"]
    slug = fn.replace("/", "__")
    rpath = os.path.join(WORK_DIR, slug)
    if os.path.exists(rpath):
        shutil.rmtree(rpath, ignore_errors=True)

    url = f"https://github.com/{fn}.git"
    t0 = time.time()
    try:
        cp = subprocess.run(
            ["git", "clone", "--depth", "1", "--single-branch", "--quiet", url, rpath],
            capture_output=True, text=True, timeout=60,
            env={**os.environ, "GIT_TERMINAL_PROMPT": "0"}
        )
        if cp.returncode != 0:
            return {"full_name": fn, "status": "clone_failed", "error": cp.stderr.strip()[:120]}

        sha_cp = subprocess.run(["git", "-C", rpath, "rev-parse", "--short", "HEAD"], capture_output=True, text=True, timeout=10)
        sha = sha_cp.stdout.strip() if sha_cp.returncode == 0 else "unknown"
        has_scala3 = detect_scala3(rpath)

        main_zones = collections.Counter()
        main_loc_z = collections.Counter()
        test_zones = collections.Counter()
        pkg_files  = collections.defaultdict(list)
        stats      = collections.Counter()

        for root, dirs, files in os.walk(rpath):
            dirs[:] = [d for d in dirs if not d.startswith('.') and d not in ('target', 'docs', 'website', 'project')]
            for f in files:
                if not f.endswith('.scala'):
                    continue
                full = os.path.join(root, f)
                rel = os.path.relpath(full, rpath)
                kind = ac.classify_path(rel)
                if kind == 'skip':
                    stats["skipped_files"] += 1
                    continue
                info = ac.analyze_file(full, rel, kind)
                if not info:
                    continue
                if kind == 'test':
                    stats["test_files"] += 1
                    stats["test_loc"] += info["loc"]
                    test_zones[info["zone"]] += 1
                else:
                    stats["main_files"] += 1
                    stats["main_loc"] += info["loc"]
                    main_zones[info["zone"]] += 1
                    main_loc_z[info["zone"]] += info["loc"]
                    pkg_files[info["pkg"]].append(info["zone"])
                    stats["global_vars"]      += info["global_vars"]
                    stats["instance_vars"]    += info["instance_vars"]
                    stats["local_vars"]       += info["local_vars"]
                    stats["global_mut_colls"] += info["global_mut_colls"]
                    stats["defs_total"]       += info["defs_total"]
                    stats["defs_pure"]        += info["defs_pure"]
                    stats["defs_local_var"]   += info["defs_local_var_only"]
                    stats["defs_impure"]      += info["defs_impure"]
                    if info["has_global_mut"]: stats["main_global_mut_files"] += 1
                    if info["has_mut_coll"]:   stats["main_mut_coll_files"] += 1
                    if info["has_conc"]:       stats["main_conc_files"] += 1
                    if info["has_io"]:         stats["main_io_files"] += 1
                    if info["has_exc"]:        stats["main_exc_files"] += 1

        if stats["main_files"] < MIN_MAIN_FILES:
            return {"full_name": fn, "status": "too_few_scala_files", "main_files": stats["main_files"]}

        pkg_pure = pkg_mixed = pkg_imp = pkg_n = 0
        for pkg, zlist in pkg_files.items():
            if len(zlist) < 3:
                continue
            pkg_n += 1
            frac = sum(1 for z in zlist if z in ("Z0_strictly_pure", "Z1_local_var_only")) / len(zlist)
            if frac >= 0.80: pkg_pure += 1
            elif frac <= 0.20: pkg_imp += 1
            else: pkg_mixed += 1

        return {
            "full_name": fn,
            "status": "ok",
            "sha": sha,
            "stars": meta["stars"],
            "domain": classify_domain(fn, meta.get("description", ""), meta.get("topics", [])),
            "scala3": has_scala3,
            "elapsed_s": round(time.time() - t0, 2),
            "stats": dict(stats),
            "main_zones": dict(main_zones),
            "main_loc_by_zone": dict(main_loc_z),
            "test_zones": dict(test_zones),
            "pkg_clustering": {
                "pkgs_ge3": pkg_n,
                "pure_core_ge80": pkg_pure,
                "mixed_20_80": pkg_mixed,
                "impure_shell_le20": pkg_imp,
            },
        }
    except subprocess.TimeoutExpired:
        return {"full_name": fn, "status": "timeout"}
    except Exception as e:
        return {"full_name": fn, "status": "error", "error": str(e)[:120]}
    finally:
        if os.path.exists(rpath):
            shutil.rmtree(rpath, ignore_errors=True)

def pct(val, denom):
    return (100.0 * val / denom) if denom else 0.0

def quantile(sorted_vals, q):
    if not sorted_vals: return 0.0
    idx = q * (len(sorted_vals) - 1)
    lo = int(idx)
    hi = min(lo + 1, len(sorted_vals) - 1)
    frac = idx - lo
    return sorted_vals[lo] * (1 - frac) + sorted_vals[hi] * frac

def main():
    os.makedirs(WORK_DIR, exist_ok=True)
    os.makedirs(OUT_DIR, exist_ok=True)
    cand_data = json.load(open(CAND_JSON))
    candidates = cand_data["candidates"][:MAX_CANDIDATES]

    t_start = time.time()
    ok_repos = []
    skipped = []
    with ThreadPoolExecutor(max_workers=8) as ex:
        futs = {ex.submit(process_repo, c): c for c in candidates}
        for fut in as_completed(futs):
            res = fut.result()
            if res["status"] == "ok":
                ok_repos.append(res)
            else:
                skipped.append(res)

    ok_repos.sort(key=lambda r: -r["stars"])
    elapsed_total = round(time.time() - t_start, 1)

    # Aggregate corpus totals
    tot = collections.Counter()
    tot_mz = collections.Counter()
    tot_ml = collections.Counter()
    tot_tz = collections.Counter()
    tot_pkg = collections.Counter()

    # Per-repo distributions
    repo_pure_file_pcts = []
    repo_pure_loc_pcts  = []
    repo_z0_loc_pcts    = []
    repo_z2_loc_pcts    = []
    repo_z3_loc_pcts    = []
    repo_glob_file_pcts = []
    repo_test_pure_pcts = []

    domain_groups = collections.defaultdict(list)
    s3_groups = {True: [], False: []}

    for r in ok_repos:
        s = r["stats"]
        mz = r["main_zones"]
        ml = r["main_loc_by_zone"]
        tz = r["test_zones"]
        pc = r["pkg_clustering"]
        for k, v in s.items(): tot[k] += v
        for k, v in mz.items(): tot_mz[k] += v
        for k, v in ml.items(): tot_ml[k] += v
        for k, v in tz.items(): tot_tz[k] += v
        for k, v in pc.items(): tot_pkg[k] += v

        mf = s["main_files"]
        mloc = s["main_loc"]
        tf = s.get("test_files", 0)
        pf_pct = pct(mz.get("Z0_strictly_pure",0) + mz.get("Z1_local_var_only",0), mf)
        pl_pct = pct(ml.get("Z0_strictly_pure",0) + ml.get("Z1_local_var_only",0), mloc)
        z0l    = pct(ml.get("Z0_strictly_pure",0), mloc)
        z2l    = pct(ml.get("Z2_mut_coll_inst",0), mloc)
        z3l    = pct(ml.get("Z3_conc_global_io",0), mloc)
        gm_pct = pct(s.get("main_global_mut_files",0), mf)
        tp_pct = pct(tz.get("Z0_strictly_pure",0) + tz.get("Z1_local_var_only",0), tf) if tf >= 5 else None

        r["derived"] = {
            "pure_file_pct": round(pf_pct, 2),
            "pure_loc_pct":  round(pl_pct, 2),
            "z0_loc_pct":    round(z0l, 2),
            "z2_loc_pct":    round(z2l, 2),
            "z3_loc_pct":    round(z3l, 2),
            "glob_mut_file_pct": round(gm_pct, 2),
            "test_pure_pct": round(tp_pct, 2) if tp_pct is not None else None,
        }
        repo_pure_file_pcts.append(pf_pct)
        repo_pure_loc_pcts.append(pl_pct)
        repo_z0_loc_pcts.append(z0l)
        repo_z2_loc_pcts.append(z2l)
        repo_z3_loc_pcts.append(z3l)
        repo_glob_file_pcts.append(gm_pct)
        if tp_pct is not None:
            repo_test_pure_pcts.append(tp_pct)
        domain_groups[r["domain"]].append(r)
        s3_groups[r["scala3"]].append(r)

    # Save full JSON and CSV
    with open(OUT_JSON, "w") as f:
        json.dump({
            "meta": {
                "analyzed_repos": len(ok_repos),
                "skipped_candidates": len(skipped),
                "skipped_over_350mb": cand_data.get("skipped_over_350mb", []),
                "elapsed_seconds": elapsed_total,
                "min_main_files": MIN_MAIN_FILES,
            },
            "corpus_totals": dict(tot),
            "corpus_main_zones": dict(tot_mz),
            "corpus_main_loc": dict(tot_ml),
            "corpus_test_zones": dict(tot_tz),
            "corpus_pkg_clustering": dict(tot_pkg),
            "repos": ok_repos,
            "skipped": skipped,
        }, f, indent=2)

    with open(OUT_CSV, "w", newline="") as f:
        w = csv.writer(f)
        w.writerow([
            "full_name","sha","stars","domain","scala3","main_files","main_loc","test_files",
            "files_Z0_Z1_pct","loc_Z0_pct","loc_Z0_Z1_pct","loc_Z2_pct","loc_Z3_pct",
            "glob_mut_file_pct","mut_coll_file_pct","conc_file_pct","io_file_pct",
            "defs_total","defs_pure_pct","loc_vars","inst_vars","glob_vars","glob_colls",
            "pkgs_ge3","pkgs_pure_ge80","pkgs_mixed","pkgs_imp_le20","test_Z0_Z1_pct"
        ])
        for r in ok_repos:
            s = r["stats"]; d = r["derived"]; pc = r["pkg_clustering"]
            mf = s["main_files"]; dt = s.get("defs_total", 0) or 1
            w.writerow([
                r["full_name"], r["sha"], r["stars"], r["domain"], r["scala3"],
                mf, s["main_loc"], s.get("test_files", 0),
                d["pure_file_pct"], d["z0_loc_pct"], d["pure_loc_pct"], d["z2_loc_pct"], d["z3_loc_pct"],
                d["glob_mut_file_pct"],
                round(pct(s.get("main_mut_coll_files",0), mf), 2),
                round(pct(s.get("main_conc_files",0), mf), 2),
                round(pct(s.get("main_io_files",0), mf), 2),
                s.get("defs_total", 0), round(pct(s.get("defs_pure",0), dt), 2),
                s.get("local_vars", 0), s.get("instance_vars", 0), s.get("global_vars", 0), s.get("global_mut_colls", 0),
                pc["pkgs_ge3"], pc["pure_core_ge80"], pc["mixed_20_80"], pc["impure_shell_le20"],
                d["test_pure_pct"] if d["test_pure_pct"] is not None else ""
            ])

    # Print rich report
    n = len(ok_repos)
    tmf = tot["main_files"] or 1
    tml = tot["main_loc"] or 1
    ttf = tot["test_files"] or 1
    td  = tot["defs_total"] or 1
    tv  = (tot["local_vars"] + tot["instance_vars"] + tot["global_vars"]) or 1
    tpk = tot_pkg["pkgs_ge3"] or 1

    print(f"=== LARGE-SCALE GITHUB SCALA CENSUS COMPLETE ({elapsed_total}s) ===")
    print(f"Analyzed valid repositories : {n} (skipped/failed: {len(skipped)})")
    print(f"Total production files      : {tot['main_files']:,} ({tot['main_loc']:,} non-blank LOC)")
    print(f"Total production methods    : {tot['defs_total']:,}")
    print(f"Total test files            : {tot['test_files']:,} ({tot['test_loc']:,} LOC)")
    print(f"Total packages (>=3 files)  : {tot_pkg['pkgs_ge3']:,}")

    print("\n--- CORPUS-WIDE AGGREGATES ---")
    print(f"Main Files : Z0={pct(tot_mz['Z0_strictly_pure'],tmf):.1f}% | Z1={pct(tot_mz['Z1_local_var_only'],tmf):.1f}% | Z0+Z1={pct(tot_mz['Z0_strictly_pure']+tot_mz['Z1_local_var_only'],tmf):.1f}% | Z2={pct(tot_mz['Z2_mut_coll_inst'],tmf):.1f}% | Z3={pct(tot_mz['Z3_conc_global_io'],tmf):.1f}%")
    print(f"Main LOC   : Z0={pct(tot_ml['Z0_strictly_pure'],tml):.1f}% | Z1={pct(tot_ml['Z1_local_var_only'],tml):.1f}% | Z0+Z1={pct(tot_ml['Z0_strictly_pure']+tot_ml['Z1_local_var_only'],tml):.1f}% | Z2={pct(tot_ml['Z2_mut_coll_inst'],tml):.1f}% | Z3={pct(tot_ml['Z3_conc_global_io'],tml):.1f}%")
    print(f"Impurity   : GlobalMutFiles={pct(tot['main_global_mut_files'],tmf):.1f}% | MutCollFiles={pct(tot['main_mut_coll_files'],tmf):.1f}% | ConcFiles={pct(tot['main_conc_files'],tmf):.1f}% | IOFiles={pct(tot['main_io_files'],tmf):.1f}% | ExcFiles={pct(tot['main_exc_files'],tmf):.1f}%")
    print(f"Var Scopes : Total={tv:,} | Local={tot['local_vars']:,} ({pct(tot['local_vars'],tv):.1f}%) | Instance={tot['instance_vars']:,} ({pct(tot['instance_vars'],tv):.1f}%) | Global={tot['global_vars']:,} ({pct(tot['global_vars'],tv):.1f}%) | GlobalMutColls={tot['global_mut_colls']:,}")
    print(f"Method Defs: Pure={pct(tot['defs_pure'],td):.1f}% | LocalVarOnly={pct(tot['defs_local_var'],td):.1f}% | Impure={pct(tot['defs_impure'],td):.1f}%")
    print(f"Packages   : PureCore(>=80%)={tot_pkg['pure_core_ge80']} ({pct(tot_pkg['pure_core_ge80'],tpk):.1f}%) | Mixed(20-80%)={tot_pkg['mixed_20_80']} ({pct(tot_pkg['mixed_20_80'],tpk):.1f}%) | Impure(<=20%)={tot_pkg['impure_shell_le20']} ({pct(tot_pkg['impure_shell_le20'],tpk):.1f}%)")
    print(f"Test Files : Z0+Z1={pct(tot_tz['Z0_strictly_pure']+tot_tz['Z1_local_var_only'],ttf):.1f}% | Z2={pct(tot_tz['Z2_mut_coll_inst'],ttf):.1f}% | Z3={pct(tot_tz['Z3_conc_global_io'],ttf):.1f}%")

    print("\n--- PER-REPOSITORY DISTRIBUTION (QUANTILES ACROSS N=%d REPOS) ---" % n)
    for label, vals in [
        ("Pure+LocV Files %", repo_pure_file_pcts),
        ("Pure+LocV LOC %  ", repo_pure_loc_pcts),
        ("Strict Pure LOC %", repo_z0_loc_pcts),
        ("Z2 Mut/Inst LOC %", repo_z2_loc_pcts),
        ("Z3 Conc/G/I LOC %", repo_z3_loc_pcts),
        ("GlobalMut Files %", repo_glob_file_pcts),
        ("Pure+LocV Tests %", repo_test_pure_pcts),
    ]:
        sv = sorted(vals)
        print(f"  {label}: mean={statistics.mean(sv):5.1f}% | P10={quantile(sv,0.1):5.1f}% | P25={quantile(sv,0.25):5.1f}% | Med={quantile(sv,0.5):5.1f}% | P75={quantile(sv,0.75):5.1f}% | P90={quantile(sv,0.9):5.1f}% (n={len(sv)})")

    print("\n--- HISTOGRAM OF REPOSITORIES BY PURE+LOCV LOC % ---")
    buckets = [(0,20,"<20% (>=80% mutable/IO)"), (20,40,"20-40%"), (40,60,"40-60%"), (60,80,"60-80%"), (80,101,">=80% (predominantly pure)")]
    for lo, hi, lbl in buckets:
        cnt = sum(1 for v in repo_pure_loc_pcts if lo <= v < hi)
        print(f"  {lbl:28s}: {cnt:3d} repos ({pct(cnt, n):5.1f}%)")

    print("\n--- BREAKDOWN BY ARCHITECTURAL DOMAIN ---")
    print(f"  {'Domain':28s} {'Repos':>5s} {'MainLOC':>9s} {'MedPureLOC':>10s} {'MedPureFil':>10s} {'MedGlobMut':>10s} {'PurePkg%':>9s} {'MedPureTst':>10s}")
    for dom, rlist in sorted(domain_groups.items(), key=lambda kv: -statistics.median([x["derived"]["pure_loc_pct"] for x in kv[1]])):
        dloc = sum(x["stats"]["main_loc"] for x in rlist)
        mpl  = statistics.median([x["derived"]["pure_loc_pct"] for x in rlist])
        mpf  = statistics.median([x["derived"]["pure_file_pct"] for x in rlist])
        mgm  = statistics.median([x["derived"]["glob_mut_file_pct"] for x in rlist])
        dpn  = sum(x["pkg_clustering"]["pkgs_ge3"] for x in rlist)
        dpp  = pct(sum(x["pkg_clustering"]["pure_core_ge80"] for x in rlist), dpn) if dpn else 0.0
        tvals = [x["derived"]["test_pure_pct"] for x in rlist if x["derived"]["test_pure_pct"] is not None]
        mpt  = statistics.median(tvals) if tvals else 0.0
        print(f"  {dom:28s} {len(rlist):5d} {dloc:9,d} {mpl:9.1f}% {mpf:9.1f}% {mgm:9.1f}% {dpp:8.1f}% {mpt:9.1f}%")

    print("\n--- SCALA 3 vs. SCALA 2-ONLY REPOSITORIES ---")
    for flag, label in [(True, "Supports Scala 3"), (False, "Scala 2 only    ")]:
        rlist = s3_groups[flag]
        if not rlist: continue
        mpl = statistics.median([x["derived"]["pure_loc_pct"] for x in rlist])
        mpf = statistics.median([x["derived"]["pure_file_pct"] for x in rlist])
        mgm = statistics.median([x["derived"]["glob_mut_file_pct"] for x in rlist])
        tvals = [x["derived"]["test_pure_pct"] for x in rlist if x["derived"]["test_pure_pct"] is not None]
        mpt = statistics.median(tvals) if tvals else 0.0
        print(f"  {label}: n={len(rlist):3d} | MedPureLOC={mpl:5.1f}% | MedPureFiles={mpf:5.1f}% | MedGlobMut={mgm:4.1f}% | MedPureTests={mpt:5.1f}%")

    print("\n--- 10 PUREST REPOSITORIES (BY PURE+LOCV LOC %, >= 1,000 LOC) ---")
    big = [r for r in ok_repos if r["stats"]["main_loc"] >= 1000]
    for r in sorted(big, key=lambda x: -x["derived"]["pure_loc_pct"])[:10]:
        print(f"  {r['full_name']:34s} {r['domain']:26s} LOC={r['stats']['main_loc']:7,d} PureLOC={r['derived']['pure_loc_pct']:5.1f}% GlobMut={r['derived']['glob_mut_file_pct']:4.1f}%")

    print("\n--- 10 MOST MUTABLE/CONCURRENT/IO REPOSITORIES (BY PURE+LOCV LOC %, >= 1,000 LOC) ---")
    for r in sorted(big, key=lambda x: x["derived"]["pure_loc_pct"])[:10]:
        print(f"  {r['full_name']:34s} {r['domain']:26s} LOC={r['stats']['main_loc']:7,d} PureLOC={r['derived']['pure_loc_pct']:5.1f}% Z2={r['derived']['z2_loc_pct']:4.1f}% Z3={r['derived']['z3_loc_pct']:4.1f}% GlobMut={r['derived']['glob_mut_file_pct']:4.1f}%")

if __name__ == "__main__":
    main()
