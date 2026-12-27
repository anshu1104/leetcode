"""Import a local JSON array of solutions and refresh the GitHub index."""
import json
import re
import sys
from pathlib import Path

root = Path(__file__).resolve().parent
base = root / "solutions"
readme = root / "README.md"
start, end = "<!-- index:start -->", "<!-- index:end -->"
levels = ("Easy", "Medium", "Hard")
extensions = "java py cpp c cs js ts go rs kt swift rb sql scala php dart sh mjs".split()


def validate(row):
    if type(row["id"]) is not int or row["id"] < 1:
        raise ValueError("Expected a positive problem number")
    for field, pattern in {
        "topic": r"[A-Za-z][A-Za-z0-9-]*",
        "slug": r"[a-z0-9]+(?:-[a-z0-9]+)*",
        "title": r"[^\r\n|<>\[\]]+",
    }.items():
        if not re.fullmatch(pattern, row[field]):
            raise ValueError(f"Invalid {field} for #{row['id']}")
    if row["difficulty"] not in levels or row["extension"] not in extensions:
        raise ValueError(f"Check difficulty and extension for #{row['id']}")
    if not row["code"].strip() or row["code"].strip() == "<your accepted code>":
        raise ValueError(f"Missing code for #{row['id']}")


def source(row):
    folder = base / row["topic"] / f"{row['id']:04d}-{row['slug']}"
    return folder / ("Solution." + row["extension"])


def index(rows):
    counts = [f"{sum(r['difficulty'] == level for r in rows)} {level}" for level in levels]
    lines = [" · ".join([f"**{len(rows)} problems archived**"] + counts)]
    for topic in sorted({r["topic"] for r in rows}):
        group = sorted((r for r in rows if r["topic"] == topic), key=lambda r: r["id"])
        lines.extend(["", f"### {topic.replace('-', ' ')} ({len(group)})", "",
                      "| # | Question | Difficulty | Solution |", "|---:|:---|:---|:---|"])
        for r in group:
            question = f"[{r['title']}](https://leetcode.com/problems/{r['slug']}/)"
            path = source(r).relative_to(root).as_posix()
            lines.append(f"| {r['id']} | {question} | {r['difficulty']} | [Code]({path}) |")
    return "\n".join(lines)


def main():
    if len(sys.argv) != 2:
        sys.exit("Usage: python3 archive.py ../accepted.json")
    records = json.loads(Path(sys.argv[1]).read_text(encoding="utf-8"))
    if not isinstance(records, list):
        sys.exit("Expected a JSON array")
    before, middle = readme.read_text(encoding="utf-8").split(start)
    _, after = middle.split(end)
    saved = {}
    for meta in base.glob("*/*/problem.json"):
        row = json.loads(meta.read_text(encoding="utf-8"))
        validate(dict(row, code=source(row).read_text(encoding="utf-8")))
        saved[row["id"]] = row
    pending = {}
    for row in records:
        validate(row)
        number = row["id"]
        if number in saved or number in pending:
            print(f"Skipped duplicate #{number}")
            continue
        if source(row).parent.exists():
            sys.exit(f"Review existing folder for #{number}")
        pending[number] = row
    for number, row in pending.items():
        path = source(row)
        path.parent.mkdir(parents=True)
        with path.open("x", encoding="utf-8") as out:
            out.write(row["code"])
        saved[number] = {k: row[k] for k in ("id", "title", "topic", "slug", "difficulty", "extension")}
        path.with_name("problem.json").write_text(
            json.dumps(saved[number], indent=2) + "\n", encoding="utf-8")
    if saved:
        readme.write_text(before + start + "\n" + index(list(saved.values())) +
                          "\n" + end + after, encoding="utf-8")
    print(f"Added {len(pending)}. Archived {len(saved)}.")


if __name__ == "__main__":
    main()
