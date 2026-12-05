import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

class Day5 {
    
    static void main() throws IOException {
        var foo = Files.readString(Path.of("data/day5.txt")).split(" ");
        var set = new HashSet<Long>(Set.of(0l));
        for (int i = 0; i < foo.length; i++)
            for (int j = 0; j < foo.length; j++)
                for (int k = 0; k < foo.length; k++)
                    for (int l = 0; l < 6; l++)
                        set.add(apply(apply(apply(0, 
                            l < 2 ? foo[i] : l < 4 ? foo[j] : foo[k]), 
                            l == 0 || l == 5 ? foo[j] : l == 1 || l == 3 ? foo[k] : foo[i]),
                            l == 0 || l == 2 ? foo[k] : l == 1 || l == 4 ? foo[j] : foo[i]));
        for (int i = 0; i < foo.length; i++)
            for (int j = 0; j < foo.length; j++) {
                set.add(apply(apply(0, foo[i]), foo[j]));
                set.add(apply(apply(0, foo[j]), foo[i]));
            }
        for (int i = 0; i < foo.length; i++)
            set.add(apply(0, foo[i]));
        IO.println(set.stream().mapToLong(n -> n).sum());
        var bar = new HashSet<>(set);
        int j = 0;
        do {
            set = new HashSet<>(bar);
            for (var i : foo) 
                for (var n : set)
                    bar.add(apply(n, i));
        } while (bar.size() != set.size());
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