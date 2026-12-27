//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package recursion;

public class Solution {
    public Solution() {
        super();
    }

    public static void main(String[] args) {
        int n = 10;
        System.out.println(summa(n));
    }

    static boolean summa(int n) {
        if (n < 0) {
            return false;
        } else {
            System.out.println(n);
            summa(n + 1);
            summa(n - 1);
            System.out.println(n);
            return true;
        }
    }
}
