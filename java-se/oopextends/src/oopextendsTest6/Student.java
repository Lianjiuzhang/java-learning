package oopextendsTest6;

public class Student extends Person {
    String grade;
    //构造方法
    public Student() {
        System.out.println("子类Student的空参构造方法执行了");
    }
    public Student(String name, int age) {
        System.out.println("子类Student的带参构造方法执行了");
        this.name = name;
        this.age = age;
    }
    public Student(String name, int age, String grade) {
        //调用父类的带参构造方法
        super(name, age);
        this.grade = grade;
        System.out.println("子类Student的带参构造方法执行了");
    }
}
