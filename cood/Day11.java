import java.nio.file.Files; 
import java.nio.file.Path;
import java.io.IOException;
import java.util.*;

class Day11 {
    static void main() throws IOException {
        var foo = Files.readAllLines(Path.of("../data/day11.txt"));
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
        var accs = new HashSet<>(Set.of(2026l));
        var temp = new HashSet<Long>();
        for (int i = foo.size() - 1; i >= 0; i--) {
            var l = foo.get(i);
            var min = l.indexOf(" - ");
            var plus = l.indexOf("+") + 2;
            var end = l.indexOf(" ", plus);
            var val = Long.parseLong(min != -1 ? l.substring(l.indexOf("=")+2, min) : l.substring(plus, end == -1 ? l.length() : end));
            temp.clear();
            for (var a : accs) {
                var tent = (min != -1 ? val - a : a - val);
                if (l.contains("if")) {
                    var comp = Long.parseLong(l.substring(l.lastIndexOf(" ")+1));
                    if (l.contains("<")) {
                        if (tent < comp) 
                            temp.add(tent);
                        if (a >= comp)
                            temp.add(a);
                    } else {
                        if (tent > comp) 
                            temp.add(tent);
                        if (a <= comp)
                            temp.add(a);
                    }
                } else temp.add(tent);
            }
            IO.println(i);
            accs.clear();
            accs.addAll(temp);
        }
        IO.println(accs.size());
    }
}
