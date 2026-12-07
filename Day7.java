import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

class Day7 {
    static void main() throws IOException {
        var foo = Files.lines(Path.of("data/day7.txt")).map(l -> l.split(" is ")).toList();
        var map = new HashMap<String, String>();
        for (var l : foo)
            map.put(l[0], l[1]);
        IO.println(Arrays.toString(find(map, "SHOVEL")));
        // IO.println(Arrays.toString(find(map, "X")));
        for (var loc : map.keySet())
            try{ find(map, loc); }catch(Exception e){}
        for (var loc : map.keySet())
            try{ find(map, loc); }catch(Exception e){}
        IO.println(Arrays.toString(cache.get("JBH")));
    }

    private static Map<String, int[]> cache = new HashMap<>();

    static int[] find(Map<String, String> map, String loc) {
        if(cache.containsKey(loc)) 
            return cache.get(loc);
        var inst = map.get(loc);
        if (!map.containsKey(loc))
            cache.put(loc, fancyFind(map, loc));
        else if (inst.charAt(0) == 'a')
            cache.put(loc, Arrays.stream(inst.substring(3).split(",")).mapToInt(Integer::parseInt).toArray());
        else if (inst.contains("from")) {
            var off = Arrays.stream(inst.substring(0, inst.indexOf(" ")).split(",")).mapToInt(Integer::parseInt).toArray();
            var p = find(map, inst.substring(inst.lastIndexOf(" ")+1));
            cache.put(loc, new int[]{off[0] + p[0], off[1] + p[1]});
        } else {
            var p = find(map, inst.substring(inst.indexOf(" ")+1, inst.indexOf("a")-1));
            var q = find(map, inst.substring(inst.lastIndexOf(" ")+1));
            cache.put(loc, new int[]{(p[0] + q[0]) / 2, (p[1] + q[1]) / 2});
        }
        return cache.get(loc);
    }

    static int[] fancyFind(Map<String, String> map, String loc) {
        
        return null;
    }

}