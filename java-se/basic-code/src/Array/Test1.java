package Array;

import java.util.Scanner;

public class Test1 {
    public static void main(String[] args) {
        //定义数组
        int[] arr = {33, 5, 22, 44, 55, 33};

        //键盘录入任意一个数据
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入一个整数：");
        int num = sc.nextInt();

        //数组当中是否存在num
        boolean flag = false;

        //比较
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == num) {
                System.out.println("索引" + i + "的元素是" + arr[i]);
                flag = true;
                break;
            }
        }

        //判断
        if (!flag) {
            System.out.println("数组当中不存在" + num);
        }
    }
}
