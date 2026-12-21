package Array;

public class Test8 {
    public static void main(String[] args) {
        //给定一个递增数组和一个目标值，在数组中找到目标值，打印目标值的索引，如果目标值不存在于数组中，打印应该插入的位置。
        //定义一个递增数组
        int[] arr = {1, 3, 5, 7, 9};
        int target = 4;

        //遍历数组
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] >= target) {
                System.out.println(i);
                return;
            }
        }

        //如果目标值比数组中所有元素都大，则应该插入数组末尾，输出数组长度
        System.out.println(arr.length);
    }
}
