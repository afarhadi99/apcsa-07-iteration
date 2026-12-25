# AP CSA — Assignment 07: Iteration
**while loops, for loops, accumulators, String traversal, nested loops and run time. Sessions 29-37.**

Yeshivah of Flatbush · AP Computer Science A · 2026-27

---

## How to work

1. **Fork** this repo to your own account (Fork button, top right).
2. Open your fork in a **Codespace** (green Code button > Codespaces tab > Create codespace on main).
3. Do the exercise in class, then the homework. **Commit with a real message** and push.
4. Submit the URL of **your fork** (it must have your username in it) in Google Classroom.
5. Stop your Codespace when you are done.

**Forked this repo before the S33 files were added?** On your fork, click **Sync fork > Update branch**. In a codespace that was already open, run `git pull` in the terminal.

## Exercises

| Session | File | Type | Name |
|---|---|---|---|
| S29 | `src/Countdown.java` | Classwork | Countdown |
| S29 | `src/LoopClinic.java` | Homework | LoopClinic |
| S30 | `src/TimesTable.java` | Classwork | Times Table |
| S30 | `src/LoopWorkout.java` | Homework | LoopWorkout |
| S31 | `src/StatsCollector.java` | Classwork | Stats Collector |
| S31 | `src/AccumulatorLab.java` | Homework | AccumulatorLab |
| S32 | `src/Palindrome.java` | Classwork | Palindrome + Vowel Count |
| S32 | `src/TextTools.java` | Homework | TextTools |
| S33 | `src/PatternPrinter.java` | Classwork | Pattern Printer |
| S33 | `src/GridGallery.java` | Homework | GridGallery |
| S34 | `src/TraceLab.java` | Classwork | Trace Lab |
| S34 | `exercises/TraceTables.md` | Homework | TraceTables |
| S35 | `src/RunTimeLab.java` | Classwork | Run-Time Lab |
| S35 | `src/CompareWays.java` | Homework | CompareWays |
| S36 | `src/PrimeFinder.java` | Classwork | Prime Finder |
| S36 | `src/NumberDetectives.java` | Homework | NumberDetectives |
| S37 | `exercises/TraceMarathon.md` | Classwork | Hand-Tracing Marathon |
| S37 | `exercises/MarathonCorrections.md` | Homework | MarathonCorrections |

## Traps to watch for

- **Every loop needs initialize, test and update.** Miss one and it breaks in a predictable way.
- **< versus <=** changes how many times the body runs.
- **Accumulators:** declare BEFORE the loop, update INSIDE, use AFTER. Sums start at 0; products start at 1.
- **Last valid index of a String is length() - 1.**
- **Nested loops:** the inner loop starts over on every pass of the outer loop.

Slides for every session are in the [apcsa-slides](https://github.com/afarhadi99/apcsa-slides) repo.
