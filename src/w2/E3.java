package w2;                    // 对应 src/w2/ 目录

import java.util.Arrays;
import java.util.Scanner;


public class E3 {            // 对应 Day1.java
    public static void main(String[] args) {   // 程序入口

        Scanner sc = new Scanner(System.in);
        System.out.print("请输入半径：");
        double r = sc.nextDouble();

        double area = Math.PI * r * r;
        double perimeter = 2 * Math.PI * r;

        System.out.printf("面积：%.2f%n", area);
        System.out.printf("周长：%.2f%n", perimeter);


    }
}