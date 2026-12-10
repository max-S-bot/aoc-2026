import java.nio.file.Files; 
import java.nio.file.Path;
import java.io.IOException;
import java.util.*;

class Day9 {
    static void main() throws IOException {
        var foo = Files.lines(Path.of("data/day9.txt")).map(String::toCharArray).toArray(char[][]::new);
        var top = Set.of('-', 'L', 'J', '#');
        var lef = Set.of('|', '7', 'J', '#');
        var bot = Set.of('-', '7', 'F', '#');
        var rig = Set.of('|', 'L', 'F', '#');
        for (int i = 0; i < foo.length; i++)
            for (int j= 0; j < foo[0].length; j++) {
                var topBlock = i == 0 || top.contains(foo[i - 1][j]);
                var lefBlock = j == 0 || lef.contains(foo[i][j - 1]);
                var botBlock = i + 1 == foo.length || bot.contains(foo[i + 1][j]);
                var rigBlock = j + 1 == foo[0].length || rig.contains(foo[i][j + 1]);
                
            }

    }
}
