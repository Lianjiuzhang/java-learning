package finalTest;

public class FinalTest1 {
    public static void main(String[] args) {
        //定义一个常量
        final int NUM = 10;
        //使用常量
        System.out.println(NUM + 100);

        //NUM = 20; //错误：常量不能被修改

        //定义一个引用数据类型的变量
        /*final Student s = new Student("张三", 18);
        s.setName("李四");
        s.setAge(19);
        System.out.println(s.getName() + " " + s.getAge());*/

        final Student s = new Student();
        /*s.name = "李四"; //错误：final变量不能被修改
        s.age = 19; //错误：final变量不能被修改*/
        System.out.println(s.name + " " + s.age);
    }
}
