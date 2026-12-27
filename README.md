# Sorting Algorithms

A small Java project for implementing and comparing classic sorting algorithms. The current implementations sort integer arrays in ascending order.

## Implemented algorithms

| Algorithm | Average time | Worst time | Extra space | Notes |
| --- | ---: | ---: | ---: | --- |
| Bubble sort | O(n²) | O(n²) | O(1) | Stops early when a pass makes no swaps. |
| Insertion sort | O(n²) | O(n²) | O(1) | Efficient for small or nearly sorted arrays. |
| Selection sort | O(n²) | O(n²) | O(1) | Selects the smallest remaining value on each pass. |

Quicksort and Merge Sort are planned additions.

## Project layout

```text
src/    Java source files
bin/    Compiled class files
makefile
```

## Build and run

With Java and `make` installed, run:

```sh
make
```

The make target compiles the Java files in `src/` into `bin/` and runs `sortingAlgorithmTester`. The tester generates 100 random integers, prints the values before and after sorting, and checks that the result is in ascending order. It currently runs `SelectionSort`.

To run a sort from your own Java code, call its static `sort` method with an integer array, for example:

```java
int[] values = { 5, 2, 8, 1 };
BubbleSort.sort(values);
```

The array is sorted in place.
