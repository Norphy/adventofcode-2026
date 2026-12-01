void main() throws IOException {
    List<String> input = Files.readAllLines(Path.of("inputs/day01-puzzle01-input.txt"));
    IO.println(solve(input));
}

static long solve(List<String> input) {
    return input.stream()
            .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
            .entrySet().stream()
            .sorted(Map.Entry.<String, Long>comparingByValue().reversed())
            .limit(3)
            .mapToLong(each -> Long.parseLong(each.getKey()))
            .reduce(1L, (a, b) -> a * b);
}
