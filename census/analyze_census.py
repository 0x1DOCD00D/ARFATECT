#!/usr/bin/env python3
"""
High-Precision Empirical Census of Mutation Distribution and Pure Functional Cores
Across 12 Stratified Real-World GitHub Scala Repositories (ARFATECT Study 1).
"""
import os, re, json, collections

BASE_DIR  = os.path.dirname(os.path.abspath(__file__))
REPOS_DIR = os.environ.get("ARFATECT_CENSUS_REPOS_DIR", os.path.join(BASE_DIR, "repos"))
OUT_JSON  = os.environ.get("ARFATECT_CENSUS_OUT_JSON", os.path.join(BASE_DIR, "census_results.json"))

REPO_META = [
    ("typelevel_cats",               "typelevel/cats",              "Pure FP / Math"),
    ("circe_circe",                  "circe/circe",                 "Pure FP / Math"),
    ("typelevel_spire",              "typelevel/spire",             "Pure FP / Math"),
    ("typelevel_fs2",                "typelevel/fs2",               "FP Effects / HTTP"),
    ("http4s_http4s",                "http4s/http4s",               "FP Effects / HTTP"),
    ("softwaremill_tapir",           "softwaremill/tapir",          "FP Effects / HTTP"),
    ("com-lihaoyi_upickle",          "com-lihaoyi/upickle",         "Perf Lib / Tools"),
    ("scalameta_scalafmt",           "scalameta/scalafmt",          "Perf Lib / Tools"),
    ("sbt_zinc",                     "sbt/zinc",                    "Perf Lib / Tools"),
    ("playframework_playframework",  "playframework/playframework", "Web / DB / Actors"),
    ("slick_slick",                  "slick/slick",                 "Web / DB / Actors"),
    ("apache_pekko",                 "apache/pekko",                "Web / DB / Actors"),
]

def strip_comments_and_strings(src: str) -> str:
    """Strip Scala comments (including nested /* */) and string/char literals while preserving newlines."""
    out = []
    i = 0
    n = len(src)
    block_depth = 0
    while i < n:
        c = src[i]
        nxt = src[i+1] if i + 1 < n else ''
        if block_depth > 0:
            if c == '/' and nxt == '*':
                block_depth += 1; out.append('  '); i += 2
            elif c == '*' and nxt == '/':
                block_depth -= 1; out.append('  '); i += 2
            else:
                out.append('\n' if c == '\n' else ' '); i += 1
            continue
        if c == '/' and nxt == '/':
            while i < n and src[i] != '\n':
                out.append(' '); i += 1
            continue
        if c == '/' and nxt == '*':
            block_depth = 1; out.append('  '); i += 2; continue
        if c == '"' and src[i:i+3] == '"""':
            out.append('   '); i += 3
            while i < n:
                if src[i:i+3] == '"""':
                    out.append('   '); i += 3
                    while i < n and src[i] == '"':
                        out.append(' '); i += 1
                    break
                out.append('\n' if src[i] == '\n' else ' '); i += 1
            continue
        if c == '"':
            out.append(' '); i += 1
            while i < n:
                if src[i] == '\\' and i + 1 < n:
                    out.append('  '); i += 2; continue
                if src[i] == '"':
                    out.append(' '); i += 1; break
                out.append('\n' if src[i] == '\n' else ' '); i += 1
            continue
        if c == "'" and i + 2 < n and (src[i+2] == "'" or (src[i+1] == '\\' and i + 3 < n and src[i+3] == "'")):
            if src[i+1] == '\\':
                out.append('    '); i += 4
            else:
                out.append('   '); i += 3
            continue
        out.append(c); i += 1
    return ''.join(out)

