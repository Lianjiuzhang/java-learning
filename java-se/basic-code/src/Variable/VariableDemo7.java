package Variable;

import java.util.Scanner;

public class VariableDemo7 {
    public static void main(String[] args) {
        // 创建Scanner对象
        Scanner sc = new Scanner(System.in);

        //接收第一个整数
        System.out.println("请输入第一个整数：");
        int num1 = sc.nextInt();
        System.out.println("num1 = " + num1);

        //接收第二个整数
        System.out.println("请输入第二个整数：");
        int num2 = sc.nextInt();
        System.out.println("num2 = " + num2);

        //求和
        int sum = num1 + num2;
        System.out.println("sum = " + sum);
    }
}
