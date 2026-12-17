import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

class Day6 {
    static void main() throws IOException {
        var foo = Files.readAllLines(Path.of("../data/day6.txt"));
        var map = new HashMap<Integer, Set<Integer>>();
        for (var l : foo) {
            var splat = l.split("-");
            var id = Integer.parseInt(splat[0]);
            var set = new HashSet<>(Arrays.stream(splat[1].split(",")).map(Integer::parseInt).toList());
            map.putIfAbsent(id, new HashSet<>());
            map.get(id).addAll(set);
            for (var iD : set) {
                map.putIfAbsent(iD, new HashSet<>());
                map.get(iD).add(id);
            }
        }
        var n = (int) Math.sqrt(map.size()); 
        var ids = map.keySet();
        var per = new HashSet<Integer>();
        var buf = new HashSet<Integer>();
        for (var k : ids)
            if (map.get(k).size() < 4)
                per.add(k);
        var grid = new int[n][n];
        grid[46][29] = 1;
        grid[28][58] = 2;
        grid[55][34] = 3;
        for (int i = 0; i < n / 2; i++) {
            if (per.contains(2026))
                IO.println(i);
            ids.removeAll(per);
            for (var id : ids)
                for (var e : map.get(id))
                    if (per.contains(e)) 
                        buf.add(id);
            per = buf;
            buf = new HashSet<>();
        }
        IO.println(ids.iterator().next());
    }
}