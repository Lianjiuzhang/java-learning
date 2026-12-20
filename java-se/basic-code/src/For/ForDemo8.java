package For;

import java.util.Scanner;

public class ForDemo8 {
    public static void main(String[] args) {
        int sum = 0;

        //键盘录入一个正整数
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入一个正整数：");
        int n = sc.nextInt();

        //循环求和，奇数加，偶数减
        for(int i=1;i<=n;i++){
            if(i%2==1){
                //奇数
                sum += i;
            }else{
                //偶数
                sum -= i;
            }
        }
        System.out.println("结果是：" + sum);
    }
}
