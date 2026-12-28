package oopextendsTest8;

public class BachelorStudent extends Student {
    //私有化成员变量，没有独有的属性
    //构造方法
    public BachelorStudent() {
    }
    public BachelorStudent(String name, int age, String grade) {
        super(name, age, grade);
    }

    @Override
    public void study() {
        System.out.println("BachelorStudent study");
    }
}
