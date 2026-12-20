package While;

public class WhileDemo4 {
    public static void main(String[] args) {
        //定义一个变量记录纸张厚度
        double thickness = 0.0001;
        //定义一个变量记录折叠次数
        int count = 0;
        //while循环
        while (thickness < 8848.86) {
            thickness *= 2;
            count++;
        }
        System.out.println("折叠了" + count + "次，纸张厚度达到了" + thickness + "米");
    }
}
