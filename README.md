# Advent of Code 2026 — Java

One standalone Java class per puzzle part, using only the Java standard library.
A JDK (Java 17 or newer) is all you need; Maven, Gradle, and frameworks are unnecessary
for this setup.

## Structure

```text
src/
  Day01Part1.java
  Day01Part2.java
inputs/
  day01.txt        # Your personal input; ignored by Git
```

The Day 1 classes are starters: input loading is ready, and each `solve` method
throws an explicit "not implemented" exception until you add the puzzle logic.

## Run a puzzle

From the repository root, save your input as `inputs/day01.txt`, implement
`solve`, and run:

```sh
java src/Day01Part1.java inputs/day01.txt
java src/Day01Part2.java inputs/day01.txt
```

Java compiles and runs the selected source file directly. Each class reads the
input as lines and prints the answer returned by `solve`. Pass a different path
to try an example input.

To compile all classes explicitly instead:

```sh
javac -d out src/*.java
java -cp out Day01Part1 inputs/day01.txt
```

## Add another day

Copy the two starter classes to `Day02Part1.java` and `Day02Part2.java`, update
their class names, usage messages, and `solve` methods, then add `inputs/day02.txt`.
Create subsequent days as you work through them.

In IntelliJ IDEA, select an installed JDK under **Project Structure → Project**,
mark `src` as **Sources Root**, and run a class's `main` method. Set the working
directory to the repository root and the program arguments to `inputs/day01.txt`.

Maven becomes useful if you later want external libraries or a standard automated
test workflow. You can add it then without changing the standalone class approach.
