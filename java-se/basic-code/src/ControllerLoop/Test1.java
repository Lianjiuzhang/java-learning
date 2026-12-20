package ControllerLoop;

import java.util.Random;
import java.util.Scanner;

public class Test1 {
    public static void main(String[] args) {
        //猜数字，1-100
        //小保底：只要三次没有猜中，提示用户猜测范围±5
        //大保底：如果用户猜了10次还没有猜中，猜中了
        Scanner sc = new Scanner(System.in);

        //随机数
        Random r = new Random();
        int num = r.nextInt(100) + 1;

        //定义两个计数器
        int count1 = 0;
        int count2 = 0;

        while (true){
            System.out.println("请输入你的猜测：");
            int guess = sc.nextInt();

            count1++;
            count2++;

            if (count2 == 10) {
                System.out.println("恭喜你，猜对了！");
            }

            if (guess > num) {
                System.out.println("太大了");
            } else if (guess < num) {
                System.out.println("太小了");
            } else {
                System.out.println("恭喜你，猜对了！");
                break;
            }

            //小保底
            if (count1 % 3 == 0) {
                System.out.println("提示：你的猜测范围在" + (num - 5) + "-" + (num + 5) + "之间");
            }
        }
        System.out.println("游戏结束！");
    }
}
