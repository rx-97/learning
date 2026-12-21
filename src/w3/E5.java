package w3;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

public class E5 {
    public static void main(String[] args) {
        enumDemo();
        timeDemo();
    }

    public static void enumDemo(){
        OrderStatus status = OrderStatus.SHIPPED;
        System.out.println("当前订单状态：" + status);
        System.out.println("name()：" + status.name());
        System.out.println("ordinal()序号：" + status.ordinal());

//      字符串转枚举，注意：名称不存在抛出异常
        OrderStatus fromStr = OrderStatus.valueOf("SHIPPED");
        System.out.println("valueOf转换结果：" + fromStr);

        System.out.println("==valueOf遍历枚举==");
        for (OrderStatus orderStatus : OrderStatus.values()) {
            System.out.printf("序号:%d  名称:%s  中文:%s%n",
                    orderStatus.ordinal(), orderStatus.name(), orderStatus.getLabel());
        }

        System.out.println("\n==== switch 枚举分支 ====");
        switch (status) {
            case PENDING -> System.out.println("等待用户完成付款");
            case PAID -> System.out.println("已支付，准备打包发货");
            case SHIPPED -> System.out.println("商品正在运输途中");
            case COMPLETED -> System.out.println("订单交易完成");
            case CANCELLED -> System.out.println("订单已取消");
        }
    }

    public static void timeDemo(){
        LocalDate today = LocalDate.now();
        LocalDate minused = today.minusDays(3);
        LocalDate plussed = today.plusDays(7);

        System.out.println(today);
        System.out.println(minused);
        System.out.println(plussed);

        long diffDay = ChronoUnit.DAYS.between(minused, today);
        System.out.println("相隔天数：" + diffDay);

        LocalDateTime createTime = LocalDateTime.now().minusDays(3);
        System.out.println(createTime);
        long createDays = ChronoUnit.DAYS.between(createTime.toLocalDate(), LocalDate.now());
        System.out.println("订单创建于 " + createDays + " 天前");

        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        String timeStr = createTime.format(dateTimeFormatter);
        System.out.println("格式化订单创建时间：" + timeStr);

        String dateText = "2026-12-21";
        LocalDate parse = LocalDate.parse(dateText);
        System.out.println("字符串解析日期：" + parse);
    }
}
