package Operator;

import java.util.Scanner;

public class OperatorDemo13 {
    public static void main(String[] args) {
        //键盘录入一个两位整数
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入一个两位整数：");
        int num = sc.nextInt();

        //获取这个两位整数的个位数字、十位数字
        int ge = num % 10;
        int shi = num / 10 % 10;
        System.out.println("ge:" + ge);
        System.out.println("shi:" + shi);

        //判断当前数字是否是7的有缘数
        boolean result = ge == 7 || shi == 7 || num % 7 == 0;
        System.out.println("是否是7的有缘数？" + result);
    }
}
