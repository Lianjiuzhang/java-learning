package oopextendsTest2;

public class Test {
    public static void main(String[] args) {
        /*  现在有三个电子设备，请设计他们的继承结构
            安卓手机:
                属性:品牌，价格
                行为:打电话，发短信，nfc功能
            苹果手机:
                属性:品牌，价格
                行为:打电话，发短信
            笔记本电脑:
                属性:品牌，价格
                行为:编程*/
        //创建对象
        Android android = new Android();
        android.brand = "华为";
        android.price = 9999;
        System.out.println("品牌:" + android.brand + ",价格:" + android.price);
        android.call();
        android.sendMessage();
        android.nfc();

        Iphone applePhone = new Iphone();
        applePhone.brand = "苹果";
        applePhone.price = 8999;
        System.out.println("品牌:" + applePhone.brand + ",价格:" + applePhone.price);
        applePhone.call();
        applePhone.sendMessage();

        Laptop laptop = new Laptop();
        laptop.brand = "戴尔";
        laptop.price = 6999;
        System.out.println("品牌:" + laptop.brand + ",价格:" + laptop.price);
        laptop.coding();
    }
}