package Operator;

import java.util.Scanner;

public class OperatorDemo8 {
    public static void main(String[] args) {
        //键盘录入两个小数，分别记录我和好友的身高
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入我的身高：");
        double height1 = sc.nextDouble();
        System.out.println("请输入好友的身高：");
        double height2 = sc.nextDouble();

        //比较
        boolean isTaller = height1 > height2;
        System.out.println("我是否更高？" + isTaller);
    }
}
