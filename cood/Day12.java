import java.nio.file.Files; 
import java.nio.file.Path;
import java.io.IOException;
import java.util.*;

class Day12 {
    static void main() throws IOException {
        var foo = Files.readString(Path.of("../data/day12.txt")).split("\n\n");
        var map = new HashMap<Character, Room>();
        for (int i = 0; i < foo.length; i += 3)
            map.put(foo[i].charAt(foo[i].indexOf("\"")+1), new Room(foo[i+1].split("\n"), foo[i+2].split("\n")));
        IO.println(map.size());
    }

    static record Room(String[] rec, String[] mun) {}
}
