package w3;

public abstract class Payment {
    protected String orderNo;
    protected double amount;

    protected Payment(String orderNo, double amount) {
        this.orderNo = orderNo;
        this.amount = amount;
    }

    // final：固定流程模板，子类不能重写整个流程
    public final void process() {
        validate();
        pay();
        printReceipt();
    }

    // 交给子类实现的抽象方法
    protected abstract void pay();

    // 通用校验逻辑
    protected void validate() {
        if(amount <= 0){
            throw new IllegalArgumentException("金额必须大于0");
        }
    }

    // 通用打印回执
    protected void printReceipt() {
        System.out.printf("订单：%s，支付金额：%.2f 元%n", orderNo, amount);
    }
}