# Strict, low-false-positive patterns on cleaned source
RE_VAR_DECL = re.compile(r'(?<![A-Za-z0-9_])var\s+[A-Za-z_`]')
RE_MUT_COLL = re.compile(
    r'\b(?:scala\.collection\.mutable|collection\.mutable|'
    r'mutable\.(?:Map|HashMap|Set|HashSet|Buffer|ArrayBuffer|ListBuffer|Builder|Queue|Stack|Seq|IndexedSeq|LinkedHashMap|LongMap|TreeMap|BitSet|PriorityQueue|ArrayDeque|AnyRefMap)|'
    r'ArrayBuffer|ListBuffer|StringBuilder|'
    r'java\.util\.(?:HashMap|ArrayList|HashSet|LinkedList|TreeMap|LinkedHashMap|IdentityHashMap|WeakHashMap|BitSet|ArrayDeque))\b'
)
RE_ARRAY_ALLOC = re.compile(r'\b(?:new\s+Array\s*[\[\(]|Array\.ofDim\b|Array\.fill\b|Array\.tabulate\b|Array\.empty\b)')
RE_ARRAY_WRITE = re.compile(r'\b[A-Za-z_][A-Za-z0-9_]*\s*\([^()\n]{1,40}\)\s*=(?!=)')
RE_CONCURRENCY = re.compile(
    r'\b(?:synchronized|@volatile|java\.util\.concurrent|ConcurrentHashMap|ConcurrentLinkedQueue|CopyOnWriteArrayList|'
    r'AtomicBoolean|AtomicInteger|AtomicLong|AtomicReference|AtomicIntegerArray|AtomicReferenceArray|'
    r'ReentrantLock|CountDownLatch|Semaphore|CyclicBarrier|ThreadLocal|new\s+Thread\b|Thread\.sleep|'
    r'AbstractActor|ActorSystem|scala\.concurrent\.Promise|VarHandle|sun\.misc\.Unsafe)\b'
)
# Exclude pure value/marker types like java.io.Serializable, java.net.URI, java.nio.charset
RE_IO_OS_REFLECT = re.compile(
    r'\b(?:java\.io\.(?:File|FileInputStream|FileOutputStream|InputStream|OutputStream|Reader|Writer|BufferedReader|BufferedWriter|PrintWriter|PrintStream|RandomAccessFile|ByteArrayOutputStream|DataInputStream|DataOutputStream|ObjectInputStream|ObjectOutputStream|PipedInputStream|PipedOutputStream)\b|'
    r'java\.nio\.(?:file\.|channels\.|ByteBuffer|CharBuffer)\b|'
    r'java\.net\.(?:Socket|ServerSocket|DatagramSocket|HttpURLConnection|URLConnection|InetSocketAddress)\b|'
    r'java\.sql\.(?:Connection|Statement|PreparedStatement|ResultSet|DriverManager|DataSource)\b|'
    r'scala\.io\.Source|FileInputStream|FileOutputStream|SocketChannel|ServerSocketChannel|Files\.(?:read|write|create|delete|new|copy|move|exists)|'
    r'System\.currentTimeMillis|System\.nanoTime|System\.identityHashCode|System\.getenv|System\.getProperty|'
    r'java\.lang\.reflect|Class\.forName|scala\.util\.Random|java\.util\.Random|ThreadLocalRandom|'
    r'Runtime\.getRuntime|ProcessBuilder|println\s*\()\b'
)
RE_EXCEPTION = re.compile(r'\b(?:try|catch|throw)\b')
RE_PKG       = re.compile(r'^\s*package\s+([A-Za-z0-9_.]+)', re.M)

RE_OBJ_DECL = re.compile(r'^\s*(?:(?:private|protected|final|implicit|case|sealed|abstract|override|lazy|opaque|open|transparent|inline)\s*(?:\[[^\]]*\]\s*)?)*\bobject\s+[A-Za-z_`]')
RE_CLS_DECL = re.compile(r'^\s*(?:(?:private|protected|final|implicit|case|sealed|abstract|override|opaque|open|transparent|inline)\s*(?:\[[^\]]*\]\s*)?)*\b(?:class|trait|enum)\s+[A-Za-z_`]')
RE_DEF_DECL = re.compile(r'^\s*(?:(?:private|protected|final|implicit|override|inline|transparent|infix|open|abstract|@[\w.]+\s*(?:\([^)]*\))?)\s*(?:\[[^\]]*\]\s*)?)*\bdef\s+[A-Za-z_`]')

