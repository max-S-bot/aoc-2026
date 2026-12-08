import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

class Day8 {
    static void main() throws IOException {
        var foo = Files.lines(Path.of("data/day8.txt")).map(l -> l.substring(l.lastIndexOf(" ") + 1)).toList();
        var seed = foo.get(0);
        var start = Integer.parseInt(foo.get(1));
        var len = Integer.parseInt(foo.get(2));
        var bar = new StringBuilder(seed);
        for (int i = 0; bar.length() < start + len; i++)
            bar.append(new StringBuilder(bar.substring(i, i + i + 1)).reverse());
        IO.println(bar.substring(start - 1, start + len - 1));
        var lLen = 100000000000000L + len;
        
    }
}