package enumTest;

public enum OrderState {
    //枚举这个类的所有对象
    PAYMENT_PENDING("待支付"),
    PROCESSING("处理中"),
    SHIPPED("己发货"),
    OUT_FOR_DELIVERY("配送中"),
    DELIVERED("己送达"),
    CANCELLED("已取消");

    private String name;

    private OrderState(String name) {
        System.out.println("看看我执行了吗？" + name);
        this.name = name;
    }

    public String getName() {
        return name;
    }
}
