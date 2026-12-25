"""Test Git path rules with fictional names only. Never open private files."""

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
    "research/restricted/example.csv",
}
PUBLIC = {
    "server/.env.example",
    "server/package-lock.json",
    "server/src/index.ts",
    "android/gradle.lockfile",
    "android/domain/src/main/kotlin/example.kt",
    "android/app/gradle.lockfile",
    "android/gradle/wrapper/gradle-wrapper.jar",
    "research/data/synthetic/example.csv",
    "research/public/dataset-card.md",
    "research/templates/consent-en.md",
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
    print(f"PASS {len(EXCLUDED)} excluded paths, {len(PUBLIC)} public paths, no tracked exclusions")


if __name__ == "__main__":
    main()
