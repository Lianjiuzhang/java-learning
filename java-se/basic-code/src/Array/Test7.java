package Array;

public class Test7 {
    public static void main(String[] args) {
        //将两个有序数组arr1和arr2合并成一个有序数组
        //定义两个有序数组arr1和arr2
        int[] arr1 = {1, 3, 5, 7, 9};
        int[] arr2 = {2, 4, 6, 8, 10};

        int[] arr3 = new int[arr1.length + arr2.length];

        //定义三个数组的索引
        int i = 0, j = 0, k = 0;

        //当两个数组都没有遍历完时，继续循环
        while (i < arr1.length && j < arr2.length) {
            // 判断哪个数组的当前元素更小
            if (arr1[i] <= arr2[j]) {
                arr3[k] = arr1[i];
                i++;
            } else {
                arr3[k] = arr2[j];
                j++;
            }
            k++;
        }

        // 如果arr1还有剩余元素
        while (i < arr1.length) {
            arr3[k] = arr1[i];
            i++;
            k++;
        }

        // 如果arr2还有剩余元素
        while (j < arr2.length) {
            arr3[k] = arr2[j];
            j++;
            k++;
        }

        // 遍历并输出合并后的数组
        for (int m = 0; m < arr3.length; m++) {
            System.out.print(arr3[m] + " ");
        }
    }
}
