package If;

import java.util.Scanner;

public class IfDemo9 {
    public static void main(String[] args) {
        //键盘录入三个小数
        Scanner scanner = new Scanner(System.in);
        System.out.print("请输入第一个小数：");
        double a = scanner.nextDouble();
        System.out.print("请输入第二个小数：");
        double b = scanner.nextDouble();
        System.out.print("请输入第三个小数：");
        double c = scanner.nextDouble();

        //判断三个数是否可以构成三角形
        if (a + b > c && a + c > b && b + c > a) {
            //判断三角形的类型
            if (a == b && b == c) {
                System.out.println("这是一个等边三角形");
            } else if (a == b || b == c || a == c) {
                System.out.println("这是一个等腰三角形");
            } else if (a * a + b * b == c * c || a * a + c * c == b * b || b * b + c * c == a * a) {
                System.out.println("这是一个直角三角形");
            } else {
                System.out.println("这是一个普通三角形");
            }
        } else {
            System.out.println("这三个数不能构成三角形");
        }
    }
}
