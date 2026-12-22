package Method;

import java.util.Random;

public class MethodDemo2 {
    public static void main(String[] args) {
        //获取10个1-100的随机数存入数组中，保证数组元素不重复
        //创建数组
        int[] arr = new int[10];

        //生成随机数
        Random r = new Random();
        for (int i = 0; i < arr.length; ) {
            int num = r.nextInt(100) + 1;
            //判断
            boolean flag = contains(num, arr);

            if (!flag) {
                arr[i] = num;
                i++;//只有生成一个符合要求的数，i才++，否则i不变，继续循环，防止默认值覆盖
            }
        }
        //遍历
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    //定义一个方法，判断num是否在arr数组中
    public static boolean contains(int num, int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == num) {
                return true;
            }
        }
        //遍历数组，没有找到num
        return false;
    }
}
