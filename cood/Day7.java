import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

class Day7 {
    static void main() throws IOException {
        var foo = Files.lines(Path.of("../data/day7.txt")).map(l -> l.split(" is ")).toList();
        var map = new HashMap<String, String>();
        for (var l : foo)
            map.put(l[0], l[1]);
        find(map, "SHOVEL");
        IO.println(Arrays.toString(cache.get("SHOVEL")));
        for (var loc : map.keySet())
            try{ find(map, loc); }catch(Exception e){}
        IO.println(cache.size());
    }

    private static Map<String, int[]> cache = new HashMap<>();

    static void find(Map<String, String> map, String loc) {
        if(cache.containsKey(loc)) return;
        var inst = map.get(loc);
        if (inst.charAt(0) == 'a')
            cache.put(loc, parse(inst.substring(3)));
        else if (inst.contains("from")) {
            var off = parse(inst.substring(0, inst.indexOf(" ")));
            var id = inst.substring(inst.lastIndexOf(" ")+1);
            find(map, id);
            var p = cache.get(id);
            cache.put(loc, new int[]{off[0] + p[0], off[1] + p[1]});
        } else {
            var pid = inst.substring(inst.indexOf(" ")+1, inst.indexOf("a")-1);
            var qid = inst.substring(inst.lastIndexOf(" ")+1);
            find(map, pid);
            find(map, qid);
            var p = cache.get(pid);
            var q = cache.get(qid);
            cache.put(loc, new int[]{(p[0] + q[0]) / 2, (p[1] + q[1]) / 2});
        }
    }

    static int[] parse(String l) {
        return Arrays.stream(l.split(",")).mapToInt(Integer::parseInt).toArray();
    }

    static class partial {
        private final String loc;
        private final boolean from;
        private int[] p = null;
        private int[] q = null;

        partial(String loc, String inst) {
            this.loc = loc;
            this.from = inst.contains("from");
            // if (from) {
            //     p = parse(inst.substring(inst.lastIndexOf(" ")+1));
            //     try {
            //         q = find();
            //     } catch(NullPointerException npe) {}
            // } else {
            //     p = ;
            // }
        }

        int[] resolve() {
            if (p == null || q == null)
                return null;
            else if (from)
                return new int[]{p[0] + q[0], p[1] + q[1]};
            else 
                return new int[]{(p[0] + q[0]) / 2, (p[1] + q[1]) / 2};
        }
    }


}