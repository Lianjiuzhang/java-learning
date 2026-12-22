package Method;

public class MethodDemo4 {
    public static void main(String[] args) {
        printMulTable();
    }

    //定义一个方法打印九九乘法表
    public static void printMulTable() {
        for (int i = 1; i <= 9; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(j + "*" + i + "=" + (i * j) + "\t");
            }
            System.out.println();
        }
    }
}
