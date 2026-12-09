package w2;
public class E18 {
    public static void main(String[] args) {
        int loopCount = 100000;

        long startTime = System.nanoTime();
        String s = "";
        for (int i = 0; i < loopCount; i++) {
            s += i;
        }
        long endTime = System.nanoTime();
        long elapsedTime = endTime - startTime;
        System.out.println(elapsedTime);

        long startTime2 = System.nanoTime();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < loopCount; i++) {
            sb.append(i);
        }
        long endTime2 = System.nanoTime();
        long elapsedTime2 = endTime2 - startTime2;

        System.out.println(elapsedTime2);
        System.out.println("String+=耗时 " + elapsedTime + " ns");
        System.out.println("append耗时 " + elapsedTime2 + " ns");
    }
}