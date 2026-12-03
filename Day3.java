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
        n = 0;
        for (int i = 0; i < foo.length; i++) 
            for (int j = 0; j < foo[0].length; j++)
                if (foo[i][j] == '#')
                    for (int k = 1; k < foo.length - i + foo[0].length - j - 2; k++)
                        for (int l = 0; l <= k; l++)
                            if (foo[i+l][j+k-l] + foo[i+k-l][j-k] + foo[i+k][j-l] == 3*'#')
                                n++;
        IO.println(n);
    }
}