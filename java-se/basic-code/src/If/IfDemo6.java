package If;

import java.util.Scanner;

public class IfDemo6 {
        public static void main(String[] args) {
                //定义一个变量记录价格
                Scanner scanner = new Scanner(System.in);
                System.out.print("请输入价格：");
                double price = scanner.nextDouble();

                //计算两个APP优惠之后的价格
                double price1 = price * 0.9;//饱了么APP
                System.out.println("使用饱了么APP优惠之后价格为：" + price1);

                double price2 = 0;
                if(price >= 30){
                        //满30减10元
                        price2 = price - 10;
                }else {
                        price2 = price;
                }//美单APP
                System.out.println("使用美单APP优惠之后价格为：" + price2);

                //判断
                if(price1 < price2){
                        System.out.println("使用饱了么APP更便宜");
                }else if(price1 > price2){
                        System.out.println("使用美单APP更便宜");
                }else {
                        System.out.println("两个APP优惠之后价格一样");
                }
        }
}
