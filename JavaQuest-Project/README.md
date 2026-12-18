# JavaQuest
Run from this folder:

    javac -d out src/*.java
    java -cp out App

| Member | Class(es) | Interface | Role |
|---|---|---|---|
| 1 | LearningPanel | Navigable | 10 lessons and navigation |
| 2 | QuizPanel, Question types | Scorable | quiz, timer, marking |
| 3 | ScoreManager | Rewardable | stars, badges, score file |
| All | App, ScreenPanel | - | window and shared screen parent |

How they connect: App switches screens. All screens extend ScreenPanel. QuizPanel uses Question objects and passes results to ScoreManager, which the leaderboard reads.

OOP: abstraction (ScreenPanel, Question); inheritance (TrueFalseQuestion > ChoiceQuestion > Question); overriding (check, text, options, title); overloading (button, goTo, getBadge).

## Testing (fill in after you run each one)
| Test | Expected | Actual | Tester |
|---|---|---|---|
| Next on lesson 10 | stays on 10 | | |
| Type "Final;" for the constant question | marked correct | | |
| Let the timer reach 0 | marked wrong, moves on | | |
| Leave name blank | saved as Player | | |
| Close and reopen app | scores still listed | | |
