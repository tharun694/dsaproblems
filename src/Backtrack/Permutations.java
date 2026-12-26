package Backtrack;



import java.util.ArrayList;
import java.util.List;

public class Permutations {
    public Permutations() {
        super();
    }

    public static void main(String[] args) {
        int[] var10000 = new int[]{1, 2, 3};
        System.out.println(combine(2, 2));
    }

    public static List<List<Integer>> permute(int[] nums) {
        return generate(new ArrayList(), nums);
    }

    static List<List<Integer>> generate(List<Integer> list, int[] nums) {
        List<List<Integer>> ans = new ArrayList();
        if (list.size() == nums.length) {
            ans.add(list);
            return ans;
        } else {
            for(int i = 0; i < nums.length; ++i) {
                if (!list.contains(nums[i])) {
                    list.add(nums[i]);
                    ans.addAll(generate(list, nums));
                    list.remove(list.size() - 1);
                }
            }

            return ans;
        }
    }

    public static List<List<Integer>> combine(int n, int k) {
        return combine(new ArrayList(), n, k, 1);
    }

    static List<List<Integer>> combine(List<Integer> list, int n, int k, int pos) {
        List<List<Integer>> ans = new ArrayList();
        if (list.size() == k) {
            ans.add(new ArrayList(list));
            return ans;
        } else {
            for(int i = pos; i <= n; ++i) {
                list.add(i);
                ans.addAll(new ArrayList(combine(list, n, k, ++pos)));
                list.remove(list.size() - 1);
            }

            return ans;
        }
    }
}

