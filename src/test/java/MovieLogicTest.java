import org.junit.jupiter.api.Test;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class MovieLogicTest {

    @Test
    void gameStartReturnsATitleFromTheList() throws Exception {
        List<String> titles = Files.readAllLines(Path.of("movies.txt"));
        assertFalse(titles.isEmpty());

        for (int i = 0; i < 20; i++) {
            String picked = new MovieLogic().gameStart();
            assertTrue(titles.contains(picked), "picked title was not in movies.txt: " + picked);
        }
    }
}
