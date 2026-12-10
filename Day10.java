
import java.nio.file.Files; 
import java.nio.file.Path;
import java.io.IOException;
import java.util.*;

class Day10 {
    static void main() throws IOException {
        var foo = Files.readString(Path.of("data/day10.txt")).split("\n\n");
        IO.println(Arrays.stream(foo).map(r -> r.split("\n")).mapToLong(r -> { 
            var n = 0l;
            for (int i = 0; i < r.length; i++)
                for (int j = 0; j < r[0].length(); j++)
                    if (r[i].charAt(j) == '@')
                        n += find(r, new HashSet<>(), i, j);
            return n;
        }).reduce(1, (a, c) -> a * c));
    }
    
    static int find(String[] grid, Set<point> visited, int i, int j) {
        visited.add(point(i, j));
        var min = grid.length * grid[0].length();
        for (var p : new point[]{point(i - 1, j), point(i + 1, j), point(i, j - 1), point(i, j + 1)})
            if (!visited.contains(p) && p.i() >= 0 && p.i() < grid.length && p.j() >= 0 && p.j() < grid[0].length()) 
                if (grid[p.i()].charAt(p.j()) == 'S')
                    return 1;
                else if (grid[p.i()].charAt(p.j()) == '.')
                    min = Math.min(min, 1 + find(grid, visited, p.i(), p.j()));
        return min;
    }

    static point point(int i, int j) {return new point(i, j);}
    static record point(int i, int j) {}
}
