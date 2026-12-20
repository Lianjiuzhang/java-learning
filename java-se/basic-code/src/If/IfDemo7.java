package If;

public class IfDemo7 {
    public static void main(String[] args) {
        //定义一个变量记录商品价格
        double price = 1000;

        //定义一个变量记录使用优惠券之后的价格
        double discountPrice = 0;

        //计算使用优惠券之后的价格
        if (price > 0) {
            if(price <= 10) {
                discountPrice = price - 8;
            }
            else if (price <= 100) {
                discountPrice = price - 30;
            }
            else if (price <= 200) {
                discountPrice = price - 50;
            }
            else {
                discountPrice = price - 90;
            }
        } else {
            System.out.println("价格必须大于0");
        }

        //定义变量记录使用会员卡之后的价格
        double memberPrice = price * 0.8;

        //比较使用优惠券之后的价格和使用会员卡之后的价格
        if (discountPrice > memberPrice) {
            System.out.println("使用优惠券更便宜");
        } else if (discountPrice < memberPrice) {
            System.out.println("使用会员卡更便宜");
        } else {
            System.out.println("使用优惠券和使用会员卡价格一样");
        }
    }
}
