package LoopLoop;

public class Test5 {
    public static void main(String[] args) {
        //把图形分割为三角形和长方形
        for (int i = 1; i <= 3; i++) {
            for (int j = i; j <= 2; j++) {
                System.out.print(" ");
            }

            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }

            for (int j = 1; j <= 2; j++) {
                System.out.print("*");
            }

            for (int j = i; j <= 3; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
