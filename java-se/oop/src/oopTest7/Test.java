package oopTest7;

public class Test {
    public static void main(String[] args) {
        //创建对象
        Dog dog = new Dog();
        dog.setName("旺财");
        dog.setAge(2);
        System.out.println(dog.getName());
        System.out.println(dog.getAge());

        dog.eat();
    }
}
