package w2;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class E20 {
    public static void main(String[] args) {
        LocalDateTime now = LocalDateTime.now();
        System.out.println(now);
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

        String dateStr = now.format(fmt);
        System.out.println("当前时间：" + dateStr);

        double money1 = 12345.678;
        // %.2f 保留两位小数；%,.2f带千分位
        String moneyShow1 = String.format("金额：%.2f", money1);
        String moneyShow2 = String.format("带千分位金额：%,.2f", money1);

        System.out.println(moneyShow1);
        System.out.println(moneyShow2);
    }
}