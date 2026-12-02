package w2;

import java.util.Arrays;

public class E4 {
    public static void main(String[] args) {
        double d = 3.99;
        int i = (int) d;          // 3，小数被砍掉，不是四舍五入
        char c = (char) 65;       // 'A'
        int code = (int) 'A';     // 65

        System.out.println(i);        // 3
        System.out.println(c);        // A
        System.out.println(code);     // 65

    }
}