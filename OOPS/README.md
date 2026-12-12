# Student Report Card (Encapsulation)

A `StudentReportCard` class that keeps a student's name, roll number and three subject scores in private fields. Other code can only change a score through a setter, and the setter refuses any score outside 0 to 100. The class also works out the percentage and grade and prints the report card.

## Files

| File | What it is |
|---|---|
| `StudentReportCard.java` | The class: five private fields, a constructor taking name and roll number, getters for every field, validated setters for the three scores, `getPercentage()`, `getGrade()` and `printReportCard()` |
| `Main.java` | A demo: the Rahul++ example from the brief, invalid scores being rejected, the 0 and 100 edges, and one student for each grade A, B, C and F |
| `output.txt` | What `java Main` prints |

## How to run

```
javac *.java
java Main
```

It needs only a standard JDK.

## How it works

- **Private fields.** `name`, `rollNumber`, `mathScore`, `scienceScore` and `englishScore` are all `private`, so `rahul.mathScore = 500;` does not compile. Other code must go through the public methods.
- **Constructor.** `new StudentReportCard("Rahul++", 101)` sets the name and roll number. The scores start at `0.0`, the default for a `double`, until they are set.
- **Validated setters.** `setMathScore`, `setScienceScore` and `setEnglishScore` share one private helper, `isValidScore`. If a score is outside 0 to 100, it prints an error naming the subject and the value, and the old score is kept. 0 and 100 themselves are allowed.
- **`getPercentage()`** returns `(math + science + english) / 3`.
- **`getGrade()`** checks the percentage from the top down: A for 80 and above, B for 60 and above, C for 40 and above, otherwise F.
- **`printReportCard()`** prints the details in the format from the brief, with the percentage rounded to two decimal places (`82.33%`).

## One check beyond the brief

The setter checks that the score is *inside* the range (`score >= 0 && score <= 100`) instead of checking that it is *outside* (`score < 0 || score > 100`). The two look the same, but they treat `Double.NaN` (not a number) differently. Every comparison with `NaN` is false, so the "outside" version would let `NaN` through and every percentage after that would be `NaN`. The "inside" version rejects it like any other invalid score, and `Main` shows this.
