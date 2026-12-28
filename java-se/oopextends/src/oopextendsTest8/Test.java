package oopextendsTest8;

public class Test {
    public static void main(String[] args) {
        //创建本科对象
        BachelorStudent bachelorStudent = new BachelorStudent("小诗诗", 18, "大一");
        System.out.println(bachelorStudent.getName() + " " + bachelorStudent.getAge() + " " + bachelorStudent.getGrade());
        bachelorStudent.study();
        bachelorStudent.eat();
        bachelorStudent.sleep();
        //创建硕士对象
        MasterStudent masterStudent = new MasterStudent("小明", 20, "硕士");
        System.out.println(masterStudent.getName() + " " + masterStudent.getAge() + " " + masterStudent.getGrade());
        masterStudent.study();
        masterStudent.eat();
        masterStudent.sleep();
        //创建专业课老师对象
        MajorTeacher majorTeacher = new MajorTeacher("张三", 30, "Java");
        System.out.println(majorTeacher.getName() + " " + majorTeacher.getAge() + " " + majorTeacher.getSubject());
        majorTeacher.teach();
        majorTeacher.eat();
        majorTeacher.sleep();
        //创建通识课老师对象
        GeneralTeacher generalTeacher = new GeneralTeacher("李四", 35, "Math");
        System.out.println(generalTeacher.getName() + " " + generalTeacher.getAge() + " " + generalTeacher.getSubject());
        generalTeacher.teach();
        generalTeacher.eat();
        generalTeacher.sleep();
    }
}
