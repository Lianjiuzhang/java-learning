package Array;

public class Test2 {
    public static void main(String[] args) {
        //创建数组
        int[] arr = {33, 5, 22, 44, 55};

        //定义一个变量
        int max = arr[0];

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }

        System.out.println("最大值是：" + max);
    }
}