def analyze_scopes_and_defs(clean: str):
    """
    Multi-line-aware scope tracker distinguishing:
    - global_vars (direct members of `object` or top-level)
    - instance_vars (direct members/ctor params of `class`/`trait`/`enum`)
    - local_vars (inside `def` bodies)
    - global_mut_colls (direct mutable collection / atomic fields of `object`)
    """
    lines = clean.splitlines()
    # Stack entries: (kind, brace_depth_at_entry, indent_at_entry, uses_brace)
    scope_stack = []
    brace_depth = 0
    pending_kind = None      # 'object' | 'class' | 'def' waiting for opening '{' or ':'
    pending_indent = 0
    in_class_header = False  # tracks multi-line class(...) constructor parameter lists

    global_vars = 0
    instance_vars = 0
    local_vars = 0
    global_mut_colls = 0

    defs_total = 0
    defs_pure = 0
    defs_local_var_only = 0
    defs_impure = 0
    active_def = None

    def finish_def(d):
        nonlocal defs_total, defs_pure, defs_local_var_only, defs_impure
        body = "\n".join(d["lines"])
        if '=' not in body:
            return
        defs_total += 1
        has_mut_coll = bool(RE_MUT_COLL.search(body)) or (bool(RE_ARRAY_ALLOC.search(body)) and bool(RE_ARRAY_WRITE.search(body)))
        has_conc = bool(RE_CONCURRENCY.search(body))
        has_io   = bool(RE_IO_OS_REFLECT.search(body))
        has_var  = bool(RE_VAR_DECL.search(body))
        has_field_assign = bool(re.search(r'\b(?:this|[A-Z][A-Za-z0-9_]*)\.[a-z_][A-Za-z0-9_]*\s*=(?!=)', body))
        if has_mut_coll or has_conc or has_io or has_field_assign:
            defs_impure += 1
        elif has_var:
            defs_local_var_only += 1
        else:
            defs_pure += 1

    for line in lines:
        stripped = line.strip()
        if not stripped:
            if active_def is not None:
                active_def["lines"].append(line)
            continue
        indent = len(line) - len(line.lstrip(' \t'))

        # Close indentation-based scopes when dedented
        while scope_stack and (not scope_stack[-1][3]) and indent <= scope_stack[-1][2]:
            scope_stack.pop()

        # Check active_def end
        if active_def is not None:
            if active_def["uses_brace"]:
                if brace_depth <= active_def["start_brace"] and len(active_def["lines"]) > 0:
                    finish_def(active_def); active_def = None
            else:
                if indent <= active_def["start_indent"] and len(active_def["lines"]) > 0:
                    finish_def(active_def); active_def = None

        is_obj = bool(RE_OBJ_DECL.match(line))
        is_cls = (not is_obj) and bool(RE_CLS_DECL.match(line))
        is_def = (not is_obj) and (not is_cls) and bool(RE_DEF_DECL.match(line))

        if is_def and active_def is None:
            opens_b = stripped.count('{') > stripped.count('}')
            active_def = {
                "start_brace": brace_depth,
                "start_indent": indent,
                "uses_brace": opens_b,
                "lines": [line],
            }
        elif active_def is not None:
            active_def["lines"].append(line)
            if (not active_def["uses_brace"]) and stripped.count('{') > stripped.count('}') and len(active_def["lines"]) <= 4:
                active_def["uses_brace"] = True

        # Start pending scope for multi-line headers
        if is_obj:
            pending_kind = 'object'; pending_indent = indent; in_class_header = False
        elif is_cls:
            pending_kind = 'class'; pending_indent = indent; in_class_header = True
        elif is_def:
            pending_kind = 'def'; pending_indent = indent; in_class_header = False

        # Enclosing scope BEFORE opening braces on this line
        enclosing = scope_stack[-1][0] if scope_stack else 'top'

        # Classify `var` declarations
        var_matches = RE_VAR_DECL.findall(stripped)
        if var_matches:
            if is_cls or in_class_header:
                instance_vars += len(var_matches)
            elif enclosing == 'def' or (pending_kind == 'def' and not is_def):
                local_vars += len(var_matches)
            elif enclosing == 'class':
                instance_vars += len(var_matches)
            elif enclosing == 'object':
                global_vars += len(var_matches)
            else:
                global_vars += len(var_matches)

        # Check global object-level mutable collection / atomic field
        if enclosing == 'object' and not is_def and not is_cls and not in_class_header:
            if RE_MUT_COLL.search(stripped) or RE_ARRAY_ALLOC.search(stripped) or re.search(r'\bAtomic\w+\b', stripped):
                if re.search(r'\b(?:val|var|lazy\s+val)\b', stripped):
                    global_mut_colls += 1

        # Resolve pending_kind when '{' or Scala 3 ':' or 'def ... =' opens body
        net_braces = stripped.count('{') - stripped.count('}')
        if pending_kind is not None:
            if net_braces > 0:
                scope_stack.append((pending_kind, brace_depth, pending_indent, True))
                pending_kind = None; in_class_header = False
            elif stripped.endswith(':'):
                scope_stack.append((pending_kind, brace_depth, pending_indent, False))
                pending_kind = None; in_class_header = False
            elif pending_kind == 'def' and stripped.endswith('='):
                scope_stack.append(('def', brace_depth, pending_indent, False))
                pending_kind = None
            elif pending_kind == 'class' and ('{' in stripped and '}' in stripped and net_braces == 0):
                # single-line empty class body `{ }`
                pending_kind = None; in_class_header = False
            elif pending_kind == 'class' and indent <= pending_indent and not is_cls and not stripped.startswith(('extends', 'with', 'derives', ')', '(')):
                # bodyless case class ended
                pending_kind = None; in_class_header = False
            elif pending_kind == 'def' and indent <= pending_indent and not is_def and '=' not in stripped:
                # abstract def ended
                pending_kind = None

        brace_depth = max(0, brace_depth + net_braces)
        while scope_stack and scope_stack[-1][3] and brace_depth <= scope_stack[-1][1]:
            scope_stack.pop()

        if active_def is not None and active_def["uses_brace"] and brace_depth <= active_def["start_brace"]:
            finish_def(active_def); active_def = None

    if active_def is not None:
        finish_def(active_def)

    return {
        "global_vars": global_vars,
        "instance_vars": instance_vars,
        "local_vars": local_vars,
        "global_mut_colls": global_mut_colls,
        "defs_total": defs_total,
        "defs_pure": defs_pure,
        "defs_local_var_only": defs_local_var_only,
        "defs_impure": defs_impure,
    }

