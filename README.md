# Algorithm Design Project

Java implementations of greedy vertex coloring for graphs and minimum edge coloring for complete graphs, with optional Matplotlib visualizations.

## Prerequisites

- JDK 17 (the application is compiled for Java 8 compatibility)
- Maven 3.9 or newer
- Optional, for visualizations: Python 3.9 or newer

The commands below were tested with Temurin JDK 17, Maven 3.9.9, and Python 3.12.

## Clone and build

```sh
git clone https://github.com/amirphl/algorithm-design-project.git
cd algorithm-design-project
mvn clean verify
```

This runs lint checks and tests and creates `target/mincolorcoloring.jar`.

## Usage

### Vertex coloring

Provide a CSV file with one edge per line: `source,destination`. Vertex labels must be non-negative integers. Edges are treated as undirected by the coloring algorithm.

```sh
java -jar target/mincolorcoloring.jar INPUT.csv VERTEX_COUNT OUTPUT.csv
java -jar target/mincolorcoloring.jar inputs+outputs/vertex-coloring-inputs/in1.csv 11 /tmp/vertex-colors.csv
```

The output contains `vertex,color` rows. `VERTEX_COUNT` is retained for command-line compatibility; the implementation infers the vertices present in the input file. The greedy algorithm produces a valid coloring, but the minimum number of colors is not guaranteed for every graph.

### Edge coloring

```sh
java -jar target/mincolorcoloring.jar VERTEX_COUNT OUTPUT.csv
java -jar target/mincolorcoloring.jar 4 /tmp/edge-colors.csv
```

This colors the complete graph with the given number of vertices. The output contains `source,destination,color` rows, including a row for every ordered vertex pair. For an odd vertex count, the algorithm adds a synthetic vertex numbered `VERTEX_COUNT`; rows containing that vertex can be ignored.

### Visualize results

```sh
python3 -m venv .venv
source .venv/bin/activate
python3 -m pip install -r simulation/requirements.txt
cd simulation/graph_coloring
python3 runapp.py
```

Vertex visualization requires both the input graph and its vertex-color CSV. To visualize the included vertex sample, enter these responses:

```text
Enter 0 for vertex coloring and 1 for edge coloring: 0
Enter path of input-graph: test_cases/vertex-coloring-inputs/in1.csv
Enter output path of vertex coloring of graph entered in previous request: test_cases/vertex-coloring-outputs/out1.csv
```

To visualize the included edge sample instead, run `python3 runapp.py` again and enter:

```text
Enter 0 for vertex coloring and 1 for edge coloring: 1
Enter output path of edge coloring: test_cases/edge/k3.csv
```

To visualize output generated using the commands above, replace these sample paths with `/tmp/vertex-colors.csv` or `/tmp/edge-colors.csv`. On Windows, activate the virtual environment with `.venv\Scripts\activate`.

## Tests and lint

```sh
mvn test
mvn checkstyle:check
mvn clean verify
python3 -m unittest discover -s simulation/graph_coloring -p 'test_*.py'
```

The Python tests require the packages from `simulation/requirements.txt`. `mvn clean verify` runs both Java tests and Checkstyle.

## Contributing

See [CONTRIBUTING.md](CONTRIBUTING.md). Bug reports and pull requests are welcome through the GitHub templates.

## Examples

![Edge coloring example](edge-coloring-result-example.PNG)
![Vertex coloring example](vertex-coloring-result-example.PNG)
