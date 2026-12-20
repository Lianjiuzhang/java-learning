package ControllerLoop;

public class BreakDemo1 {
    public static void main(String[] args) {
        //break关键字
        for (int i = 0; i < 100; i++) {
            if(i == 15){
                break;//终止循环
            }
            System.out.println(i);
        }
    }
}
