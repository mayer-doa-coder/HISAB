---
description: Review HISAB changes for correctness and regressions
argument-hint: "[path or comparison base]"
---

Use AGENTS.md and the decision IDs, requirements and verification checks for the changed behavior. Review the current working tree, including staged changes and relevant new files. If an argument is supplied, use it to scope the review.

Report actionable findings in order of severity. Give the file and line, the circumstances in which the problem occurs, and the expected behavior. Check for missing verification where a concrete regression could pass unnoticed. Identify checks run and gaps in the available evidence. If you find no actionable issues, say so. Keep the review local and read-only.
