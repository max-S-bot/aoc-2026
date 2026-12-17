import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

class Day1_1 {
    static void main() throws IOException {
        var ids = Files.lines(Path.of("..data/day1.txt")).toList();
        var map = new HashMap<String, Integer>();
        for (var id : ids)
            map.put(id, 1 + map.getOrDefault(id, 0));
        var list = new ArrayList<>(map.entrySet().stream().toList());
        list.sort((x, y) -> y.getValue() - x.getValue());
        IO.println(list.subList(0, 3).stream().mapToInt(id -> Integer.parseInt(id.getKey())).reduce(1, (a, c) -> a*c));
        IO.println(list.subList(list.size() - 3, list.size()).stream().mapToInt(id -> Integer.parseInt(id.getKey())).reduce(1, (a, c) -> a*c));
    }
}
