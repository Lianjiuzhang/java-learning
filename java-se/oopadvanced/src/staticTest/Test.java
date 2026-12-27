package staticTest;

public class Test {
    public static void main(String[] args) {
        /*  学生有如下属性:姓名，年龄，老师
            一个班级中，所有学生都是共享同一个老师
            第一名学生:小诗诗，19岁
            第二名学生:小丹丹，20岁
            最初都是小雯老师上课，有一天小丹丹申请换老师，换成了阿玮老师
            利用static模拟上述效果*/

        // 创建第一个学生对象
        Student student1 = new Student();
        student1.name = "小诗诗";
        student1.age = 19;
        student1.teacher = "小雯老师";

        // 创建第二个学生对象
        Student student2 = new Student();
        student2.name = "小丹丹";
        student2.age = 20;
        student2.teacher = "阿玮老师";

        //打印
        System.out.println(student1.name + " " + student1.age + " " + student1.teacher);
        System.out.println(student2.name + " " + student2.age + " " + student2.teacher);
    }
}
