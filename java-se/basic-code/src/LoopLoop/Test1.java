package LoopLoop;

public class Test1 {
    public static void main(String[] args) {
        //打印4行5列的*

        //重复执行4次
        for (int i = 1; i <= 4; i++) {
            //一行打印5个*
            for (int j = 1; j <= 5; j++) {
                System.out.print("*");
            }
            //换行
            System.out.println();
        }
    }
}
