package Method;

import java.util.Scanner;

public class Test3 {
    public static void main(String[] args) {
        /*  作业3:计算快递邮费
            某快递公司的运费规则如下(首重1kg，超出部分按kg计算，不足1kg按1kg算):
            首重1kg:10元;
            超出1-5kg:每kg加2元;
            超出5kg以上:每kg加1.5元。
            键盘录入小数，表示用户快递的重量，计算最终的结果:
            要求1:快递重量必须大于0，否则重新输入
            要求2:不同价位的计算，单独定义一个方法*/
        //键盘录入快递重量
        Scanner scanner = new Scanner(System.in);
        System.out.println("请输入快递重量:");
        double weight = scanner.nextDouble();
        while (weight <= 0) {
            System.out.println("重量必须大于0，请重新输入:");
            weight = scanner.nextDouble();
        }
        System.out.println("快递的邮费为:" + calculateFee(weight) + "元");
    }

    //不同价位的计算，单独定义一个方法
    public static double calculateFee(double weight) {
        //强制类型转换
        int weightInt = (int) weight;
        if (weight > weightInt) {
            weightInt++;
        }
        if (weightInt <= 1) {
            return 10;
        } else if (weightInt <= 5) {
            return 10 + (weightInt - 1) * 2;
        } else {
            return 10 + 4 * 2 + (weightInt - 5) * 1.5;
        }
    }
}
