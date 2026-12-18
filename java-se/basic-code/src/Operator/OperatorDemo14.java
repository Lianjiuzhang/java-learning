package Operator;

public class OperatorDemo14 {
    public static void main(String[] args) {
        //定义两个变量记录整数
        int a = 10;
        int b = 20;

        //利用三元运算符，求两个整数中的较大值
        int max = a > b ? a : b;
        System.out.println("max:" + max);
    }
}
