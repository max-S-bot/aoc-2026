import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

class Day3 {
    static void main() throws IOException {
        var foo = Files.lines(Path.of("data/day3.txt")).map(String::toCharArray).toArray(char[][]::new);
        var n = 0L;
        for (int i = 0; i < foo.length; i++) 
            for (int j = 0; j < foo[0].length; j++)
                if (foo[i][j] == '#')
                    for (int k = 1; j + k < foo[0].length && i + k < foo.length; k++)
                        if (foo[i+k][j] + foo[i+k][j+k] + foo[i][j+k] == 3*'#')
                            n++;
        IO.println(n);
        var s = 0l;
        for (int i = 0; i < foo.length; i++) 
            for (int j = 0; j < foo[0].length; j++)
                if (foo[i][j] == '#')
                    for (int k = 1; k <= foo.length + foo[0].length - 2; k++)
                        for (int l = 0; l <= k; l++)
                            if (i+k < foo.length && j+k-l < foo[0].length && j-l >= 0)
                                if (foo[i+l][j+k-l] + foo[i+k-l][j-l] + foo[i+k][j+k-2*l] == 3*'#')
                                    s++;
        IO.println(s-n);
    }
}