package w2;

import java.util.Random;
import java.util.Scanner;

public class E10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int target = random.nextInt(100) + 1;   // 0-99 加 1 → 1-100
        int tries = 0;
        boolean guessed = false;

        while (tries < 7) {
            int guess = readGuess(sc);
            if (guess == -1) {
                continue;                        // 非法输入不消耗次数
            }
            tries++;
            System.out.println("第 " + tries + " 次");

            // TODO 1：比较 guess 和 target
            if (guess == target) {
                // 猜中
                guessed = true;
                System.out.println("猜中");
                break;
            } else if (guess > target) {
                System.out.println("大了");
            } else {
                // 小了
                System.out.println("小了");
            }
            //   相等 → guessed = true; 打印"猜对了"; break;
            //   大了 → 打印"大了"
            //   小了 → 打印"小了"
        }

        // TODO 2：如果 !guessed，打印"机会用完了，答案是 " + target
        if (!guessed) {
            System.out.println("机会用完了，答案是 " + target);
        }
        sc.close();
    }

    // 读一个 1-100 的整数；非法输入返回 -1
    static int readGuess(Scanner sc) {
        System.out.print("请输入 1-100 的整数：");
        String line = sc.nextLine().trim();
        try {
            int n = Integer.parseInt(line);
            if (n < 1 || n > 100) {
                System.out.println("超出范围，请输入 1-100");
                return -1;
            }
            return n;
        } catch (NumberFormatException e) {
            System.out.println("不是数字，请重新输入");
            return -1;
        }
    }
}