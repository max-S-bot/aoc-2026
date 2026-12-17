
import java.nio.file.Files; 
import java.nio.file.Path;
import java.io.IOException;
import java.util.*;

class Day10 {
    static void main() throws IOException {
        var foo = Files.readString(Path.of("../data/day10.txt")).split("\n\n");
        var p = 1l;
        for (var r : foo) {
            var grid = r.split("\n");
            var n = 0l;
            for (int i = 0; i < grid.length; i++)
                for (int j = 0; j < grid[0].length(); j++)
                    if (grid[i].charAt(j) == '@')
                        n += find(grid, new HashSet<>(), i, j);
            p *= n;
        }
        IO.println(p);
    }
    
    static int find(String[] grid, Set<point> visited, int i, int j) {
        visited.add(point(i, j));
        var min = grid.length * grid[0].length();
        for (var p : new point[]{point(i - 1, j), point(i + 1, j), point(i, j - 1), point(i, j + 1)})
            if (!visited.contains(p)) 
                if (grid[p.i()].charAt(p.j()) == 'S')
                    return 1;
                else if (grid[p.i()].charAt(p.j()) == '.')
                    min = Math.min(min, 1 + find(grid, visited, p.i(), p.j()));
        return min;
    }

    static point point(int i, int j) {return new point(i, j);}
    static record point(int i, int j) {}
}
