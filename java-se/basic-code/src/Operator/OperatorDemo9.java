package Operator;

import java.util.Scanner;

public class OperatorDemo9 {
    public static void main(String[] args) {
        //键盘录入一个3位数，判断是否能被3整除
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入一个3位数：");
        int num = sc.nextInt();

        //拆分
        int bai = num / 100;
        int shi = num / 10 % 10;
        int ge = num % 10;

        //求和
        int sum = bai + shi + ge;

        //判断是否能被3整除
        boolean result = sum % 3 == 0;
        System.out.println("是否能被3整除？" + result);
    }
}
