# Java Login Analyzer

Reads a login log, counts failed attempts for each username, and prints one warning for each user with three or more failures.
Every push runs automated Java tests that check the warning rule at 2, 3, and 4 failed login attempts.

## Example

Given this `logins.txt`:

```text
prat FAILED
alex FAILED
prat FAILED
alex SUCCESS
prat FAILED
```

The analyzer counts 3 failures for `prat` and 1 for `alex`. Only `prat` reaches the warning threshold:

```text
Warning: prat had 3 failed login attempts.
```