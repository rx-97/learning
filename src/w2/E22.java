package w2;

import java.util.Scanner;

public class E22 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter number: ");
        String number = scanner.nextLine();

        try {
            // 可能报错：字符串转数字失败
            int num = Integer.parseInt(number);
            System.out.println("输入数字是：" + num);

            System.out.print("请输入除数：");
            int div = Integer.parseInt(scanner.nextLine());
            // 可能报错：除零异常W
            int res = num / div;
            System.out.println("计算结果=" + res);

            int[] arr = new int[3];
            arr[3] = 1;

        } catch (NumberFormatException e) {
            // 输入不能转数字，打印消息，不要空{}吞异常
            System.out.println("异常：输入不是合法整数！"+e.getMessage());
        } catch (ArithmeticException e) {
            System.out.println("异常：不能除以0！"+e.getMessage());
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("异常：数组下标越界！" + e.getMessage());
        }
        finally {
            //无论是否异常，一定会执行
            System.out.println("【finally】程序执行结束");
        }
        scanner.close();
    }
}