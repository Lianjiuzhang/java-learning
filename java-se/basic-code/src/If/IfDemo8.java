package If;

import java.util.Scanner;

public class IfDemo8 {
    public static void main(String[] args) {
        //键盘录入定义一个变量记录家庭用电量
        Scanner scanner = new java.util.Scanner(System.in);
        System.out.print("请输入家庭用电量：");
        int electricity = scanner.nextInt();


        //定义一个变量记录电费
        double electricityFee = 0;

        //根据用电量计算电费
        if(electricity >= 0){
            if(electricity <= 100){
                electricityFee = electricity * 0.5;
            }else if(electricity <= 200){
                electricityFee = (electricity - 100) * 0.8 + 50;
            }else{
                electricityFee = (electricity - 200) * 1.2 + 130;
            }
        }else{
            System.out.println("用电量不能为负数");
        }
        System.out.println("电费为：" + electricityFee);
    }
}
