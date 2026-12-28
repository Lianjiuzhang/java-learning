package oopextendsTest8;

public class MasterStudent extends Student {
    //私有化成员变量，没有独有的属性
    //构造方法
    public MasterStudent() {
    }
    public MasterStudent(String name, int age, String grade) {
        super(name, age, grade);
    }

    @Override
    public void study() {
        System.out.println("MasterStudent study");
    }

    @Override
    public void sleep() {
        System.out.println("MasterStudent sleep");
    }
}
