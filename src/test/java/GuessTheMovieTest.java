import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class GuessTheMovieTest {

    @Test
    void correctLettersRevealTheTitleAndWin() throws Exception {
        String output = play("star wars", "s", "t", "a", "r", "w");

        assertTrue(output.contains("---- ----"));
        assertTrue(output.contains("You are to guess a movie title that has been randomly picked"));
        assertTrue(output.contains("star wars"));
        assertTrue(output.contains("You have guessed (0)wrong letter(s)"));
        assertTrue(output.contains("YOU WIN"));
        assertFalse(output.contains("YOU LOOSE"));
    }

    @Test
    void tenWrongGuessesLoseAndRevealTheTitle() throws Exception {
        String output = play("room", "q", "x", "z", "j", "k", "v", "b", "p", "y", "w");

        assertTrue(output.contains("----"));
        assertTrue(output.contains("You have guessed (10)wrong letter(s)"));
        assertTrue(output.contains("YOU LOOSE"));
        assertTrue(output.contains("Movie To Be Guessed Was room"));
        assertFalse(output.contains("YOU WIN"));
    }

    @Test
    void repeatedLetterDoesNotCostAGuess() throws Exception {
        String output = play("hi", "h", "h", "i");

        assertTrue(output.contains("That character has already been entered"));
        assertTrue(output.contains("You have guessed (0)wrong letter(s)"));
        assertTrue(output.contains("YOU WIN"));
        assertFalse(output.contains("YOU LOOSE"));
    }

    private static String play(String title, String... guesses) throws Exception {
        String input = String.join("\n", guesses) + "\n";
        InputStream originalIn = System.in;
        PrintStream originalOut = System.out;
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        System.setIn(new ByteArrayInputStream(input.getBytes(StandardCharsets.UTF_8)));
        System.setOut(new PrintStream(buffer, true, StandardCharsets.UTF_8));
        try {
            GuessTheMovie.opposite(title);
        } finally {
            System.setIn(originalIn);
            System.setOut(originalOut);
        }
        return buffer.toString(StandardCharsets.UTF_8);
    }
}
