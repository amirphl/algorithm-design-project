import csv
import tempfile
import unittest
from pathlib import Path
from unittest.mock import patch

from vertex_coloring import do_vertex_coloring


class VertexColoringTest(unittest.TestCase):

    @patch('vertex_coloring.pyplot.show')
    @patch('vertex_coloring.pyplot.annotate')
    @patch('vertex_coloring.pyplot.scatter')
    @patch('vertex_coloring.pyplot.plot')
    def test_sparse_labels_use_original_color_keys(self, plot, scatter, annotate, show):
        with tempfile.TemporaryDirectory() as directory:
            graph_path = Path(directory, 'graph.csv')
            colors_path = Path(directory, 'colors.csv')
            with graph_path.open('w', newline='') as graph_file:
                csv.writer(graph_file).writerows([(10, 20), (20, 30)])
            with colors_path.open('w', newline='') as colors_file:
                csv.writer(colors_file).writerows([(10, 1), (20, 2), (30, 1)])

            do_vertex_coloring(str(graph_path), str(colors_path))

        self.assertTrue(plot.called)
        self.assertTrue(scatter.called)
        show.assert_called_once_with()


if __name__ == '__main__':
    unittest.main()
