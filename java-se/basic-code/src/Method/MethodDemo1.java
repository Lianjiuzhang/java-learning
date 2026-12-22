package Method;

public class MethodDemo1 {
    public static void main(String[] args) {
        //定义一个方法，求两个数的和
        int sum = getSum(10, 20);
        System.out.println(sum);
    }

    //定义一个方法，求两个数的和
    public static int getSum(int a, int b) {
        return a + b;
    }
}