//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package recursion;

import java.util.ArrayList;

public class Sort {
    public Sort() {
        super();
    }

    public static void main(String[] args) {
        int[] arr = new int[]{0, 3, 4, 50, 6, 6, 44};
        ArrayList<Integer> ans = indexlast(arr, 0, 6);
        System.out.println(indexlast(arr, 0, 6));
    }

    static boolean indexlast1(int[] arr, int index, int target) {
        return index != arr.length - 1;
    }

    static ArrayList<Integer> indexlast(int[] arr, int index, int target) {
        ArrayList<Integer> list = new ArrayList();
        if (index == arr.length - 1) {
            return list;
        } else {
            if (arr[index] == target) {
                list.add(index);
            }

            ArrayList<Integer> list1 = indexlast(arr, index + 1, 6);
            list.addAll(list1);
            return list;
        }
    }
}

