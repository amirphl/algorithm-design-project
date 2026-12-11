import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class GraphReaderTest {

    @TempDir
    Path tempDir;

    @Test
    void readsSparseLabelsAndPreservesOriginalLabels() throws IOException {
        Path input = tempDir.resolve("graph.csv");
        Files.write(input, "10,20\n20,30\n".getBytes("UTF-8"));

        GraphReader reader = new GraphReader(input.toFile());
        MyList[] graph = reader.getGraph();

        assertEquals(3, graph.length);
        assertTrue(graph[0].contains(1));
        assertTrue(graph[1].contains(0));
        assertTrue(graph[1].contains(2));
        assertArrayEquals(new int[]{30, 20, 10}, originalLabels(reader, graph.length));
    }

    private int[] originalLabels(GraphReader reader, int size) {
        int[] labels = new int[size];
        for (int i = 0; i < size; i++) {
            labels[i] = reader.get_real_label_of_vertex(i);
        }
        return labels;
    }
}
