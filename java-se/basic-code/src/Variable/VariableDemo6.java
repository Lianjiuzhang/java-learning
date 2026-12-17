package Variable;

//确定Scanner的位置
import com.sun.source.util.SourcePositions;

import java.sql.SQLOutput;
import java.util.Scanner;

public class VariableDemo6 {
    public static void main(String[] args) {
        //创建Scanner对象
        Scanner sc = new Scanner(System.in);

        //接收键盘录入的整数
        int num = sc.nextInt();
        System.out.println("num = " + num);

        //接收键盘录入的双精度小数
        double d = sc.nextDouble();
        System.out.println("d = " + d);

        //接收键盘录入的文本
        String str = sc.next();
        System.out.println("str = " + str);
    }
}
