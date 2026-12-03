# Assignment 3 — Git Fundamentals and Collaboration

This folder contains the **Student Record Application** and workflow documentation demonstrating Git fundamentals in the `HCL-ASSIGNMENTS` repository (`https://github.com/manmathan6305/HCL-ASSIGNMENTS.git`).

## Objectives Covered
1. **Git Repository & README** — Initialized Git repository connected to GitHub with root `README.md` and this module `README.md`.
2. **Feature Branch & Merge** — Created `feature/honors-filter` to add honors-roll filtering (`marks >= 85`) and average mark calculation, committed it, and merged into `main` with `--no-ff`.
3. **Deliberate Merge Conflict & Resolution** — Created two divergent branches (`feature/grading-policy-a` and `feature/grading-policy-b`) updating the same lines in `StudentRecordApp.java`, merged both into `main` to trigger a conflict, resolved the conflict manually, and committed the resolution (documented in [CONFLICT_RESOLUTION.md](CONFLICT_RESOLUTION.md)).
4. **Java/Maven `.gitignore`** — Configured `.gitignore` ignoring `target/`, `out/`, `*.class`, `*.jar`, IDE files, and OS metadata.
5. **Remote Push & Pull** — Connected to `origin` (`https://github.com/manmathan6305/HCL-ASSIGNMENTS.git`) with push and pull workflow verified and logged in [WORKFLOW_OUTPUT.txt](WORKFLOW_OUTPUT.txt).

## Compile & Run (from repository root)
```powershell
javac -d out assignments/assignment1/*.java assignments/assignment2/*.java assignments/assignment3/*.java
java -cp out assignment3.StudentRecordApp
```

## Sample Output
![Assignment 3 Output](Sample_Output.png)

## Remote Push & Pull Demonstration Commands
```powershell
# Push main and feature branches to GitHub
git push -u origin main
git push origin feature/honors-filter feature/grading-policy-a feature/grading-policy-b

# Pull latest changes from remote main
git pull origin main
```
