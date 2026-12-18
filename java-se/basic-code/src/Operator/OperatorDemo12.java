package Operator;

import java.util.Scanner;

public class OperatorDemo12 {
    public static void main(String[] args) {
        //键盘录入一个四位整数，判断是否是回文数
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入一个四位整数：");
        int num = sc.nextInt();

        //拆分这个四位整数的每一位数字
        int qian = num / 1000 % 10;
        int bai = num / 100 % 10;
        int shi = num / 10 % 10;
        int ge = num % 10;
        System.out.println("qian:" + qian);
        System.out.println("bai:" + bai);
        System.out.println("shi:" + shi);
        System.out.println("ge:" + ge);

        //判断这个四位整数是否是回文数
        boolean result = qian == ge && bai == shi;
        System.out.println("是否是回文数？" + result);
    }
}
