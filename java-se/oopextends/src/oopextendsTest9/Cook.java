package oopextendsTest9;

public class Cook extends Employee{
    //无特有属性
    //构造方法
    public Cook() {
    }
    public Cook(String id, String name, double salary) {
        super(id, name, salary);
    }
    //行为
    @Override
    public void work() {
        System.out.println(getName() + "正在炒菜");
    }
}
