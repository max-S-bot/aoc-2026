import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

class Day4 {
    static void main() throws IOException {
        var foo = Files.readAllLines(Path.of("../data/day4.txt"));
        var n = 0l;
        for (var bar : foo) n += foo(bar);
        IO.println(n);
        IO.println(foo(foo.stream().reduce("", (baz, quux) -> baz + quux)));
    }

    static int foo(String l) {
        out: for (int i = 1; ; i++) {
            var s = l.substring(0, i).toCharArray();
            for (int j = i; j < l.length(); j++)
                if (s[j % i] == '?') 
                    s[j % i] = l.charAt(j);
                else if (s[j % i] != l.charAt(j) && l.charAt(j) != '?')
                    continue out;
            return i;
        }
    }
}