---
name: security-review
description: Perform a defensive review of changes in the local HISAB repository.
---

Review the current changes, including relevant new files, against the applicable project requirements. Prioritize authorization and shop isolation, enrollment and session handling, data storage, sensitive logging and exposure of credentials. Review offline and retry paths if they change access or expose data.

Report actionable findings with severity, file and line, impact, evidence and a mitigation. Use source inspection and existing defensive checks. Keep the review local and read-only. Report gaps and checks that did not run.
