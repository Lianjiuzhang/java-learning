package finalTest;

public class Circle {
    //属性
    private double radius;
    private final double PI = 3.14;

    //构造方法
    public Circle() {
    }

    public Circle(double radius) {
        this.radius = radius;
    }

    //get/set
    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }

    public double getPI() {
        return PI;
    }

    //行为
    //计算面积
    public double calculateArea() {
        return PI * radius * radius;
    }

    //计算周长
    public double calculatePerimeter() {
        return 2 * PI * radius;
    }
}
