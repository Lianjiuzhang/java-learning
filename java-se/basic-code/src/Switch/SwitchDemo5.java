package Switch;

public class SwitchDemo5 {
    public static void main(String[] args) {
        int number = 8;
        /*switch (number) {
            case 1,2,3,4,5 -> System.out.println("一");
            case 6,7,8 -> System.out.println("二");
            case 9,10,11 -> System.out.println("三");
            default -> System.out.println("其他");
        }*/

        /*String name = switch (number) {
            case 1,2,3,4,5 -> {
                yield "一";
            }
            case 6,7,8 -> {
                yield "二";
            }
            case 9,10,11 -> {
                yield "三";
            }
            default -> {
                yield "其他";
            }
        };
        System.out.println(name);*/

        /*String name = switch (number) {
            case 1,2,3,4,5 -> "一";
            case 6,7,8 -> "二";
            case 9,10,11 -> "三";
            default -> "其他";
        };
        System.out.println(name);*/

        //利用switch模拟计算器
        int a = 10;
        int b = 20;
        String operator = "*";

        int result = switch (operator){
            case "+" -> a + b;
            case "-" -> a - b;
            case "*" -> a * b;
            case "/" -> a / b;
            default -> 0;
        };
        System.out.println(result);
    }
}
