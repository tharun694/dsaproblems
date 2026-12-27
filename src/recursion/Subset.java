package recursion;

//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//



import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class Subset {
    public Subset() {
        super();
    }

    public static void main(String[] args) {
    }

    public static List<List<Integer>> groupAnagrams(int[] nums) {
        List<List<Integer>> outer = new ArrayList();
        List<Integer> in = new ArrayList();
        outer.add(in);

        for(int num : nums) {
            int n = outer.size();

            for(int i = 0; i < n; ++i) {
                List<Integer> var9 = new ArrayList((Collection)outer.get(i));
                var9.add(num);
                outer.add(var9);
            }
        }

        return outer;
    }
}
