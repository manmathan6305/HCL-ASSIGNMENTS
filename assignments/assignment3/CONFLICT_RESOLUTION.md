# Assignment 3 — Deliberate Merge Conflict & Resolution

## 1. How the Merge Conflict Was Created

Both `feature/grading-policy-a` and `feature/grading-policy-b` were branched from the same commit (`b22379c`) on `main`, and each modified the exact same constants (`PASS_MARK` and `POLICY_NOTE`) in `assignments/assignment3/StudentRecordApp.java`:

- **`feature/grading-policy-a` (`73716d7`):** set `PASS_MARK = 55` and `"Policy A: Minimum passing score raised to 55"`.
- **`feature/grading-policy-b` (`0b361a0`):** set `PASS_MARK = 60` and `"Policy B: Minimum passing score raised to 60"`.

Merging `feature/grading-policy-a` into `main` succeeded (`f8f4d90`). Merging `feature/grading-policy-b` next produced a content conflict:

```text
Auto-merging assignments/assignment3/StudentRecordApp.java
CONFLICT (content): Merge conflict in assignments/assignment3/StudentRecordApp.java
Automatic merge failed; fix conflicts and then commit the result.
```

## 2. Conflict Markers Observed in `StudentRecordApp.java`

```java
<<<<<<< HEAD
    private static final int PASS_MARK = 55;
    private static final int HONORS_MARK = 85;
    private static final String POLICY_NOTE = "Policy A: Minimum passing score raised to 55";
=======
    private static final int PASS_MARK = 60;
    private static final int HONORS_MARK = 85;
    private static final String POLICY_NOTE = "Policy B: Minimum passing score raised to 60";
>>>>>>> feature/grading-policy-b
```

## 3. Resolution Steps

1. Inspected both sides of the conflict (`HEAD` from Policy A vs `feature/grading-policy-b` from Policy B).
2. Selected `PASS_MARK = 55` while preserving `HONORS_MARK = 85` and updating `POLICY_NOTE` to `"Resolved Policy: Minimum passing score set to 55"`.
3. Removed all conflict markers (`<<<<<<<`, `=======`, `>>>>>>>`).
4. Staged the resolved file and completed the merge commit:
   ```powershell
   git add assignments/assignment3/StudentRecordApp.java
   git commit -m "Merge feature/grading-policy-b into main (resolved conflict)"
   ```
   Merge commit created: `4c0a0fd`.
