package w2;

import java.util.Scanner;

public class E17 {
    public static void main(String[] args) {
//        开启输入流
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the string : ");
        String s = scanner.nextLine();

//        将输入的内容反转
        StringBuilder reverse = new StringBuilder(s);
        String string = reverse.reverse().toString();

//        忽略大小写比较
        boolean b = s.equalsIgnoreCase(string);

        if(b){
            System.out.println("Yes");
        }else
            System.out.println("No");


        System.out.println(reverse);

        scanner.close();
    }
}