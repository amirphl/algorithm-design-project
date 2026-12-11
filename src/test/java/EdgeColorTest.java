import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class EdgeColorTest {

    @ParameterizedTest
    @ValueSource(ints = {2, 3, 4, 5, 8, 11})
    void colorsEveryEdgeWithoutConflicts(int vertices) {
        int outputVertices = vertices + vertices % 2;
        int[] colors = new EdgeColor(vertices).getMinColoring();

        assertEquals(outputVertices * outputVertices, colors.length);
        for (int vertex = 0; vertex < outputVertices; vertex++) {
            Set<Integer> incidentColors = new HashSet<Integer>();
            for (int other = 0; other < outputVertices; other++) {
                if (vertex == other) {
                    continue;
                }
                int color = colors[vertex * outputVertices + other];
                assertTrue(color > 0);
                assertEquals(color, colors[other * outputVertices + vertex]);
                assertTrue(incidentColors.add(color));
            }
            assertEquals(outputVertices - 1, incidentColors.size());
        }
    }
}
