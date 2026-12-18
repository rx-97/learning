package w3;

public class Alipay extends Payment {
    public Alipay(String orderNo, double amount) {
        super(orderNo, amount);
    }

    @Override
    protected void pay() {
        System.out.println(">>> 调用支付宝渠道发起支付");
    }
}
