package w2;                    // 对应 src/w2/ 目录

import java.util.Arrays;

public class E2 {            // 对应 Day1.java
    public static void main(String[] args) {   // 程序入口
        int a = 10, b = 20;
        int temp = a;
        a = b;
        b = temp;
        System.out.println("交换前：a=10, b=20");
        System.out.println("交换后：a=" + a + ", b=" + b);


    }
}