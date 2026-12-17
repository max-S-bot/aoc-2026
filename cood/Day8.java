import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

class Day8 {
    static void main() throws IOException {
        var foo = Files.lines(Path.of("../data/day8.txt")).map(l -> l.substring(l.lastIndexOf(" ") + 1)).toList();
        var seed = foo.get(0);
        var start = Integer.parseInt(foo.get(1)) - 1;
        var len = Integer.parseInt(foo.get(2));
        var bar = new StringBuilder(seed);
        for (int i = 0; bar.length() < start + len; i++)
            bar.append(new StringBuilder(bar.substring(i, i + i + 1)).reverse());
        IO.println(bar.substring(start, start + len));
        var lStart = 100000000000000l + start;
        var baz = "";
        var l = (long) seed.length();
        var i = 0;
        while (lStart + len > l)
            l += ++i;
        for (int j = 0; j < len; j++) {
            var idx = lStart + j;
            var curL = l;
            for (int k = i; k > 0; curL -= k--)
                if (idx >= (curL - k))
                    idx = k + curL - idx - 2;
            baz += seed.charAt((int) idx);
        }
        IO.println(baz);
    }
}