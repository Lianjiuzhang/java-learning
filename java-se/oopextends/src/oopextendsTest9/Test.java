package oopextendsTest9;

public class Test {
    public static void main(String[] args) {
        /*  1.经理
            成员变量:工号，姓名，工资，管理奖金
            成员方法:工作(管理其他人)，吃饭(吃米饭)
            2.厨师
            成员变量:工号，姓名，工资
            成员方法:工作(炒菜)，吃饭(吃米饭)*/
        Manager manager = new Manager("001", "张三", 10000, 1000);
        System.out.println(manager.getId() + "," + manager.getName() + "," + manager.getSalary() + "," + manager.getBonus());
        manager.work();
        manager.eat();

        Cook cook = new Cook("002", "李四", 6000);
        System.out.println(cook.getId() + "," + cook.getName() + "," + cook.getSalary());
        cook.work();
        cook.eat();
    }
}
