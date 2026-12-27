package enumTest;

public class EnumTest1 {
    public static void main(String[] args) {
        /*  电商项目中，订单的状态只有以下6种，请编写代码实现。
            待支付  PAYMENT_PENDING
            处理中  PROCESSING
            己发货  SHIPPED
            配送中  OUT_FOR DELIVERY
            己送达  DELIVERED
            已取消  CANCELLED

            javabean-->枚举*/
        //获取枚举对象
        OrderState o1 = OrderState.PAYMENT_PENDING;
        System.out.println(o1.getName());

        //匹配
        switch (o1) {
            case PAYMENT_PENDING:
                System.out.println("待支付状态");
                break;
            case PROCESSING:
                System.out.println("处理中状态");
                break;
            case SHIPPED:
                System.out.println("己发货状态");
                break;
            case OUT_FOR_DELIVERY:
                System.out.println("配送中状态");
                break;
            case DELIVERED:
                System.out.println("己送达状态");
                break;
            case CANCELLED:
                System.out.println("已取消状态");
                break;
        }
    }
}
