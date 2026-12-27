package recursion;

//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//



public class Linearsearch {
    public Linearsearch() {
        super();
    }

    public static void main(String[] args) {
        int[] arr = new int[]{5, 6, 7, 8, 9, 1, 2, 3};
        System.out.println(search(arr, 79, 0, arr.length - 1));
    }

    static int search(int[] arr, int target, int s, int e) {
        if (s > e) {
            return -1;
        } else {
            int m = s + (e - s) / 2;
            if (arr[m] == target) {
                return m;
            } else {
                return arr[m] >= arr[s] && target >= arr[m] ? search(arr, 7, 0, m - 1) : search(arr, 7, m + 1, e);
            }
        }
    }
}

