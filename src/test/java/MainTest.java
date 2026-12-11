import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

class MainTest {

    @TempDir
    Path tempDir;

    @Test
    void vertexColoringCommandWritesValidColors() throws IOException {
        Path input = tempDir.resolve("graph.csv");
        Path output = tempDir.resolve("colors.csv");
        Files.write(input, "10,20\n20,30\n".getBytes("UTF-8"));

        Main.main(new String[]{input.toString(), "3", output.toString()});

        List<String> rows = Files.readAllLines(output);
        assertEquals(3, rows.size());
        Map<Integer, Integer> colors = new HashMap<Integer, Integer>();
        for (String row : rows) {
            String[] fields = row.split(",");
            colors.put(Integer.valueOf(fields[0]), Integer.valueOf(fields[1]));
        }
        assertNotEquals(colors.get(10), colors.get(20));
        assertNotEquals(colors.get(20), colors.get(30));
    }

    @Test
    void edgeColoringCommandWritesCompleteGraph() throws IOException {
        Path output = tempDir.resolve("edges.csv");

        Main.main(new String[]{"4", output.toString()});

        assertEquals(16, Files.readAllLines(output).size());
    }
}
