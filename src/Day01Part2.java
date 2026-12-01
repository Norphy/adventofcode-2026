import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

void main() throws IOException {
    List<String> input = Files.readAllLines(Path.of("inputs/day01-puzzle01-input.txt"));
    IO.println(solve(input));
}

static long solve(List<String> input) {
    return input.stream()
            .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
            .entrySet().stream()
            .sorted(Map.Entry.comparingByValue())
            .limit(3)
            .mapToLong(each -> Long.parseLong(each.getKey()))
            .reduce(1L, (a, b) -> a * b);
}
