"""Audit HISAB's verification references without running product or study tests."""

import re
import sys
from collections import Counter, defaultdict
from functools import lru_cache
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
DOCS = ROOT / "docs"
SPEC = ROOT / "HISAB_Complete_Project_Research.md"
ROADMAP = ROOT / "HISAB_Build_Roadmap.md"
MAP = DOCS / "Verification_Map.md"
REGISTER = DOCS / "Verification_Scenarios.md"
PREVIEW = DOCS / "Preview_Scenarios.md"
STATES = ("Completed", "Pending", "Blocked", "Future")
DECISION = r"D-[A-M]\d+(?:\.\d+)?"


@lru_cache(maxsize=None)
def read(path):
    return path.read_text(encoding="utf-8")


def require(condition, message):
    if not condition:
        raise ValueError(message)


def same(actual, expected, name):
    extra = Counter(actual) - Counter(expected)
    missing = Counter(expected) - Counter(actual)
    require(not extra and not missing, f"{name}: missing {list(missing)}, extra {list(extra)}")


def section(lines, start, stop):
    first = next(i for i, line in enumerate(lines) if line.startswith(start))
    last = next(i for i, line in enumerate(lines) if i > first and line.startswith(stop))
    return {i + 1: lines[i] for i in range(first + 1, last) if lines[i].strip()}


def fields(line):
    return [part.strip() for part in line.strip("|").split("|")]


def rows(document, prefix):
    return [fields(line) for line in document.splitlines() if line.startswith("| " + prefix)]


def numbers(value):
    """Expand source-line references such as 1948, 1951–1953 or L1948–L1950."""
    result = []
    for item in value.replace("L", "").split(", "):
        start, _, end = item.partition("–")
        require(int(start) <= int(end or start), f"Reversed range {item}")
        result.extend(range(int(start), int(end or start) + 1))
    return result


def decisions(text):
    """Expand abbreviated ranges. Leave parent topics for the caller."""
    result = set()
    for key, end in re.findall(rf"({DECISION})(?:–(\d+))?", text):
        if end:
            prefix, start = re.fullmatch(r"(D-[A-M](?:\d+\.)?)(\d+)", key).groups()
            result.update(prefix + str(n) for n in range(int(start), int(end) + 1))
        else:
            result.add(key)
    return result


@lru_cache(maxsize=None)
def anchors(path):
    return {re.sub(r"[^\w -]", "", h.lower()).replace(" ", "-")
            for h in re.findall(r"^#+ (.+)$", read(path), re.M)}


def links(path, document):
    for target in re.findall(r"\]\(([^)]+)\)", document):
        if "://" in target:
            continue
        name, _, fragment = target.partition("#")
        dest = (path.parent / name).resolve() if name else path
        require(dest.is_file(), f"{path.name}: missing file {name}")
        if not fragment:
            continue
        if re.fullmatch(r"L\d+", fragment):
            require(0 < int(fragment[1:]) <= len(read(dest).splitlines()), target)
        else:
            require(fragment in anchors(dest), f"{path.name}: broken link {target}")


def source_ref(number, label=None):
    return f"[{label or 'L' + str(number)}](../{SPEC.name}#L{number})"


