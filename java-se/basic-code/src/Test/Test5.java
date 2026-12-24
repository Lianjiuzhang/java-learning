package Test;

public class Test5 {
    public static void main(String[] args) {
        /*  接雨水：
            给定n个非负整数表示每个宽度为1的柱子的高度图，计算按此排列的柱子，下雨之后能接多少雨水输入:
            height = [0,1,0,2,1,0,1,3,2,1,2,1]
            输出:6
            解释:下面是由数组[0,1,0,2,1,0,1,3,2,1,2,1]表示的高度图，在这种情况下，可以接6个单位的雨水(蓝色部分表示雨水)*/
        //定义一个数组来存储每个宽度为1的柱子的高度
        int[] arr = {0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1};

        //从左到右遍历数组，记录雨水+柱子的面积总和
        //定义数组记录从左到右的数据
        int[] leftMax = new int[arr.length];
        //定义第三方变量记录最大值
        int leftMaxValue = arr[0];
        //遍历数组，记录每个位置左边的最大值
        for (int i = 0; i < arr.length; i++) {
            //判断
            if (leftMaxValue > arr[i]) {
                leftMax[i] = leftMaxValue;
            } else {
                leftMax[i] = arr[i];
                leftMaxValue = arr[i];
            }
        }

        //从右到左遍历数组，记录雨水+柱子的面积总和
        //定义数组记录从右到左的数据
        int[] rightMax = new int[arr.length];
        //定义第三方变量记录最大值
        int rightMaxValue = arr[arr.length - 1];
        //遍历数组，记录每个位置右边的最大值
        for (int i = arr.length - 1; i >= 0; i--) {
            //判断
            if (rightMaxValue > arr[i]) {
                rightMax[i] = rightMaxValue;
            } else {
                rightMax[i] = arr[i];
                rightMaxValue = arr[i];
            }
        }

        //取交集
        int[] result = new int[arr.length];
        for (int i = 0; i < arr.length; i++) {
            if (leftMax[i] < rightMax[i]) {
                result[i] = leftMax[i];
            } else {
                result[i] = rightMax[i];
            }
        }

        //求和
        int sum = 0;
        for (int i = 0; i < result.length; i++) {
            sum += result[i];
        }

        //去掉柱子的面积
        for (int i = 0; i < arr.length; i++) {
            sum -= arr[i];
        }
        System.out.println(sum);
    }
}
