"""Test Git path rules and check that public CSV templates still have only headers."""

import subprocess
from pathlib import Path


ROOT = Path(__file__).resolve().parents[1]
EXCLUDED = {
    ".env",
    "server/.env.local",
    "server/production.env",
    "server/.npmrc",
    "server/secrets/client.json",
    "android/local.properties",
    "android/domain/bin/main/example.kt",
    "android/app/google-services.json",
    "android/keystore.properties",
    "android/signing/release.jks",
    "android/app/build/outputs/apk/debug/app-debug.apk",
    "server/node_modules/example/index.js",
    "server/pgdata/base/test",
    "server/local-data/pg/package.json",
    "server/exports/transactions.csv",
    "shop.db-wal",
    "shop.sqlite3",
    "backups/sample.zip",
    "research/private/participant.csv",
    "research/consent/example.pdf",
    "research/data/identity-links.csv",
    "research/data/raw/session.json",
    "research/participants/example.csv",
    "research/data/sealed/questions.jsonl",
    "research/language/heldout/v1/items.jsonl",
    "research/forecasting/synthetic/v1/reserved/targets.csv",
    "research/suggestions/public/v1/reserved/baskets.csv",
    "research/restricted/example.csv",
    "research/ethics/Identity.csv",
    "research/ethics/Publication-signed.pdf",
    "research/ethics/templates/Decisions - Copy.csv",
    "research/ethics/working/Permissions.csv",
    "research/usability/Session_Sheet.csv",
    "research/usability/templates/Observation_Sheet - Copy.csv",
    "research/usability/working/answers.xlsx",
    "research/usability/export.pdf",
}
TEMPLATES = {
    "research/ethics/templates/Decisions.csv",
    "research/ethics/templates/Identity.csv",
    "research/ethics/templates/Permissions.csv",
    "research/ethics/templates/Retention.csv",
    "research/usability/templates/Observation_Sheet.csv",
    "research/usability/templates/Questionnaire_Responses.csv",
    "research/usability/templates/Session_Sheet.csv",
}
PUBLIC = {
    *TEMPLATES,
    "server/.env.example",
    "server/package-lock.json",
    "server/src/main.ts",
    "server/migrations/001_create_hisab.sql",
    ".github/workflows/server.yml",
    "android/gradle.lockfile",
    "android/domain/src/main/kotlin/example.kt",
    "android/app/gradle.lockfile",
    "android/gradle/wrapper/gradle-wrapper.jar",
    "research/data/synthetic/example.csv",
    "research/language/v1.sha256",
    "research/language/dev/v1/generator.py",
    "research/public/dataset-card.md",
    "research/templates/consent-en.md",
    "research/ethics/Participation.bn.md",
    "research/ethics/Participation.en.md",
    "research/ethics/Publication.md",
    "HISAB_Complete_Project_Research.md",
}


def main() -> None:
    result = subprocess.run(
        ["git", "check-ignore", "--no-index", "-z", "--stdin"],
        input=("\0".join(sorted(EXCLUDED | PUBLIC)) + "\0").encode("utf-8"),
        cwd=ROOT,
        stdout=subprocess.PIPE,
    )
    if result.returncode not in (0, 1):
        result.check_returncode()
    ignored = set(result.stdout.decode("utf-8").split("\0")) - {""}
    if ignored != EXCLUDED:
        raise SystemExit(
            f"Missing exclusions: {sorted(EXCLUDED - ignored)}\n"
            f"Unexpected exclusions: {sorted(ignored & PUBLIC)}"
        )
    tracked = subprocess.check_output(
        ["git", "ls-files", "--cached", "--ignored", "--exclude-per-directory=.gitignore"],
        cwd=ROOT,
    )
    if tracked:
        raise SystemExit("Already tracked files match project exclusions. Review privately.")
    for template in sorted(TEMPLATES):
        with (ROOT / template).open("rb") as sheet:
            if not sheet.readline().strip() or sheet.read(1):
                raise SystemExit(f"Expected only a blank template header in {template}")
    print(f"PASS {len(EXCLUDED)} excluded paths, {len(PUBLIC)} public paths, "
          f"{len(TEMPLATES)} header-only templates, no tracked exclusions")


if __name__ == "__main__":
    main()
