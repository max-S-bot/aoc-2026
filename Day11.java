import java.nio.file.Files; 
import java.nio.file.Path;
import java.io.IOException;

class Day11 {
    static void main() throws IOException {
        var foo = Files.readAllLines(Path.of("data/day11.txt"));
        var acc = 2026l;
        for (var l : foo) {
            if (l.contains("if"))
                if (l.contains("<")) {
                    if (Long.parseLong(l.substring(l.lastIndexOf(" ")+1)) <= acc) 
                        continue;
                } else {
                    if (Long.parseLong(l.substring(l.lastIndexOf(" ")+1)) >= acc) 
                        continue;
                }
            var min = l.indexOf(" - ");
            var plus = l.indexOf("+") + 2;
            var end = l.indexOf(" ", plus);
            if (min != -1)
                acc = Long.parseLong(l.substring(l.indexOf("=")+2, min)) - acc;
            else
                acc += Long.parseLong(l.substring(plus, end == -1 ? l.length() : end));
        }
        IO.println(acc);
    }
}
