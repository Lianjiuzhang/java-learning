package Array;

import java.util.Random;

public class Test3 {
    public static void main(String[] args) {
        //打乱数组中的数据
        //创建数组
        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};

        Random r = new Random();

        //遍历数组
        for (int i = 0; i < arr.length; i++) {
            //获取一个随机的索引
            int randomIndex = r.nextInt(arr.length);
            //交换arr[i]和arr[randomIndex]位置的数据
            int temp = arr[i];
            arr[i] = arr[randomIndex];
            arr[randomIndex] = temp;
        }

        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
