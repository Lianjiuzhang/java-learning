package Method;

import java.util.Scanner;

public class Test1 {
    public static void main(String[] args) {
        /*  跳水比赛有五个评委打分，分数在0~100之间。最终得分会去掉一个最高分，去掉一个最低分，
            剩余的分数再求平均数，该平均数为选手最终得分。
            要求1:利用键盘录入5个整数存入数组当中，如果分数超出范围需要重新录入
            要求2:定义方法分别求数组的最大值和最小值
            要求3:计算五名评委的总分
            要求4:总分-最大值-最小值，求选手最终平均分*/
        // 1. 创建数组
        Scanner scanner = new Scanner(System.in);
        int[] scores = new int[5];
        // 2. 键盘录入5个整数存入数组当中，如果分数超出范围需要重新录入
        for (int i = 0; i < scores.length; i++) {
            //键盘录入五个整数
            System.out.println("请输入第" + (i + 1) + "个评委的分数：");
            int score = scanner.nextInt();
            //判断分数是否在0~100之间，如果不在则重新录入
            while (score < 0 || score > 100) {
                System.out.println("输入的分数超出范围，请重新输入：");
                score = scanner.nextInt();
            }
            scores[i] = score;
        }
        //3.计算五名评委的总分
        int sum = 0;
        for (int i = 0; i < scores.length; i++) {
            sum += scores[i];
        }
        System.out.println("总分是：" + sum);
        int max = getMax(scores);
        int min = getMin(scores);
        System.out.println("最高分是：" + max + "，最低分是：" + min);
        System.out.println("选手最终平均分是：" + (sum - max - min) / 3);
    }

    //4.定义方法分别求数组的最大值和最小值
    public static int getMax(int[] arr) {
        int max = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        return max;
    }

    public static int getMin(int[] arr) {
        int min = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < min) {
                min = arr[i];
            }
        }
        return min;
    }
}
