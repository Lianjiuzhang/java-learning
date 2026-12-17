package Variable;

public class VariableDemo5 {
    public static void main(String[] args) {
       //定义变量记录我的体重
       double weight = 70.5;

       //定义变量记录我的身高
       double height = 1.80;

       //计算我的BMI
       double bmi = weight / (height * height);
       System.out.println("我的BMI是：" + bmi);

       //计算出我当前身高，在中国BMI标准下，BMI在18.5-23.9之间为正常，体重最多是多少千克
        double maxWeight = 23.9 * (height * height);
        System.out.println("我的最大体重是：" + maxWeight);
    }
}
