package oopTest1;

public class Test {
    public static void main(String[] args) {
        // 创建第一个Dog对象
        Dog dog1 = new Dog();
        // 给Dog对象的属性赋值
        dog1.name = "小白";
        dog1.age = 2;
        dog1.weight = 3.5;
        dog1.color = "白色";
        System.out.println(dog1.name);
        System.out.println(dog1.age);
        System.out.println(dog1.weight);
        System.out.println(dog1.color);

        //创建第二个Dog对象
        Dog dog2 = new Dog();
        dog2.name = "大黄";
        dog2.age = 3;
        dog2.weight = 5.5;
        dog2.color = "黄色";
        System.out.println(dog2.name);
        System.out.println(dog2.age);
        System.out.println(dog2.weight);
        System.out.println(dog2.color);
    }
}
