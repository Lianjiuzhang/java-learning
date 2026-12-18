package If;

public class IfDemo1 {
    public static void main(String[] args) {
        //定义一个变量表示人的体温
        double temperature = 39;

        //对体温进行判断
        if (temperature >= 37.4) {
            System.out.println("语音警报，当前体温已经超过37.4度");
        }
        else {
            System.out.println("当前体温正常");
        }
    }
}
