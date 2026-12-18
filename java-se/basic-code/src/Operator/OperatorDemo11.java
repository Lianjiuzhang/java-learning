package Operator;

import java.util.Scanner;

public class OperatorDemo11 {
    public static void main(String[] args) {
        //键盘录入一个整数
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入一个整数：");
        int num = sc.nextInt();

        //判断这个数字是否不在1-10之间
        boolean result = num < 1 || num > 10;
        System.out.println("是否不在1-10之间？" + result);
    }
}
