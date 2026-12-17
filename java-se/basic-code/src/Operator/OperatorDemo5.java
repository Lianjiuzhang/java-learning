package Operator;

public class OperatorDemo5 {
    public static void main(String[] args) {
        short s1 = 100;
        short s2 = 200;
        //300 :二进制 00000000 00000000 00000001 00101100
        //强制转换byte：00101100(44)
        byte result1 = (byte)(s1 + s2);
        System.out.println("result2 = " + result1);

        int result2 = s1 + s2;
        System.out.println("result2 = " + result2);//300
    }
}
