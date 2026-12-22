package Method;

public class MethodDemo5 {
    public static void main(String[] args) {
        //给定两个长方形，判断哪个长方形的面积更大？
        int length1 = 10;
        int width1 = 20;
        int length2 = 15;
        int width2 = 25;
        int area1 = getArea(length1, width1);
        int area2 = getArea(length2, width2);

        if (area1 > area2) {
            System.out.println("长方形1的面积更大");
        } else if (area1 < area2) {
            System.out.println("长方形2的面积更大");
        } else {
            System.out.println("两个长方形的面积相等");
        }
    }

    //
    public static int getArea(int length, int width) {
        return length * width;
    }
}
