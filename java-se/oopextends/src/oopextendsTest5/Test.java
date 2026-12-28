package oopextendsTest5;

public class Test {
    public static void main(String[] args) {
        //创建Phone对象
        Phone phone = new Phone();
        phone.name = "华为";
        phone.price = 9999;
        System.out.println(phone.calculateTotalPrice());

        //创建Pad对象
        Pad pad = new Pad();
        pad.name = "华为";
        pad.price = 3999;
        System.out.println(pad.calculateTotalPrice());

        //创建Laptop对象
        Laptop laptop = new Laptop();
        laptop.name = "联想";
        laptop.price = 10000;
        System.out.println(laptop.calculateTotalPrice());
    }
}
