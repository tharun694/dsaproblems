//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package recursion;

public class Zeros {
    public Zeros() {
        super();
    }

    public static void main(String[] args) {
        int[] nums = new int[]{10, 2, 5, 3};
        System.out.println(checkIfExist(nums));
    }

    public static boolean checkIfExist(int[] arr) {
        int end = arr.length - 1;

        for(int i = 0; i <= end; ++i) {
            for(int j = 0; j <= end; ++j) {
                if (arr[i] == 2 * arr[j] && arr[i] != arr[j]) {
                    return true;
                }
            }
        }

        return false;
    }
}
