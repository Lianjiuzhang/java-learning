package oopextendsTest3;

public class Zi extends Fu {
    String name = "子类";

    public void show() {
        System.out.println(this.name);//子类
        System.out.println(super.name);//父类
        System.out.println(super.address);
    }
}
