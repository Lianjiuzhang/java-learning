package Switch;

import java.util.Scanner;

public class SwitchDemo4 {
    public static void main(String[] args) {
        //键盘录入月份
        Scanner scanner = new Scanner(System.in);
        System.out.print("请输入月份：");
        int month = scanner.nextInt();

        //根据月份输出季节
        switch (month) {
            case 1:
            case 2:
            case 12:
                System.out.println(" winter ");
            case 3:
            case 4:
            case 5:
                System.out.println(" spring ");
                break;
            case 6:
            case 7:
            case 8:
                System.out.println(" summer ");
                break;
            case 9:
            case 10:
            case 11:
                System.out.println(" autumn ");
                break;

            default:
                System.out.println("输入的月份不合法");
                break;
        }
    }
}
