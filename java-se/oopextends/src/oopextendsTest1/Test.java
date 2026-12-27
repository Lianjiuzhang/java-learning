package oopextendsTest1;

public class Test {
    public static void main(String[] args) {
        Student student = new Student();
        student.name = "张三";
        student.age = 18;
        student.grade = "高三";
        System.out.println(student.name + " " + student.age + " " + student.grade);

        student.eat();
        student.study();

        Teacher teacher = new Teacher();
        teacher.name = "李四";
        teacher.age = 30;
        teacher.subject = "数学";
        System.out.println(teacher.name + " " + teacher.age + " " + teacher.subject);

        teacher.eat();
        teacher.teach();
    }
}