def check(index, register):
    spec = read(SPEC).splitlines()
    features = {fields(line)[0]: (n, fields(line)) for n, line in
                section(spec, "## 3. ", "### 3.1 ").items() if line.startswith("| F")}
    cases = {n: line for n, line in section(spec, "### 18.1 ", "### 18.2 ").items()
             if line.startswith("| ") and not line.startswith("| Requirement group ")}
    approvals = re.findall(rf"^\*\*Approved · ({DECISION}) ·", "\n".join(
        section(spec, "## 21. ", "### 21.1 ").values()), re.M)
    tasks = re.findall(r"^\| (\d\d\.\d\d) \|", read(ROADMAP), re.M)
    research = {fields(line)[0]: n for n, line in
                section(spec, "## 16. ", "### 16.1 ").items() if re.match(r"^\| RQ\d", line)}
    gates = section(spec, "# 34. Research Release", "<!-- END ORIGINAL: PRD.md")
    gates = {n: line for n, line in gates.items() if line.startswith("- ")}
    release = section(spec, "## 22. ", "**Conclusion:")
    pv = re.findall(r"^\| (PV\d+) ·", read(PREVIEW), re.M)
    same(features.keys(), [f"F{i:02}" for i in range(1, 24)], "feature IDs")
    same(research.keys(), [f"RQ{i}" for i in range(1, 6)], "RQ IDs")
    same(pv, [f"PV{i:02}" for i in range(1, 14)], "preview IDs")
    for group, expected in [(cases, 187), (approvals, 144), (tasks, 139),
                            (gates, 13), (release, 14)]:
        require(len(group) == len(set(group)) == expected, f"Review source count {expected}")

    by_feature = defaultdict(list)
    by_rule = defaultdict(set)
    used_rules, used_tasks = set(), set()
    states = Counter()

    def trace(label, rules, work, status, evidence):
        require(status in STATES and evidence, f"{label}: missing status or evidence")
        for rule in rules:
            require(rule in approvals, f"{label}: unknown approval {rule}")
            used_rules.add(rule)
        for task in work.split(", "):
            start, _, end = task.partition("–")
            require(start in tasks and (not end or end in tasks), f"{label}: invalid task {task}")
            span = tasks[tasks.index(start):tasks.index(end or start) + 1]
            require(span, f"{label}: reversed tasks {task}")
            used_tasks.update(span)

    entries = rows(register, "[L")
    same([r[0] for r in entries], [source_ref(n) for n in cases], "scenario links")
    groups = {}
    for section_text in register.split("\n## ")[1:]:
        heading, _, body = section_text.partition("\n")
        for entry in rows(body, "[L"):
            groups[entry[0]] = heading.lower().replace(" ", "-")
    for n, entry in zip(cases, entries):
        ref, title, ids, rules, work, status, outcome = entry
        require(ref == source_ref(n) and title == fields(cases[n])[0], f"L{n}: source mismatch")
        fs, ds = ids.split(", "), set(rules.split(", "))
        require(set(fs) <= features.keys(), f"L{n}: unknown feature {fs}")
        for start, end in re.findall(r"F(\d\d)(?:–F(\d\d))?", title):
            for i in range(int(start), int(end or start) + 1):
                require(f"F{i:02}" in fs, f"L{n}: missing F{i:02}")
        for key in decisions(cases[n]):
            required = {d for d in approvals if d == key or d.startswith(key + ".")}
            require(required and required <= ds, f"L{n}: missing approval {key}")
        trace(ref, ds, work, status, outcome)
        states[status] += 1
        for feature in fs:
            by_feature[feature].append(n)
            by_rule[feature].update(ds)

    feature_rows = rows(index, "[F")
    same([r[0] for r in feature_rows], [source_ref(n, f) for f, (n, _) in features.items()],
         "feature links")
    for ref, title, refs, questions in feature_rows:
        key = ref[1:4]
        _, feature = features[key]
        require(title == feature[1] and by_feature[key], f"{key}: title or coverage")
        missing = decisions(feature[3]) - by_rule[key]
        require(not missing, f"{key}: missing feature decisions {missing}")
        linked = []
        for label, anchor in re.findall(r"\[([\d–]+)\]\(Verification_Scenarios.md#([^)]+)\)", refs):
            for n in numbers(label):
                require(groups.get(source_ref(n)) == anchor,
                        f"{key}: L{n} linked to wrong section")
                linked.append(n)
        same(linked, by_feature[key], f"{key}: reverse lookup")
        require(questions == "Functional checks only" or
                set(questions.split(", ")) <= research.keys(), f"{key}: invalid RQ")

    for key, work, status, evidence in rows(index, "D-"):
        trace(key, [key], work, status, evidence)
    same(used_rules, approvals, "approvals in scenario and governance rows")
    same(used_tasks, tasks, "roadmap tasks")
    previews = rows(index, "PV")
    same([r[0] for r in previews], pv, "preview coverage")
    preview_scope = {r[0].split()[0]: r[2] for r in rows(read(PREVIEW), "PV")}
    for key, scope, status, evidence in previews:
        require(scope == preview_scope[key], f"{key}: preview scope differs from source")
        require(decisions(scope) <= set(approvals), f"{key}: unknown decision")
        has_record = "](evidence/" in evidence or "](Preview_Scenarios.md#" in evidence
        require(status in STATES and has_record, f"{key}: preview evidence")
    questions = rows(index, "[RQ")
    same([r[0] for r in questions], [source_ref(n, k) for k, n in research.items()], "RQs")
    for ref, refs, work, status, evidence in questions:
        require(set(numbers(refs)) <= cases.keys(), f"{ref}: invalid case")
        trace(ref, decisions(evidence), work, status, evidence)

    release_rows = rows(index, "[L")
    same([r[0] for r in release_rows], [source_ref(n) for n in gates | release], "release links")
    for row in release_rows:
        n = int(row[0][2:6])
        if n in gates:
            ref, scope, refs, work, status, evidence = row
            require("F" in scope and set(numbers(refs)) <= cases.keys(), f"{ref}: missing gate cases")
            trace(ref, [], work, status, evidence)
        else:
            ref, rules, work, status, evidence = row
            require(decisions(release[n]) <= decisions(rules), f"{ref}: missing approval")
            trace(ref, rules.split(", "), work, status, evidence)
    open_cases = defaultdict(list)
    notes = [r for r in rows(index, "L") if re.match(r"L\d", r[0])]
    for refs, status, evidence in notes:
        require(status in STATES and evidence, f"{refs}: incomplete status note")
        open_cases[status].extend(numbers(refs))
    for state in ("Pending", "Blocked"):
        same(open_cases[state], [n for n, row in zip(cases, entries) if row[5] == state],
             f"{state} explanations")
    for state in STATES:
        require(re.search(rf"\b{states[state]} {state.lower()}\b", index), f"Stale total for {state}")
    for path, doc in [(MAP, index), (REGISTER, register)]:
        links(path, doc)
    print("PASS: 23 features, 187 scenarios, 144 approvals, 139 tasks, 13 previews, 5 RQs")
    print("PASS: 13 release conditions, 14 publication checklist entries, local map links")
    print("Whole cases:", ", ".join(f"{s} {states[s]}" for s in STATES))


if __name__ == "__main__":
    try:
        check(read(MAP), read(REGISTER))
    except (ValueError, KeyError, StopIteration) as error:
        sys.exit(f"Verification map failed: {error}")
