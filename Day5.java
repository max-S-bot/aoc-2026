import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

class Day5 {
    
    static void main() throws IOException {
        var foo = Files.readString(Path.of("data/day5.txt")).split(" ");
        var set = new HashSet<>(Set.of(0l));
        var bar = new HashSet<>(set);
        for (int j = 0; j < 3 || bar.size() != set.size(); j++) {
            if (j == 3) 
                IO.println(bar.stream().mapToLong(n -> n).sum());
            set = new HashSet<>(bar);
            for (var i : foo) 
                for (var n : set)
                    bar.add(apply(n, i));
        }
        IO.println(bar.stream().mapToLong(n -> n).sum());
    }

    static long apply(long cur, String c) {
        var r = cur;
        if (c.charAt(1) == '*')
            r *= Integer.parseInt(c.substring(2, 3));
        else if (c.charAt(1) == '/')
            r /= Integer.parseInt(c.substring(2, 3));
        else if (c.charAt(2) == '-')
            r = Integer.parseInt((""+cur).replaceAll(c.substring(1, 2), c.substring(4, 5)));
        else if (c.charAt(1) == 'o')
            r = Integer.parseInt(Long.toString(cur, 8));
        else if (c.charAt(1) == 'b')
            r = cur < 10 ? 0 : Integer.parseInt((cur+"").substring(0, (cur+"").length()-1));
        else
            r = Integer.parseInt((cur == 0 ? "" : cur+"") + c.substring(1, 2));
        return r > 9999 ? cur : r;
    }
}