# Volunteer usability study (D-L2)

**Protocol `usability-v1` · Draft for 01.04 · Not approved for use with participants**

This is an exploratory study of whether 5–10 volunteers can complete everyday shop tasks in HISAB, in Bangla and English, using one fictional shop. It follows §§16.6 and 17 of the [specification](../../HISAB_Complete_Project_Research.md) and decisions D-L2, D-L4 and D-L5. The final run is roadmap task 15.07. See the [evaluation plan](../Evaluation_Plan.md) for how it fits with RQ1–RQ5.

| File | Use |
|---|---|
| [Fixture.md](Fixture.md) | Starting state of the fictional shop and how the expected values were worked out |
| [Tasks.md](Tasks.md) | Fourteen task cards in Bangla and English with expected results |
| [Questionnaire.md](Questionnaire.md) | Four rating items and two open questions in both languages |
| [Observation_Sheet.csv](templates/Observation_Sheet.csv) | One row per participant and task |
| [Session_Sheet.csv](templates/Session_Sheet.csv) | One row per session |
| [Questionnaire_Responses.csv](templates/Questionnaire_Responses.csv) | One row per participant |

The [templates](templates/) directory holds blank CSV headers. Leave them blank. Keep all completed copies encrypted outside the repository (D-L5).

## Before the first session

