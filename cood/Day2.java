import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

class Day2 {
    static void main() throws IOException {
        var foo = Files.readString(Path.of("../data/day2.txt"));
        var str = "roygbv";
        var idx = 0L;
        for (int i = 0; i < foo.length(); i++)  
            while (str.charAt((int) (++idx % 6)) != foo.charAt(i));
        IO.println(idx);
        var map = new HashMap<Character, Integer>();
        for (int i = 0; i < foo.length(); i++)
            map.put(foo.charAt(i), 1 + map.getOrDefault(foo.charAt(i), 0));
        long s = map.get('r') * 6;
        map.remove('r');
        while (map.size() != 0) {
            var key = 'r';
            var d = 0;
            for (var k : map.keySet()) {
                var c = 0;
                while (str.charAt((int) ((s + ++c) % 6)) != k);
                if (c > d) {
                    key = k;
                    d = c;
                }
            }
            s += d + (map.get(key) - 1) * 6;
            map.remove(key);
        }
        IO.println(s);
    }
}