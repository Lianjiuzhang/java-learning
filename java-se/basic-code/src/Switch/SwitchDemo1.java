package Switch;

import java.util.Scanner;

public class SwitchDemo1 {
    public static void main(String[] args) {
        //键盘录入星期
        Scanner scanner = new Scanner(System.in);
        System.out.print("请输入星期：");
        int week = scanner.nextInt();

        //利用switch语句完成减肥小案例
        switch (week){
            case 1:
                System.out.println("跑步");
                break;
            case 2:
                System.out.println("游泳");
                break;
            case 3:
                System.out.println("瑜伽");
                break;
            case 4:
                System.out.println("爬山");
                break;
            case 5:
                System.out.println("打篮球");
                break;
            case 6:
                System.out.println("打羽毛球");
                break;
            case 7:
                System.out.println("休息");
                break;
            default:
                System.out.println("输入的星期数不合法");
                break;
        }
    }
}
