package finalTest;

public class FinalTest2 {
    public static void main(String[] args) {
        /*  定义一个Javabean类描述圆
            属性:半径和圆周率
            行为:计算圆的面积和周长*/
        //创建Circle类的对象
        Circle circle = new Circle(1.5);
        //获取属性
        System.out.println("圆的半径是:" + circle.getRadius());
        System.out.println("圆的圆周率是:" + circle.getPI());
        //获取行为
        System.out.println("圆的面积是:" + circle.calculateArea());
        System.out.println("圆的周长是:" + circle.calculatePerimeter());
    }
}
