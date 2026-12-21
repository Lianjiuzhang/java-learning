package Array;

import java.util.Scanner;

public class ArrayDemo4 {
    public static void main(String[] args) {
        //动态初始化数组
        int[] arr = new int[5];

        //键盘录入
        Scanner sc = new Scanner(System.in);
        for(int i = 0; i < arr.length; i++){
            System.out.println("请输入第" + (i + 1) + "个元素：");
            arr[i] = sc.nextInt();
        }

        //遍历数组
        for(int i = 0; i < arr.length; i++){
            System.out.print(arr[i] + " ");
        }
    }
}
