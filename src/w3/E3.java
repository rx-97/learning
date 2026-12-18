package w3;

public class E3 {
    public static void main(String[] args) {
        demoPayment();
        demoShapes();
    }

    public static void demoPayment(){
        Payment p1 = new Alipay("ORD001", 99.5);
        Payment p2 = new WechatPay("ORD002", 199.0);

        System.out.println("------支付宝支付------");
        p1.process();

        System.out.println("------微信支付------");
        p2.process();
    }

    public static void demoShapes(){
        Shape[] shape = {
                new Circle(5),
                new Square(5),
                new Rectangle(5, 5),
        };
        for (Shape s : shape) {
            System.out.printf("面积：%.2f，周长：%.2f%n", s.area(), s.perimeter());        }
    }

}
