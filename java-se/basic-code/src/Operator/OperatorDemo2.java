package Operator;

import java.util.Scanner;

public class OperatorDemo2 {
    public static void main(String[] args) {
        //录入一个三位数
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入一个三位数：");
        int num = sc.nextInt();
        System.out.println("num = " + num);

        //拆分
        //个位
        int ge = num % 10;
        System.out.println("个位是：" + ge);

        //十位
        int shi = num / 10 % 10;
        System.out.println("十位是：" + shi);

        //百位
        int bai = num / 100;
        System.out.println("百位是：" + bai);
    }
}
