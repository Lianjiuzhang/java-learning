package LoopLoop;

public class Test4 {
    public static void main(String[] args) {
        //打印平行四边形
        //外循环：控制行数
        for (int i = 1; i <= 3; i++) {
            //内循环
            for (int j = i; j <= 2; j++) {
                System.out.print(" ");
            }

            for (int j = 1; j <= 6; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
