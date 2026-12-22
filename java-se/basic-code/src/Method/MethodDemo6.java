package Method;

public class MethodDemo6 {
    public static void main(String[] args) {
        int a = 10;
        int b = 20;
        System.out.println(getSum(a, b));
        //方法的重载一般不会写成顺序不同的方式
    }

    public static int getSum(int a, int b) {
        return a + b;
    }

    public static double getSum(int a, double b) {
        return a + b;
    }

    public static double getSum(double a, int b) {
        return a + b;
    }

    public static double getSum(double a, double b) {
        return a + b;
    }
}
