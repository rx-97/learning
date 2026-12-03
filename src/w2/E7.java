package w2;

import java.util.Scanner;

public class E7 {
    public static void main(String[] args) {
        int score = sc.nextInt();

// 版本 1：if-else
        String grade1;
        if (score >= 90)      grade1 = "A";
        else if (score >= 80) grade1 = "B";
        else if (score >= 70) grade1 = "C";
        else if (score >= 60) grade1 = "D";
        else                  grade1 = "E";

// 版本 2：switch（Java 14+ 表达式，可直接赋值）
        String grade2 = switch (score / 10) {
            case 10, 9 -> "A";
            case 8     -> "B";
            case 7     -> "C";
            case 6     -> "D";
            default    -> "E";
        };

        System.out.println("if-else: " + grade1);
        System.out.println("switch : " + grade2);git add src\w2\E7.java

    }
}