package While;

import java.util.Scanner;

public class WhileDemo5 {
    public static void main(String[] args) {
        //数位之和
        //键盘录入一个整数
        Scanner scanner = new Scanner(System.in);
        System.out.println("请输入一个整数：");
        int num = scanner.nextInt();

        //获取num的绝对值
        if (num < 0) {
            num = -num;
        }

        //定义一个变量，用于记录数位之和
        int sum = 0;

        //while循环
        while (num != 0) {
            sum += num % 10;//取当前位的数字
            num /= 10;//往前进一位
        }
        System.out.println("数位之和为：" + sum);
    }
}
