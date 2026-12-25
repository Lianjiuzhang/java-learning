package oopTest5;

public class Test {
    public static void main(String[] args) {
        //创建 Cook 对象
        Cook c1 = new Cook();
        //设置属性
        c1.name = "张师傅";
        c1.age = 40;
        c1.level = 10;
        //输出属性
        System.out.println(c1.name);
        System.out.println(c1.age);
        System.out.println(c1.level);
        //调用方法
        c1.cook();
    }
}