def classify_path(rel_path: str) -> str:
    """Return 'skip', 'test', or 'main'."""
    parts = [p.lower() for p in rel_path.split(os.sep)]
    # Exclude benchmarks, resources, sbt-test fixtures, examples, docs, build scripts
    for p in parts:
        if p in ('resources', 'sbt-test', 'bench', 'benchmarks', 'jmh', 'examples', 'example', 'samples', 'sample', 'docs', 'microsite', 'website', 'project', 'target', 'scalafmt-benchmarks'):
            return 'skip'
        if 'benchmark' in p or 'sbt-test' in p:
            return 'skip'
    # Test paths
    if any(p in ('test', 'tests', 'it', 'testkit', 'testing', 'compiler-bridge-test', 'multi-jvm') or p.endswith('-test') or p.endswith('-tests') for p in parts):
        return 'test'
    base = os.path.basename(rel_path)
    if base.endswith(('Test.scala', 'Spec.scala', 'Suite.scala', 'Tests.scala', 'Specs.scala')):
        return 'test'
    return 'main'

def analyze_file(path: str, rel_path: str, kind: str):
    try:
        raw = open(path, 'r', encoding='utf-8', errors='ignore').read()
    except Exception:
        return None
    clean = strip_comments_and_strings(raw)
    loc = sum(1 for ln in clean.splitlines() if ln.strip())
    if loc == 0:
        return None

    sc = analyze_scopes_and_defs(clean)
    has_mut_coll   = bool(RE_MUT_COLL.search(clean))
    has_arr_mut    = bool(RE_ARRAY_ALLOC.search(clean)) and bool(RE_ARRAY_WRITE.search(clean))
    has_conc       = bool(RE_CONCURRENCY.search(clean))
    has_io         = bool(RE_IO_OS_REFLECT.search(clean))
    has_exc        = bool(RE_EXCEPTION.search(clean))
    has_global_mut = (sc["global_vars"] > 0) or (sc["global_mut_colls"] > 0)
    has_inst_var   = sc["instance_vars"] > 0
    has_local_var  = sc["local_vars"] > 0

    if has_conc or has_io or has_global_mut:
        zone = "Z3_conc_global_io"
    elif has_mut_coll or has_arr_mut or has_inst_var:
        zone = "Z2_mut_coll_inst"
    elif has_local_var:
        zone = "Z1_local_var_only"
    else:
        zone = "Z0_strictly_pure"

    pkg_m = RE_PKG.search(clean)
    pkg = pkg_m.group(1) if pkg_m else os.path.dirname(rel_path)

    return {
        "rel": rel_path,
        "kind": kind,
        "loc": loc,
        "pkg": pkg,
        "zone": zone,
        "has_mut_coll": has_mut_coll or has_arr_mut,
        "has_conc": has_conc,
        "has_io": has_io,
        "has_exc": has_exc,
        "has_global_mut": has_global_mut,
        **sc,
    }

