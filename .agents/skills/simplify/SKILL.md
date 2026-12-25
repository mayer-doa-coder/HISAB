---
name: simplify
description: Simplify recently changed HISAB code while preserving its behavior.
---

Inspect the current diff or the user's specified scope and the requirements for the affected behavior. Remove avoidable duplication or indirection and reuse existing code where that keeps the behavior clear. Keep changes local to the requested scope.

Preserve contracts, translations, access checks, calculations, offline behavior and error handling. Review the resulting diff and run focused checks for the affected behavior. Report the changes and the checks that ran.
