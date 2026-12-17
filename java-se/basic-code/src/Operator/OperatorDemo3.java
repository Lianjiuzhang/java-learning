package Operator;
//时间转换
public class OperatorDemo3 {
    public static void main(String[] args) {
        //定义变量记录秒数
        int seconds = 3661;

        //获取小时
        int hour = seconds / 3600;
        System.out.println("hour = " + hour);

        //获取分钟
        int minute = seconds / 60 % 60;
        System.out.println("minute = " + minute);

        //获取秒
        int second = seconds % 60;
        System.out.println("second2 = " + second);

        System.out.println(hour + "小时" + minute + "分钟" + second + "秒");
    }
}