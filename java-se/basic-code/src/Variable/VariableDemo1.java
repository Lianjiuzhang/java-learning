package Variable;

public class VariableDemo1 {
    public static void main(String[] args) {
        //定义一个变量记录微信的余额
        double a = 0;

        //定义一个变量记录支付宝的余额
        double b = 10;

        //定义一个变量记录银行卡的余额
        double c = 20;

        //输出现在总共有多少钱？
        System.out.println("现在总共有多少钱？" + (a + b + c));

        //微信收了10元红包
        a = a + 10;
        System.out.println("微信收了10元红包，现在微信余额为：" + a);

        //微信又发了2元红包
        a = a + 2;
        System.out.println("微信又发了2元红包，现在微信余额为：" + a);
    }
}
