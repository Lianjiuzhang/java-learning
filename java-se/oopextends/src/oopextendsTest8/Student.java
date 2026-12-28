package oopextendsTest8;

public class Student extends Person {
    //属性
    private String grade;

    //行为
    public void study() {
        System.out.println("学习");
    }

    //构造方法
    public Student() {
    }

    public Student(String name, int age, String grade) {
        super(name, age);
        this.grade = grade;
    }

    //set/get
    public void setGrade(String grade) {
        this.grade = grade;
    }
    public String getGrade() {
        return grade;
    }
}