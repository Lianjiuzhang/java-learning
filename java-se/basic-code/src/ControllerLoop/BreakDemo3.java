package ControllerLoop;

import java.util.Scanner;

public class BreakDemo3 {
    public static void main(String[] args) {
        //找质数
        //键盘录入一个大于等于2的整数
        Scanner sc = new Scanner(System.in);

        int num = 0;
        while (true) {
            System.out.println("请输入一个大于等于2的整数：");
            num = sc.nextInt();
            if (num >= 2) break;
            else System.out.println("输入的数字不符合要求，请重新输入！");
        }

        //判断这个数字是否是质数
        int count = 0;
        /*for(int i=2;i<=num-1;i++){
            if(num%i==0){
                count++;//统计因子的个数
                //只要找到一个因子，count就加1，然后break
                break;
            }
        }*/

        for (int i = 2; i <= Math.sqrt(num); i++) {
            if (num % i == 0) {
                count++;//统计因子的个数
                //只要找到一个因子，count就加1，然后break
                break;
            }
        }

        //判断count
        if (count == 0) {
            System.out.println(num + "是质数");
        } else {
            System.out.println(num + "不是质数");
        }
    }
}
