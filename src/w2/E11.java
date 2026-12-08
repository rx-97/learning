package w2;

import java.util.Arrays;

public class E11 {
    public static void main(String[] args) {
        int[] arr = new int[10];
        int sum = 0;
        double avg =0;
        if (arr.length == 0) {
            System.out.println("数组为空");
            return;
        }
        int max = arr[0],min = arr[0];


        for (int i = 0; i < arr.length; i++) {
            arr[i] = i;
            sum += arr[i];
        }
        avg = (double)sum/arr.length;

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) max = arr[i];
            if (arr[i] < min) min = arr[i];
        }

        if (arr.length == 0) {
            System.out.println("数组为空");
            return;
        }

        System.out.println(sum);//求i和
        System.out.println(avg);
        System.out.println(max);
        System.out.println("min = " + min);
        System.out.println(Arrays.toString(arr));
    }
}