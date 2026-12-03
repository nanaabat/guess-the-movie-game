# Guess the Movie

A hangman-style command-line game. The computer picks a film title, hides the letters, and gives you ten wrong guesses to figure it out.

Spaces stay visible, so you can see the shape of the title before you know a single character. A correct letter fills in everywhere it appears. Guess `t` and every `t` in the title shows up at once.

## Demo

This is a real round from `./run.sh` on JDK 21. The letters were sent to the game, and the boards are what it printed.

```text
$ ./run.sh
--- --------- ----------
You are to guess a movie title that has been randomly picked
You first have to guess a letter and that will give you a clue as to what the title will be
Guess a letter
a
--- --a---a-- ----------
You have guessed (0)wrong letter(s)
Guess a letter
d
--- --a---a-- --d-------
You have guessed (0)wrong letter(s)
Guess a letter
e
--e --a---a-- -ede------
You have guessed (0)wrong letter(s)
Guess a letter
h
-he -ha--ha-- -ede------
You have guessed (0)wrong letter(s)
Guess a letter
i
-he -ha--ha-- -ede---i--
You have guessed (0)wrong letter(s)
Guess a letter
k
-he -ha--ha-k -ede---i--
You have guessed (0)wrong letter(s)
Guess a letter
m
-he -ha--ha-k -edem--i--
You have guessed (0)wrong letter(s)
Guess a letter
n
-he -ha--hank -edem--i-n
You have guessed (0)wrong letter(s)
Guess a letter
o
-he -ha--hank -edem--ion
You have guessed (0)wrong letter(s)
Guess a letter
p
-he -ha--hank -edemp-ion
You have guessed (0)wrong letter(s)
Guess a letter
r
-he -ha--hank redemp-ion
You have guessed (0)wrong letter(s)
Guess a letter
s
-he sha-shank redemp-ion
You have guessed (0)wrong letter(s)
Guess a letter
t
the sha-shank redemption
You have guessed (0)wrong letter(s)
Guess a letter
w
the shawshank redemption
You have guessed (0)wrong letter(s)
the shawshank redemption
YOU WIN
```

## How to play

1. Start the game from the repository root with `./run.sh` or `./gradlew run`.
2. Read the masked title. `-` is a hidden character. A space is a real space.
3. Type one character and press Enter.
4. If that character is in the title, it is filled in everywhere it occurs. That guess does not count against you.
5. If it is not, you use up one of ten wrong guesses. The line `You have guessed (3)wrong letter(s)` is the running total. There is no space before `wrong`.
6. Fill in the whole title, including punctuation, and the game prints the title and `YOU WIN`.
7. Use up all ten wrong guesses and the game prints `YOU LOOSE`, then `Movie To Be Guessed Was` and the title.

A character you already tried gets the reply `That character has already been entered`. That does not spend a guess, and the board stays as it is.

Titles in the list are lowercase. The check is exact, so `T` does not match `t`.

`schindler's list` hides the apostrophe the same way it hides a letter. You have to guess `'` to win that title.

## Movie list

Titles live in `movies.txt`, one per line. The game reads that file from the directory you start it in. Both commands above start from the repository root, which is where the file is. Add a line to add a title.

The picker asks for a random index below 24, and the file has 25 lines. The last title, `no country for old men`, is never drawn. A title appended to the end of the file will not come up until that bound uses the real list length. `the lord of the rings` is listed three times and `star wars` twice, so those titles come up more often than the others.

## Build and run

You need JDK 17 or newer. This repository was compiled, tested, and played on JDK 21. Gradle does not have to be installed.

Play, using only the JDK:

```bash
./run.sh
```

That compiles `src/main/java` into `build/classes` and starts the game.

Build, test, and play with the Gradle wrapper:

```bash
./gradlew test
./gradlew run
```

On Windows, use `gradlew.bat test` and `gradlew.bat run`.

Run `java` yourself from the repository root if you want to skip both scripts:

```bash
javac --release 17 -encoding UTF-8 -d build/classes src/main/java/*.java
java -cp build/classes GuessTheMovie
```

Or build a jar and run that, still from the repository root:

```bash
./gradlew jar
java -jar build/libs/guess-the-movie-game-1.0.0.jar
```

If the game throws `FileNotFoundException` for `movies.txt`, the current directory is not the repository root.

## Tests

```bash
./gradlew test
```

Four tests check the behavior the game has today:

- `MovieLogic.gameStart` returns a title that is actually in `movies.txt`.
- Guessing the letters of `star wars` reveals the space and prints `YOU WIN`.
- Ten wrong guesses print `YOU LOOSE` and the title.
- Repeating a letter does not spend a guess.

## Project layout

```text
src/main/java/GuessTheMovie.java   prompts, guesses, win and lose
src/main/java/MovieLogic.java      reads movies.txt and picks a title
src/test/java/                     JUnit 5 tests
movies.txt                         one title per line
run.sh                             compile and play with javac
build.gradle                       Gradle build and test
```

The classes are in the default package, so the program starts with `java GuessTheMovie`.

## Contributing

Issues and pull requests are welcome. See [CONTRIBUTING.md](CONTRIBUTING.md) for how to build, what to leave alone, and what a pull request should include.

### Good first issues

These match the code as it runs today. Each one is a small change with a test to update.

1. **Pick from the whole list.** In `MovieLogic.gameStart`, `random.nextInt(24)` ignores the last line of `movies.txt` (`no country for old men`) and will skip or crash if the file grows or shrinks. Use `movieList.size()`.
2. **Accept uppercase guesses.** `GuessTheMovie.opposite` compares the typed character exactly, and every title is lowercase, so `A` misses where `a` hits.
3. **Show punctuation up front.** Spaces are copied into the mask, but the apostrophe in `schindler's list` is hidden. Reveal characters that are not letters the same way spaces are revealed.
4. **Fix the result text.** A loss prints `YOU LOOSE`. The score line is `You have guessed (1)wrong letter(s)`, with no space before `wrong`. Update the strings and the tests together.
5. **Close the file scanner.** `MovieLogic` opens `movies.txt` and never closes the `Scanner`. A try-with-resources block can do that without changing which title is picked.
6. **Give every title one chance.** `the lord of the rings` appears three times and `star wars` twice, so the random draw is weighted. Deduplicate the list, or document the weighting next to the file.
7. **End cleanly at EOF.** If input runs out, `Scanner.next` throws `NoSuchElementException`. Catch the end of input and leave the round instead.

## License

Released under the [MIT License](LICENSE).

## Connect

- [LinkedIn](https://www.linkedin.com/in/nana-aba-turkson/)
- [Instagram](https://www.instagram.com/aba.codes/?igshid=q8b8bkl9upwg)
