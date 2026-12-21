package Array;

public class Test5 {
    public static void main(String[] args) {
        //去除有序数组中的重复元素
        int[] arr = {1, 1, 2, 2, 2, 2, 3, 3, 3, 3};

        //定义两个变量，一个用于遍历，一个用于记录
        int slow = 0;
        int fast = 1;

        //遍历数组
        while (fast < arr.length) {
            //判断两个指针指向的元素是否相等
            if (arr[slow] != arr[fast]) {
                slow++;
                arr[slow] = arr[fast];
            }
            fast++;
        }

        for (int i = 0; i <= slow; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
}
