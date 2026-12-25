package oopTest6;

public class Test {
    public static void main(String[] args) {
        Worker w1 = new Worker();
        w1.name = "张三";
        w1.age = 20;
        w1.sex = "男";
        w1.year = 2;
        System.out.println(w1.name);
        System.out.println(w1.age);
        System.out.println(w1.sex);
        System.out.println(w1.year);
        w1.work();
    }
}
