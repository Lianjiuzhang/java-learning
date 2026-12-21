package Array;

public class Test6 {
    public static void main(String[] args) {
        //两数之和
        //给定一个整数数组 nums 和一个目标值 target，请你在该数组中找出和为目标值的那 两个 整数，并返回他们的数组下标。
        int[] nums = {20, 7, 11, 15, 2, 7};
        int target = 9;

        //外循环：取第一个数
        for (int i = 0; i < nums.length - 1; i++) {
            //内循环：取第二个数
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] + nums[j] == target) {
                    System.out.println(i + "," + j);
                }
            }
        }
        System.out.println("没有找到符合要求的索引");
    }
}
