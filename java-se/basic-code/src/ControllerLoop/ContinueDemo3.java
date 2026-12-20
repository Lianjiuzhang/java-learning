package ControllerLoop;

import java.util.Scanner;

public class ContinueDemo3 {
    public static void main(String[] args) {
        //牛牛数数，1-n
        //键盘录入一个正整数n，1-100000
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入一个正整数n，1-100000：");
        int n = sc.nextInt();

        for(int i=1;i<=n;i++){
            //如果是4的倍数，跳过本次循环
            if(i%4==0){
                continue;
            }

            //创建临时变量temp，用于保存i的值
            int temp = i;

            //标记是否包含数字4
            boolean flag = false;

            //判断temp是否包含数字4
            while(temp>0){
                if(temp%10==4){
                    flag = true;
                    break;
                }
                temp/=10;
            }

            if(!flag){
                System.out.println(i);
            }
        }
    }
}
