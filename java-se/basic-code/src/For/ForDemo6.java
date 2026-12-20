package For;

import java.util.Scanner;

public class ForDemo6 {
    public static void main(String[] args) {
        //键盘录入2个数字
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入第一个数字：");
        int num1 = sc.nextInt();
        System.out.println("请输入第二个数字：");
        int num2 = sc.nextInt();

        //求2个数字最大值和最小值
        int max = (num1 > num2) ? num1 : num2;
        int min = (num1 < num2) ? num1 : num2;
        System.out.println("最大值是：" + max);
        System.out.println("最小值是：" + min);

        int count = 0;
        //循环获取min-max之间的数字
        for(int i=min;i<=max;i++){
            //既能被3整除，又能被5整除
            if(i%3==0 && i%5==0){
                count++;
            }
        }
        if(count == 0){
            System.out.println("在" + min + "到" + max + "之间没有找到既能被3整除，又能被5整除的数字");
        }else{
            System.out.println("在" + min + "到" + max + "之间有" + count + "个既能被3整除，又能被5整除的数字");
        }
    }
}
