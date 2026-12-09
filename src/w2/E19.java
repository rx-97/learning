package w2;

import java.util.Random;

public class E19 {
    public static void main(String[] args) {
        Random random = new Random();
        String pool = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
        StringBuilder stringBuilder = new StringBuilder();

        for (int i = 0; i < 6; i++) {
            int index = random.nextInt(pool.length());
            stringBuilder.append(pool.charAt(index));
        }

        String code = stringBuilder.toString();
        System.out.println("4位验证码为"+code);
    }
}