import java.nio.file.Files; 
import java.nio.file.Path;
import java.io.IOException;
import java.util.*;

class Day9 {
    static void main() throws IOException {
        var foo = Files.lines(Path.of("../data/day9.txt")).map(String::toCharArray).toArray(char[][]::new);
        var top = Set.of('-', 'L', 'J', '#');
        var lef = Set.of('|', '7', 'J', '#');
        var bot = Set.of('-', '7', 'F', '#');
        var rig = Set.of('|', 'L', 'F', '#');
        var map = Map.of('|', 2, '-', 3, 'F', 5, '7', 7, 'L', 11, 'J', 13, '.', 0, '#', 0);
        for (boolean flag = true, temp = flag; temp; temp = flag, flag = false)
            for (int i = 0; i < foo.length; i++)
                for (int j= 0; j < foo[0].length; j++)
                    if (foo[i][j] == '.')  {
                        foo[i][j] = 
                        switch((i == 0 || top.contains(foo[i - 1][j]) ? 0b1 : 0)
                        | (j == 0 || lef.contains(foo[i][j - 1]) ? 0b10 : 0)
                        | (i + 1 == foo.length || bot.contains(foo[i + 1][j]) ? 0b100 : 0)
                        | (j + 1 == foo[0].length || rig.contains(foo[i][j + 1]) ? 0b1000 : 0)) 
                        {
                            case 0b0011 -> 'F';
                            case 0b1001 -> '7';
                            case 0b0110 -> 'L';
                            case 0b1100 -> 'J';
                            case 0b0101 -> '-';
                            case 0b1010 -> '|';
                            default -> foo[i][j];
                        };
                        foo[i][j] = switch((i != 0 && !top.contains(foo[i - 1][j]) && foo[i - 1][j] != '.' ? 0b1 : 0)
                        | (j != 0 && !lef.contains(foo[i][j - 1]) && foo[i][j - 1] != '.' ? 0b10 : 0)
                        | (i + 1 != foo.length && !bot.contains(foo[i + 1][j]) && foo[i + 1][j] != '.' ? 0b100 : 0)
                        | (j + 1 != foo[0].length && !rig.contains(foo[i][j + 1]) && foo[i][j + 1] != '.' ? 0b1000 : 0)) 
                        {
                            case 0b0011 -> 'J';
                            case 0b1001 -> 'L';
                            case 0b0110 -> '7';
                            case 0b1100 -> 'F';
                            case 0b0101 -> '|';
                            case 0b1010 -> '-';
                            default -> foo[i][j];
                        };
                        if (foo[i][j] != '.') flag = true;
                    }
        var n = 0l;
        for (int i = 0; i < foo.length; i++)
            for (int j = 0; j < foo[0].length; j++)
                n += map.get(foo[i][j]) * (1 + i + j * 1000);
        IO.println(n);
    }
}
