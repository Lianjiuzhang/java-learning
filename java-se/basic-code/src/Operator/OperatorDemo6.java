package Operator;

public class OperatorDemo6 {
    public static void main(String[] args) {
        //实现字母的大小写转换，将大写转换为小写
        char ch = 'A';
        //65 + 32 = 97
        char result = (char)(ch + 32);
        System.out.println("result = " + result);
    }
}
