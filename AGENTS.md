# HISAB project instructions

Apply these instructions throughout the project, including when switching assistants. Keep shared rules here. The root `CLAUDE.md` imports this file.

## Resume from the repository

1. Read [docs/PROGRESS.md](docs/PROGRESS.md) first. Check the current branch, `git status --short`, relevant diffs and untracked files. Preserve existing work, including unfinished changes from another session. If the record is stale, reconcile it with the actual files and checks.
2. Read the opening strategy and the current stage in [HISAB_Build_Roadmap.md](HISAB_Build_Roadmap.md). For “continue”, resume the recorded next action, verify dependencies and proceed within the requested scope. For a question or review, answer that request without starting unrelated implementation.
3. Consult the relevant sections of [HISAB_Complete_Project_Research.md](HISAB_Complete_Project_Research.md). Use §21 for the 144 approved decisions, §§1–10 for behavior, §18.1 for verification and §§16–17 and 22 for research and release. Look up the task’s decision IDs and feature IDs. Appendices A–D are historical evidence. Preserve the original source archive byte for byte.
4. Follow the owner’s latest explicit instructions. Reuse settled decisions across sessions. If new work conflicts with an approved requirement, resolve it from the current specification or ask one focused question if a choice really is required. Record explicit changes in the affected documents. Keep implementation suggestions separate from approved decisions.

For quick lookup in §21, search for the exact approval heading, such as `Approved · D-F2 ·`. D-A and D-B cover scope and sources, D-C accounts, D-D money and baki, D-E inventory, D-F sync and recovery, D-G data, D-H interface and questions, D-I forecasts, D-J cart suggestions, D-K benchmarks, D-L research participation and D-M release.

## How to build

- Follow the roadmap’s combined strategy from the first preview through P16. Prioritize the installable, fictional-data Android preview in P02. Keep it isolated from real enrollment, data and release builds. Make meaningful UI changes visible early. Keep a runnable development path as real features replace simulations.
- Build one small, complete behavior at a time. Define the expected result and failure cases, agree on shared fixtures and contracts, implement the affected Android and server logic, connect the UI, verify the result and review the diff. Keep security and shop isolation in every change. Avoid two assistants editing the same scope concurrently.
- Use Kotlin, Compose, Room and WorkManager with TypeScript, Fastify and PostgreSQL. Apply §5 money and quantity rules in both runtimes. Real business use requires authorized enrollment. Save confirmed local effects and their outbox group atomically. Use the same queued sync path online and offline, with stable IDs, safe retries and server authorization.
- Keep the budget at **$0**. Use local development and synthetic fixtures. No paid services or billable fallbacks. Keep secrets, real shop records, private research data and the sealed language evaluation set out of assistant context, tracked files, logs and screenshots. Respect D-L1–5 and D-M1–5.

## Verify and hand off

- Run focused automated checks for changed behavior. Run affected money, permissions, migrations, offline durability and retry checks promptly. Batch broad regression and owner walkthroughs as the roadmap specifies. Do not ask the owner to test each small edit. Preserve required evidence and actual device, research and release checks.
- Use commands verified from the repository. Distinguish passed, failed, blocked and unrun checks. Never treat a sample screen as a working feature or infer owner acceptance. Keep changes reviewable and leave unrelated files alone.
- After substantive work, before switching tools or ending a work session, update [docs/PROGRESS.md](docs/PROGRESS.md). Record task IDs, what changed, actual evidence, unfinished work and the next executable action. If a build exists, include how to run it and which flows are simulated. Keep the handoff short and point to detailed evidence. Do not depend on chat history.
