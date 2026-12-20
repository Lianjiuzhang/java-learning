package For;

public class ForDemo7 {
    public static void main(String[] args) {
        //定义2个变量记录前两项的值
        int a = 0;
        int b = 1;
        //定义一个变量记录斐波那契数列的值
        int c = 0;

        //利用循环求第十项的数字
        for(int i=3;i<=10;i++){
            c=a+b;
            a=b;
            b=c;
        }
        System.out.println(c);
    }
}
