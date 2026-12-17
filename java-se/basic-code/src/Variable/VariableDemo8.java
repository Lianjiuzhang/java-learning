package Variable;

import java.util.Scanner;

public class VariableDemo8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //键盘录入体重 70.5KG
        System.out.println("请输入体重：");
        double weight = sc.nextDouble();
        System.out.println("weight = " + weight);

        //键盘录入身高 1.80m
        System.out.println("请输入身高：");
        double height = sc.nextDouble();
        System.out.println("height = " + height);

        //计算BMI
        double bmi = weight / (height * height);
        System.out.println("bmi = " + bmi);
    }
}
