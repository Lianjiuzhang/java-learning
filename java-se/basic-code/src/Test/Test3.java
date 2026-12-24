package Test;

public class Test3 {
    public static void main(String[] args) {
        //给定两个正序数组arr1和arr2，先合并数组，并找出合并后数组的中位数。
        //定义两个数组
        int[] arr1 = {1, 3, 5, 7, 9};
        int[] arr2 = {2, 4};

        double median = findMedianSortedArrays(arr1, arr2);
        System.out.println("The median is: " + median);
    }

    public static double findMedianSortedArrays(int[] arr1, int[] arr2) {
        //合并两个数组
        int[] arr = new int[arr1.length + arr2.length];
        //把两个数组的元素复制到新数组中
        //定义两个索引
        int i = 0, j = 0, k = 0;
        for (; k < arr.length; k++) {
            //如果arr1已经遍历完，则把arr2的元素复制到新数组中
            if (i >= arr1.length) {
                arr[k] = arr2[j];
                j++;
                continue;
            }
            //如果arr2已经遍历完，则把arr1的元素复制到新数组中
            if (j >= arr2.length) {
                arr[k] = arr1[i];
                i++;
                continue;
            }
            //比较两个数组的元素，把较小的元素复制到新数组中
            if (arr1[i] < arr2[j]) {
                arr[k] = arr1[i];
                i++;
            } else {
                arr[k] = arr2[j];
                j++;
            }
        }

        //求中位数
        if (arr.length % 2 == 0) {
            //偶数
            return (arr[arr.length / 2] + arr[arr.length / 2 - 1]) / 2.0;
        } else {
            //奇数
            return arr[arr.length / 2];
        }
    }
}
