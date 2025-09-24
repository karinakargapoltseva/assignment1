# Assignment 1 – Divide and Conquer Algorithms

## Implemented algorithms
- MergeSort (O(n log n), with buffer reuse and cutoff to InsertionSort)
- QuickSort (random pivot, recursion on smaller part)
- Deterministic Select (Median of Medians, O(n))
- Closest Pair of Points (O(n log n))

## Metrics
- Execution time (ns)
- Number of comparisons
- Number of swaps
- Maximum recursion depth

## Project structure
- `src/main/java` – implementations
- `src/test/java` – JUnit tests
- `results.csv` – collected metrics
- `report.pdf` – final report

## How to run
```bash
mvn test        # run all tests
mvn compile     # compile project
