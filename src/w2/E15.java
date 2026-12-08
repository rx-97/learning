package w2;

import java.util.Arrays;
import java.util.Random;

public class E15 {
    public static void main(String[] args) {
        int a = 10;
        String b = "asd";
        Random random = new Random();
        int[] c = new int[10];
        for (int i = 0; i < c.length; i++) {
            c[i] = random.nextInt(100);
        }

        iPrint(a);
        iPrint(b);
        iPrint(c);
    }

    static void iPrint(int x){
        System.out.println(x);
    }
    static void iPrint(String x) {
        System.out.println(x);
    }
    static void iPrint(int[] x){
        System.out.println(Arrays.toString(x));
    }
}