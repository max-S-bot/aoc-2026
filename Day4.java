import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

class Day4 {
    static void main() throws IOException {
        var foo = Files.readAllLines(Path.of("data/day4.txt"));
        var n = 0l;
        for (var l : foo)
            out: for (int i = 1; i <= l.length(); i++) {
                var s = l.substring(0, i).toCharArray();
                for (int j = i; j < l.length(); j++)
                    if (s[j % i] == '?') 
                        s[j % i] = l.charAt(j);
                    else if (s[j % i] != l.charAt(j) && l.charAt(j) != '?')
                        continue out;
                n += i;
                break;
            }
        IO.println(n);
        var b = foo.stream().reduce("", (a, c) -> a + c);
        var l = b;
        out: for (int i = 1; i <= l.length(); i++) {
            var s = l.substring(0, i).toCharArray();
            for (int j = i; j < l.length(); j++)
                if (s[j % i] == '?') 
                    s[j % i] = l.charAt(j);
                else if (s[j % i] != l.charAt(j) && l.charAt(j) != '?')
                    continue out;
            IO.println(i);
            break;
        }
    }
}