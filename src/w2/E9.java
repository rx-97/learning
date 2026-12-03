package w2;
public class E9 {
    public static void main(String[] args) {
        int temp = 0;
        for (int i = 1; i < 101; i++) {
            if (i % 3 == 0) {
                continue;
            }
            temp+=i;
        }
        System.out.println(temp);
    }
}