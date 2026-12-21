package Array;

public class ArrayDemo2 {
    public static void main(String[] args) {
        //静态初始化数组
        int[] arr = {10, 20, 30, 40, 50};

        //获取元素
        int num = arr[0];
        System.out.println(num);
        System.out.println(arr[0]);
        //获取索引1的元素
        System.out.println(arr[1]);

        //修改数据
        arr[0] = 100;
        System.out.println(arr[0]);
    }
}
