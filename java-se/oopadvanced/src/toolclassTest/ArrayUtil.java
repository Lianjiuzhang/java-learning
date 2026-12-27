package toolclassTest;

public class ArrayUtil {
    //私有化构造方法，防止外部实例化
    private ArrayUtil() {
    }

    //定义一个方法，用于遍历数组
    public static String printArr(int[] arr) {
        /*System.out.print("[");
        for (int i = 0; i < arr.length; i++) {
            if (i == arr.length - 1)
                System.out.println(arr[i] + "]");
            else
                System.out.print(arr[i] + ",");
        }*/

        String result = "[";
        for (int i = 0; i < arr.length; i++) {
            if (i == arr.length - 1) {
                result += arr[i] + "]";
            } else {
                result += arr[i] + ",";
            }
        }
        return result;
    }

    //定义一个方法，用于计算数组的平均值
    public static double getAverage(int[] arr) {
        //求和
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
        }
        return sum * 1.0 / arr.length;
    }
}
