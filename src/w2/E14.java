package w2;

import java.util.Arrays;

import static w2.E12.reverse;

public class E14 {
    public static void main(String[] args) {
        int[] arr = {3, 1, 4, 1, 5};
        System.out.println("sum = " + sum(arr));
        System.out.println("avg = " + avg(arr));
        System.out.println("max = " + max(arr));
        System.out.println("min = " + min(arr));
        System.out.println("reversed = " + Arrays.toString(reverseCopy(arr)));
    }

    private static long[] reverseCopy(int[] arr) {
        long[] res = new long[arr.length];
        for (int i = 0; i < arr.length; i++) {
            res[i] = arr[arr.length - 1 - i];
        }
        return res;
    }

    static int sum(int[] a) {
        int sum = 0;
        for (int i = 0; i < a.length; i++) {
            sum += a[i];
        }
        return sum;
    }
    static double avg(int[] a) {
        int sum = 0;
        for (int i = 0; i < a.length; i++) {
            sum += a[i];
        }
        return (double)sum / a.length;
    }
    static int max(int[] a) {
        int max = a[0];
        for (int i = 1; i < a.length; i++) {
            if (a[i] > max) {
                max = a[i];
            }
        }
        return max;
    }
    static int min(int[] a) {
        int min = a[0];
        for (int i = 1; i < a.length; i++) {
            if (a[i] < min) {
                min = a[i];
            }
        }
        return min;
    }
}