package ControllerLoop;

public class ContinueDemo1 {
    public static void main(String[] args) {
        for (int i = 1; i <= 10; i++) {
            if (i == 3) {
                continue;//结束当前循环，进入下一次循环
            }
            System.out.println(i);
        }
    }
}
