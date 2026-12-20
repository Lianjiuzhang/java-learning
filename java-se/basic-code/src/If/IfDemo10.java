package If;

import java.util.Scanner;

public class IfDemo10 {
    public static void main(String[] args) {
        //键盘录入变量x,y
        Scanner scanner = new Scanner(System.in);
        System.out.print("请输入变量x：");
        double x = scanner.nextInt();
        System.out.print("请输入变量y：");
        double y = scanner.nextInt();

        //判断点所在区域
        if (x > 0 && y > 0) {
            System.out.println("点在第一象限");
        } else if (x < 0 && y > 0) {
            System.out.println("点在第二象限");
        } else if (x < 0 && y < 0) {
            System.out.println("点在第三象限");
        } else if (x > 0 && y < 0) {
            System.out.println("点在第四象限");
        } else if (x == 0 && y != 0) {
            System.out.println("点在x轴上");
        } else if (x != 0 && y == 0) {
            System.out.println("点在y轴上");
        } else {
            System.out.println("点在原点");
        }
    }
}
