package oopTest4;

public class Test {
    public static void main(String[] args) {
        //创建Teacher对象
        Teacher t1 = new Teacher();
        t1.name = "张老师";
        t1.age = 30;
        t1.sex = "女";
        System.out.println(t1.name);
        System.out.println(t1.age);
        System.out.println(t1.sex);
        //调用方法
        t1.teach();
        t1.eat();
        t1.sleep();

    }
}
