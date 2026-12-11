package w2;

import java.util.Random;
import java.util.Scanner;

public class E23 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();
        boolean again;

        do {
            int target = random.nextInt(100) + 1;
            playOnce(sc, target);
            again = askReplay(sc);
        } while (again);

        System.out.println("游戏已退出");
        sc.close();
    }

    static void playOnce(Scanner sc, int target) {
        int tries = 0;
        boolean guessed = false;
        final int MAX = 7;

        while (tries < MAX) {
            int guess = readGuess(sc);
            if (guess == -1) {
                continue;
            }
            tries++;
            System.out.println("第 " + tries + " 次");
            guessed = checkGuess(guess, target);
            if (guessed) {
                break;
            }
        }
        // 次数耗尽，提示答案
        if (!guessed) {
            System.out.println("机会用完！正确答案：" + target);
        }
    }

    static int readGuess(Scanner sc) {
        System.out.print("请输入 1-100：");
        String line = sc.nextLine().trim();
        try {
            int n = Integer.parseInt(line);
            if (n < 1 || n > 100) {
                System.out.println("超出范围");
                return -1;
            }
            return n;
        } catch (NumberFormatException e) {
            System.out.println("不是数字");
            return -1;
        }
    }

    static boolean checkGuess(int guess, int target) {
        if (guess == target) {
            System.out.println("恭喜，猜中！");
            return true;
        } else if (guess > target) {
            System.out.println("大了");
        } else {
            System.out.println("小了");
        }
        return false;
    }

    static boolean askReplay(Scanner sc) {
        while (true) {
            System.out.print("是否再来一局？输入y继续 / n退出：");
            String input = sc.nextLine().trim();
            if ("y".equalsIgnoreCase(input)) {
                return true;
            } else if ("n".equalsIgnoreCase(input)) {
                return false;
            } else {
                System.out.println("输入无效，请输入 y 或者 n");
            }
        }
    }
}