def main():
    results = []
    corpus = collections.Counter()
    corpus_main = collections.Counter()
    corpus_main_loc = collections.Counter()
    corpus_test = collections.Counter()

    for dir_name, repo_name, stratum in REPO_META:
        rpath = os.path.join(REPOS_DIR, dir_name)
        if not os.path.isdir(rpath):
            continue
        main_zones = collections.Counter()
        main_loc_z = collections.Counter()
        test_zones = collections.Counter()
        pkg_files  = collections.defaultdict(list)
        stats = collections.Counter()

        for root, dirs, files in os.walk(rpath):
            dirs[:] = [d for d in dirs if not d.startswith('.') and d not in ('target', 'docs', 'website', 'project')]
            for f in files:
                if not f.endswith('.scala'):
                    continue
                full = os.path.join(root, f)
                rel = os.path.relpath(full, rpath)
                kind = classify_path(rel)
                if kind == 'skip':
                    stats["skipped_files"] += 1
                    continue
                info = analyze_file(full, rel, kind)
                if not info:
                    continue
                if kind == 'test':
                    stats["test_files"] += 1
                    stats["test_loc"] += info["loc"]
                    test_zones[info["zone"]] += 1
                    corpus_test[info["zone"]] += 1
                else:
                    stats["main_files"] += 1
                    stats["main_loc"] += info["loc"]
                    main_zones[info["zone"]] += 1
                    main_loc_z[info["zone"]] += info["loc"]
                    corpus_main[info["zone"]] += 1
                    corpus_main_loc[info["zone"]] += info["loc"]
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

        pkg_pure_core = pkg_mixed = pkg_impure_shell = pkg_eligible = 0
        for pkg, zlist in pkg_files.items():
            if len(zlist) < 3:
                continue
            pkg_eligible += 1
            frac = sum(1 for z in zlist if z in ("Z0_strictly_pure", "Z1_local_var_only")) / len(zlist)
            if frac >= 0.80: pkg_pure_core += 1
            elif frac <= 0.20: pkg_impure_shell += 1
            else: pkg_mixed += 1

        results.append({
            "repo": repo_name, "stratum": stratum, "stats": dict(stats),
            "main_zones": dict(main_zones), "main_loc_by_zone": dict(main_loc_z),
            "test_zones": dict(test_zones),
            "pkg_clustering": {
                "pkgs_ge3": pkg_eligible, "pure_core_ge80": pkg_pure_core,
                "mixed_20_80": pkg_mixed, "impure_shell_le20": pkg_impure_shell,
            },
        })
        for k, v in stats.items():
            corpus[k] += v

    with open(OUT_JSON, "w") as f:
        json.dump({"repos": results, "corpus_totals": dict(corpus),
                   "corpus_main_zones": dict(corpus_main),
                   "corpus_main_loc": dict(corpus_main_loc),
                   "corpus_test_zones": dict(corpus_test)}, f, indent=2)

    print("=== TABLE 1: MAIN FILES (COUNT-WEIGHTED) BY ARFATECT ZONE ===")
    hdr = "%-28s %-17s %5s %7s %7s %7s %7s %8s %7s"
    print(hdr % ("Repository", "Stratum", "Files", "Z0:Pure", "Z1:LocV", "Z0+Z1", "Z2:Mut", "Z3:C/G/I", "GlobMut"))
    print("-" * 98)
    for r in results:
        mf = r["stats"].get("main_files", 0) or 1
        mz = r["main_zones"]
        z0 = 100*mz.get("Z0_strictly_pure",0)/mf
        z1 = 100*mz.get("Z1_local_var_only",0)/mf
        z2 = 100*mz.get("Z2_mut_coll_inst",0)/mf
        z3 = 100*mz.get("Z3_conc_global_io",0)/mf
        gm = 100*r["stats"].get("main_global_mut_files",0)/mf
        print("%-28s %-17s %5d %6.1f%% %6.1f%% %6.1f%% %6.1f%% %7.1f%% %6.1f%%" % (r["repo"], r["stratum"], mf, z0, z1, z0+z1, z2, z3, gm))
    tmf = corpus["main_files"] or 1
    print("-" * 98)
    print("%-28s %-17s %5d %6.1f%% %6.1f%% %6.1f%% %6.1f%% %7.1f%% %6.1f%%" % (
        "CORPUS TOTAL (MAIN FILES)", "All 12 repos", tmf,
        100*corpus_main["Z0_strictly_pure"]/tmf, 100*corpus_main["Z1_local_var_only"]/tmf,
        100*(corpus_main["Z0_strictly_pure"]+corpus_main["Z1_local_var_only"])/tmf,
        100*corpus_main["Z2_mut_coll_inst"]/tmf, 100*corpus_main["Z3_conc_global_io"]/tmf,
        100*corpus["main_global_mut_files"]/tmf))

    print("\n=== TABLE 2: MAIN CODE (LOC-WEIGHTED) BY ARFATECT ZONE ===")
    hdr2 = "%-28s %8s %7s %7s %7s %7s %8s | %6s %6s %6s"
    print(hdr2 % ("Repository", "MainLOC", "Z0:Pure", "Z1:LocV", "Z0+Z1", "Z2:Mut", "Z3:C/G/I", "MutCol", "Conc%", "IO%"))
    print("-" * 102)
    for r in results:
        ml = r["stats"].get("main_loc", 0) or 1
        mf = r["stats"].get("main_files", 0) or 1
        lz = r["main_loc_by_zone"]
        z0 = 100*lz.get("Z0_strictly_pure",0)/ml
        z1 = 100*lz.get("Z1_local_var_only",0)/ml
        z2 = 100*lz.get("Z2_mut_coll_inst",0)/ml
        z3 = 100*lz.get("Z3_conc_global_io",0)/ml
        print("%-28s %8d %6.1f%% %6.1f%% %6.1f%% %6.1f%% %7.1f%% | %5.1f%% %5.1f%% %5.1f%%" % (
            r["repo"], ml, z0, z1, z0+z1, z2, z3,
            100*r["stats"].get("main_mut_coll_files",0)/mf,
            100*r["stats"].get("main_conc_files",0)/mf,
            100*r["stats"].get("main_io_files",0)/mf))
    tml = corpus["main_loc"] or 1
    print("-" * 102)
    print("%-28s %8d %6.1f%% %6.1f%% %6.1f%% %6.1f%% %7.1f%% | %5.1f%% %5.1f%% %5.1f%%" % (
        "CORPUS TOTAL (MAIN LOC)", tml,
        100*corpus_main_loc["Z0_strictly_pure"]/tml, 100*corpus_main_loc["Z1_local_var_only"]/tml,
        100*(corpus_main_loc["Z0_strictly_pure"]+corpus_main_loc["Z1_local_var_only"])/tml,
        100*corpus_main_loc["Z2_mut_coll_inst"]/tml, 100*corpus_main_loc["Z3_conc_global_io"]/tml,
        100*corpus["main_mut_coll_files"]/tmf, 100*corpus["main_conc_files"]/tmf, 100*corpus["main_io_files"]/tmf))

    print("\n=== TABLE 3: METHOD (def) PURITY & VAR SCOPE BREAKDOWN (MAIN) ===")
    hdr3 = "%-28s %7s %6s %6s %6s | %6s %7s %7s %7s"
    print(hdr3 % ("Repository", "Defs", "Pure%", "LocV%", "Imp%", "LocVar", "InstVar", "GlobVar", "GlobCol"))
    print("-" * 92)
    for r in results:
        s = r["stats"]
        dt = s.get("defs_total", 0) or 1
        print("%-28s %7d %5.1f%% %5.1f%% %5.1f%% | %6d %7d %7d %7d" % (
            r["repo"], dt, 100*s.get("defs_pure",0)/dt, 100*s.get("defs_local_var",0)/dt, 100*s.get("defs_impure",0)/dt,
            s.get("local_vars",0), s.get("instance_vars",0), s.get("global_vars",0), s.get("global_mut_colls",0)))
    td = corpus["defs_total"] or 1
    print("-" * 92)
    print("%-28s %7d %5.1f%% %5.1f%% %5.1f%% | %6d %7d %7d %7d" % (
        "CORPUS TOTAL (MAIN)", td, 100*corpus["defs_pure"]/td, 100*corpus["defs_local_var"]/td, 100*corpus["defs_impure"]/td,
        corpus["local_vars"], corpus["instance_vars"], corpus["global_vars"], corpus["global_mut_colls"]))

    print("\n=== TABLE 4: PACKAGE CLUSTERING (pkgs >= 3 main files) & TEST SUITES ===")
    hdr4 = "%-28s %4s %11s %11s %11s | %5s %7s %7s %7s"
    print(hdr4 % ("Repository", "Pkgs", "Pure>=80%", "Mixed", "Imp<=20%", "Tests", "T:Z0+Z1", "T:Z2", "T:Z3"))
    print("-" * 104)
    tp = tpc = tmx = tis = 0
    for r in results:
        pc = r["pkg_clustering"]
        n = pc["pkgs_ge3"]
        tp += n; tpc += pc["pure_core_ge80"]; tmx += pc["mixed_20_80"]; tis += pc["impure_shell_le20"]
        tf = r["stats"].get("test_files", 0) or 1
        tz = r["test_zones"]
        tz01 = 100*(tz.get("Z0_strictly_pure",0)+tz.get("Z1_local_var_only",0))/tf
        tz2  = 100*tz.get("Z2_mut_coll_inst",0)/tf
        tz3  = 100*tz.get("Z3_conc_global_io",0)/tf
        p_s = "%3d (%4.1f%%)" % (pc["pure_core_ge80"], 100*pc["pure_core_ge80"]/n) if n else "  0 ( 0.0%)"
        m_s = "%3d (%4.1f%%)" % (pc["mixed_20_80"], 100*pc["mixed_20_80"]/n) if n else "  0 ( 0.0%)"
        i_s = "%3d (%4.1f%%)" % (pc["impure_shell_le20"], 100*pc["impure_shell_le20"]/n) if n else "  0 ( 0.0%)"
        print("%-28s %4d %11s %11s %11s | %5d %6.1f%% %6.1f%% %6.1f%%" % (r["repo"], n, p_s, m_s, i_s, tf, tz01, tz2, tz3))
    ttf = corpus["test_files"] or 1
    print("-" * 104)
    print("%-28s %4d %3d (%4.1f%%) %3d (%4.1f%%) %3d (%4.1f%%) | %5d %6.1f%% %6.1f%% %6.1f%%" % (
        "CORPUS TOTAL", tp, tpc, 100*tpc/max(tp,1), tmx, 100*tmx/max(tp,1), tis, 100*tis/max(tp,1),
        ttf, 100*(corpus_test["Z0_strictly_pure"]+corpus_test["Z1_local_var_only"])/ttf,
        100*corpus_test["Z2_mut_coll_inst"]/ttf, 100*corpus_test["Z3_conc_global_io"]/ttf))

if __name__ == "__main__":
    main()
