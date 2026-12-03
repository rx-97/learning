package w2;

import java.util.Scanner;

public class E7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("请输入成绩：");
        int r = sc.nextInt();
        if(r>=95){
            System.out.println("A");
        } else if (r>=85) {
            System.out.println("B");
        } else if (r>=75) {
            System.out.println("C");
        } else if (r>=65) {
            System.out.println("D");
        }else
            System.out.println("E");

        switch (r / 10) {
            case 10, 9 -> System.out.println("A");
            case 8     -> System.out.println("B");
            case 7     -> System.out.println("C");
            case 6     -> System.out.println("D");
            default    -> System.out.println("E");
        }
    }
}