- **Approvals.** Follow [01.05](../ethics/README.md). Obtain the university determination and any required approval before recruiting. Verify private storage and record each person's informed consent before participation.
- **Build.** Use a release-candidate build with the features from P05–P13, connected to an isolated test server with a fictional account (D-M3). Load fixture `usability-v1` and check the [starting state](Fixture.md#starting-state-the-facilitator-checks).
- **Wording review.** On 28 December 2026, the owner approved both languages for practice card P0, all 14 scored cards and the questionnaire. The review included revisions to the Bangla instructions in B1 and D3. Keep these cards away from prospective RQ3 writers to protect the independent Hisab AI benchmark.
- **Dry run.** Rehearse the whole session once with someone who is not a participant. Use the [§18.1 D-L2 check](../../HISAB_Complete_Project_Research.md#181-requirements-to-verification-summary) on dummy rows. For 3 unaided completions, 1 assisted, 1 incomplete and 1 skipped task, the report must show 3/5 unaided and 4/5 overall with one skip. A dry-run helper who sees Hisab AI becomes ineligible as an RQ3 writer.
- **Freeze.** Freeze the protocol, fixture, cards and questionnaire before the first session. Record any later change with its version and the sessions it affects.

## Who takes part

- Five to ten adult volunteers who give informed consent. Owning a shop is not required.
- Seek a range of Android experience and both language preferences.
- Taking part is voluntary. Declining or stopping has no effect on access to HISAB.
- Do not ask for real shop records, customer details or financial information.
- **Proposed.** Each participant uses their preferred interface language for the whole session. If fewer than 2 participants have used one language after 6 sessions, ask the remaining volunteers who are comfortable with both languages to use that one.
- Everyone who completes B3 or B4 has seen Hisab AI's answers. They are ineligible to write the sealed RQ3 questions under D-L3. The person handling consent tells the RQ3 custodian whose participation rules them out, without passing on any study data.

## Session plan

About 60 minutes. Use one facilitator and, if possible, a second person who observes and counts.

1. **Welcome and consent.** Confirm consent was recorded under 01.05. Explain that the app is being tested, not the participant, and that they can stop at any time.
2. **Profile.** Ask for the preferred language, Android experience band and whether they have worked in a shop. Every question can be skipped.
3. **Practice.** Run task P0. Explain thinking aloud. Help is allowed here and is not recorded.
4. **Tasks.** Run A1–D3 in order, one card at a time. The facilitator changes the connection before D1 and D3, outside the timing.
5. **End check.** After D3, compare the shop with the expected end state and note differences on the session sheet.
6. **Questionnaire and close.** Give the questionnaire in the participant's chosen language. Thank them, then reset the shop before the next session.

## How to observe a task

**Timing.** Start the clock when the participant has the card and says they are ready. Stop it when the correct result is on screen or the correct answer is spoken, or at the stopping point. Pause it only where a card says so. Record whole seconds.

**Stopping point.** Stop the task when any of these happen:

- The participant says they are finished.
- The participant gives up.
- Five minutes pass.
- Two hints have not helped.

Then mark the outcome and move on. Do not finish a task for the participant. The facilitator may restore that task's own records before the next task. The next task uses different records anyway.

**Taps.** Count each deliberate touch on the app screen, including taps on buttons, list items, tabs, fields and suggestions, and the Back gesture. Count a typed number or text field as one tap when the participant enters it, however many keys they press. Do not count the facilitator's actions. The proposed method uses a live tally with Android's "Show taps" turned on. The P1 consent draft excludes screen, audio and video recording.

**Outcome.** Score against the task's own **Complete when** rule.

| Code | Meaning |
|---|---|
| `U` | Completed without help |
| `A` | Completed with help, meaning at least one `H1`–`H3` code |
| `I` | Attempted but not completed |
| `S` | Skipped. The participant chose not to try, or the task could not run. |

**Help.** Rereading or reading the card aloud is code `R` and is not help.

| Code | Meaning |
|---|---|
| `R` | Card reread or read aloud on request |
| `H1` | General hint, such as "look at the bottom of the screen" |
| `H2` | Specific hint naming a screen or control |
| `H3` | Facilitator performed or demonstrated a step |

**Errors.** Count every occurrence, even if the participant fixes it. Record the codes separated by semicolons.

| Code | Meaning |
|---|---|
| `E1` | Wrong customer or product selected |
| `E2` | Wrong quantity or amount entered |
| `E3` | Wrong kind of action, such as a sale instead of baki |
| `E4` | Dead end. The participant opened a screen that does not lead to the goal and had to go back. |
| `E5` | Started saving and abandoned it, or left the task unsaved without noticing |
| `E6` | Created a duplicate record |
| `E7` | Changed a record the task did not involve |

**Route.**

| Value | Used for |
|---|---|
| `screens` | Regular screens |
| `ask` | Hisab AI |
| `suggestion` | Cart suggestion row |
| `manual` | Product added by hand |
| `correction` | Sale reversed or corrected |
| `return` | Customer return recorded |

Leave the route empty where it does not apply.

**Result check.** After the task, the facilitator compares the shop with the card's **Expected** section: `match`, `partial` or `mismatch`. A mismatch caused by a defect, rather than by the participant, gets obstacle code `X1`, with details in the private notes.

**Obstacles.**

| Code | Meaning |
|---|---|
| `O1` | Could not find the feature |
| `O2` | Did not understand a label or message |
| `O3` | Unsure whether something was saved or synced |
| `O4` | Text or controls hard to read or tap |
| `O5` | Language or script difficulty, including reading stored names in the other script |
| `X1` | App defect or unexpected app behavior |

### Hisab AI tasks

Participants type their own questions in B3 and B4. Their wording is a participant contribution. Do not copy it into the observation sheet, the development examples or any RQ3 dataset. If the typed wording explains a failure, describe the problem in general terms in the private notes, for example "the app did not find the name in Romanized spelling". Never use study wording to tune Hisab AI.

## Sheet columns

| Column | Values |
|---|---|
| `protocol_version`, `fixture_version` | `usability-v1` |
| `session_code`, `participant_code` | `S01`…, `P01`… Codes only. The code-to-person lookup stays with the consent records (D-L4). |
| `task_id`, `task_order` | `A1`…`D3` and the order in which the task ran |
| `interface_language` | `bn` or `en` for that task |
| `device_code`, `build_id` | Short device code from the device record, and the build hash |
| `start_state_ok` | `y` or `n` for that task's records |
| `attempted` | `y` or `n` |
| `outcome` | `U`, `A`, `I` or `S` |
| `time_s`, `taps`, `error_count` | Whole numbers. Leave them empty for `S`. |
| `error_codes`, `assistance_codes`, `obstacle_codes` | Codes separated by semicolons |
| `route` | As above |
| `result_check` | `match`, `partial` or `mismatch` |
| `notes_private` | Short notes with no names, numbers or places |
| Session `android_experience` | `<1y`, `1-3y`, `>3y` or `skip` |
| Session `shop_experience` | `yes`, `no` or `skip` |
| Session `consent_recorded` | `y` or `n`, with no consent content. The task cannot run without `y`. |

## How results will be reported

Report results for the group only. **Proposed** aggregation, to be built as a script before 15.07:

- **Participation.** The number of participants and sessions, the sessions in each interface language, skipped tasks and missing observations.
- **Completion.** For each task, attempts are all tasks except skipped ones. Report unaided completion as `U`/attempts and overall completion as (`U` + `A`)/attempts, with the counts.
- **Time and taps.** Report the median and range for completed attempts. Report incomplete attempts separately, never mixed with completion times.
- **Errors and help.** Report the total by code and the errors per attempt.
- **Routes.** Report screens and Hisab AI separately for B5, suggestion and manual for C1, and correction and return for D2.
- **Questionnaire.** Report the count of each value, skips and blanks per item.
- **Feedback.** Report open answers and notes as non-identifying themes.

**Proposed small-group rule.** Break results down by interface language only if each language has at least 3 participants. Otherwise report the combined results and the number of task attempts in each language. Never report a detail that could identify a person, such as a single participant's time.

Describe the findings as exploratory and limited to these tasks and volunteers. Keep them separate from the RQ3 language results and from cart-suggestion acceptance (D-L1). Taps on a suggestion in C1 are not live acceptance data.
