package w3;

public class WechatPay extends Payment {
    public WechatPay(String orderNo, double amount) {
        super(orderNo, amount);
    }

    @Override
    protected void pay() {
        System.out.println(">>> 调用微信渠道发起支付");
    }
}
