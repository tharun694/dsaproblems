

//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package recursion;

import java.util.Arrays;

public class Quicksort {
    public Quicksort() {
        super();
    }

    public static void main(String[] args) {
        int[] arr = new int[]{5, 4, 3, 2, 1};
        sort(arr, 0, arr.length - 1);
        System.out.println(Arrays.toString(arr));
    }

    static void sort(int[] arr, int low, int high) {
        if (low < high) {
            int s = low;
            int e = high;
            int m = low + (high - low) / 2;
            int pivot = arr[m];

            while(s <= e) {
                while(arr[s] < pivot) {
                    ++s;
                }

                while(arr[e] > pivot) {
                    --e;
                }

                if (s <= e) {
                    int temp = arr[s];
                    arr[s] = arr[e];
                    arr[e] = temp;
                    ++s;
                    --e;
                }
            }

            sort(arr, low, e);
            sort(arr, s, high);
        }
    }
}
