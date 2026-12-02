import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

class Day2 {
    static void main() throws IOException {
        var foo = Files.readString(Path.of("data/day2.txt"));
        var str = "roygbv";
        long idx = 0;
        for (int i = 0; i < foo.length(); i++)  
            while (str.charAt((int) (++idx % 6)) != foo.charAt(i));
        IO.println(idx);
        var map = new HashMap<String, Integer>();
        for (int i = 0; i < foo.length(); i++)
            map.put(foo.charAt(i), map.getOrDefault(foo.charAt(i), 0));
    }
}