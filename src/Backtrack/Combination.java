package Backtrack;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Combination {
    public static List<List<Integer>> result;

    public Combination() {
        super();
    }

    public static void main(String[] args) {
        int[] candidates = new int[]{10, 1, 2, 7, 6, 1, 5};
        System.out.println(combinationSum2(candidates, 8));
    }

    public static void solve(int[] candidates, int idx, List<Integer> temp, int target) {
        if (target >= 0) {
            if (target == 0) {
                result.add(new ArrayList(temp));
            } else {
                for(int i = idx; i < candidates.length; ++i) {
                    if (i <= idx || candidates[i] != candidates[i - 1]) {
                        temp.add(candidates[i]);
                        solve(candidates, i + 1, temp, target - candidates[i]);
                        temp.remove(temp.size() - 1);
                    }
                }

            }
        }
    }

    public static List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);
        List<List<Integer>> ans = new ArrayList();
        combine(candidates, target, 0, new ArrayList(), ans);
        return ans;
    }

    static void combine(int[] candidates, int target, int pos, List<Integer> list, List<List<Integer>> ans) {
        if (target >= 0) {
            if (target == 0) {
                ans.add(new ArrayList(list));
            } else {
                for(int i = pos; i < candidates.length; ++i) {
                    if (i <= pos || candidates[i] != candidates[i - 1]) {
                        list.add(candidates[i]);
                        combine(candidates, target - candidates[i], i + 1, list, ans);
                        list.remove(list.size() - 1);
                    }
                }

            }
        }
    }
}

