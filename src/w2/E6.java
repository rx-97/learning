package w2;

import java.util.Scanner;

public class E6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("请输入年份：");
        int r = sc.nextInt();
        if(r%4==0 && r%100!=0 || r%400==0){
            System.out.println("输入年份为闰年");
        }else
            System.out.println("输入年份不是闰年");
    }
}