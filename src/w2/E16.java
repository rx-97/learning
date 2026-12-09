package w2;

import java.util.Arrays;
import java.util.Scanner;

public class E16 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();

        int[] counts = new int[128];              // ASCII 范围
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c < 128) counts[c]++;
        }


        for (int i = 0; i < 128; i++) {
            if (counts[i] > 0) {
                System.out.println((char) i + " : " + counts[i]);//将i的大小转换字符为就是存住的字符
            }
        }

    }

    static void countString(String str) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter number: ");
        String string = scanner.nextLine();

        char ch;

        int upper = 0;    // 大写字母
        int lower = 0;    // 小写字母
        int digit = 0;    // 数字
        int other = 0;    // 其他

        for (int i = 0; i < string.length(); i++) {
            ch = string.charAt(i);
            if (ch >= 'A' && ch <= 'Z') {
                upper++;
            } else if (ch >= 'a' && ch <= 'z') {
                lower++;
            } else if (ch >= '0' && ch <= '9') {
                digit++;
            } else {
                other++;
            }
        }

        System.out.println("大写：" + upper);
        System.out.println("小写：" + lower);
        System.out.println("数字：" + digit);
        System.out.println("其他：" + other);
        scanner.close();
    }
}