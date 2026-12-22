package Method;

import java.util.Scanner;

public class Test2 {
    public static void main(String[] args) {
        /*  班主任需要统计10名学生的数学成绩(0-100分)，
            计算及格率，平均分，并找出最高分。
            要求1:键盘录入10名学生的成绩，存入数组。超出范围，提示“成绩无效，请重新输入”
            要求2:定义方法，求及格人数，根据及格人数，求及格率。
            要求3:定义方法求总分，根据总分求平均分
            要求4:定义方法求最大值。*/
        // 1. 创建数组
        Scanner scanner = new Scanner(System.in);
        int[] scores = new int[10];
        // 2. 键盘录入10名学生的成绩，存入数组。超出范围，提示“成绩无效，请重新输入”
        for (int i = 0; i < scores.length; ) {
            System.out.println("请输入第" + (i + 1) + "名学生的成绩：");
            int score = scanner.nextInt();
            if (score < 0 || score > 100) {
                System.out.println("成绩无效，请重新输入");
            } else {
                scores[i] = score;
                i++;
            }
        }
        System.out.println("及格人数为：" + getPassCount(scores));
        System.out.println("及格率为：" + (double) getPassCount(scores) / scores.length);
        System.out.println("总分为：" + getTotalScore(scores));
        System.out.println("平均分为：" + (double) getTotalScore(scores) / scores.length);
        System.out.println("最高分为：" + getMaxScore(scores));
    }

    //定义方法，求及格人数，根据及格人数，求及格率。
    public static int getPassCount(int[] scores) {
        int passCount = 0;
        for (int i = 0; i < scores.length; i++) {
            if (scores[i] >= 60) {
                passCount++;
            }
        }
        return passCount;
    }

    //定义方法求总分，根据总分求平均分
    public static int getTotalScore(int[] scores) {
        int totalScore = 0;
        for (int i = 0; i < scores.length; i++) {
            totalScore += scores[i];
        }
        return totalScore;
    }

    //要求4:定义方法求最大值。
    public static int getMaxScore(int[] scores) {
        int maxScore = scores[0];
        for (int i = 1; i < scores.length; i++) {
            if (scores[i] > maxScore) {
                maxScore = scores[i];
            }
        }
        return maxScore;
    }
}
