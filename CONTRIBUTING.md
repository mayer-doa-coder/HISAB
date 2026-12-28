# Contributing to HISAB

Start with [the handoff](docs/PROGRESS.md) and the current task in the [roadmap](HISAB_Build_Roadmap.md). Follow [the shared project instructions](AGENTS.md) and keep changes focused on one observable behavior.

- State the expected outcome and failure cases. Link relevant feature and decision IDs from the [specification](HISAB_Complete_Project_Research.md).
- Use synthetic data and local tools at zero cost. Keep credentials, signing keys, real shop records, participant data and sealed evaluation material outside the repository, build outputs, logs and screenshots.
- Run [checks for the affected code](scripts/README.md). Describe what passed, failed or remains untested. Distinguish simulations from working features.
- Review the diff, include reproducible commands and update the handoff after substantive work. Never edit the historical source archive.

## Before committing

Run `python scripts/check_git_exclusions.py`, `git status --short --untracked-files=all` and `git diff --check` from the root. Review new files separately because they do not appear in the unstaged diff. Leave [ethics templates](research/ethics/templates/) and [usability templates](research/usability/templates/) blank. After staging your intended files, inspect `git diff --cached` before committing.
