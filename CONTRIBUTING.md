# Contributing

Thanks for wanting to improve Guess the Movie. The game is small on purpose, and the playable rules should stay the same unless a change is specifically about those rules.

## What you need

- JDK 17 or newer (the project is verified on JDK 21)
- Git

Gradle is optional. `./gradlew` downloads it.

## Build and test

Play a round:

```bash
./run.sh
```

Run the tests:

```bash
./gradlew test
```

`movies.txt` is read from the current directory. Start the game from the repository root.

## Changing the game

`GuessTheMovie.opposite` is the round: the mask, the ten wrong guesses, the repeat check, and the win and lose messages. `MovieLogic.gameStart` reads `movies.txt` and picks a title.

A few things are easy to "fix" and also easy to change by accident:

- The lose message is `YOU LOOSE`.
- The score line has no space in `(1)wrong`.
- Guesses are case-sensitive, and the titles are lowercase.
- Spaces are shown, and every other character, including `'`, is hidden.
- The picker uses `random.nextInt(24)` rather than the length of the list.

If you change any of that, say so in the pull request and update the tests. Otherwise, keep the output the same.

The classes live in the default package so the game still starts with `java GuessTheMovie`.

## Pull requests

1. Open an issue for anything that changes the rules, or pick one of the good first issues in the README.
2. Branch from `master`.
3. Keep the diff focused. Do not reformat code you are not changing.
4. Run `./gradlew test` and play a round with `./run.sh`.
5. Describe what changed and how you checked it.

## Reporting a bug

Include the JDK version (`java -version`), the title you were guessing if you know it, and the letters you typed.
