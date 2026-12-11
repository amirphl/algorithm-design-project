# Contributing

1. Fork the repository and create a branch from `master`.
2. Install JDK 17 and Maven 3.9 or newer.
3. Run `mvn clean verify` before submitting a change.
4. If you change the visualizations, create a virtual environment, install `simulation/requirements.txt`, and run `python3 -m unittest discover -s simulation/graph_coloring -p 'test_*.py'`.
5. Add regression tests for bug fixes and keep changes focused.
6. Open a pull request describing the change, its behavior impact, and the verification you ran.

Do not commit `target/`, IDE settings, Python bytecode, virtual environments, or generated result files unless they are intentional test fixtures.
