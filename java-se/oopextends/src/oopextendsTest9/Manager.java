package oopextendsTest9;

public class Manager extends Employee{
    //特有属性
    private double bonus;
    //构造方法
    public Manager() {
    }
    public Manager(String id, String name, double salary, double bonus) {
        super(id, name, salary);
        this.bonus = bonus;
    }
    //set/get
    public void setBonus(double bonus) {
        this.bonus = bonus;
    }
    public double getBonus() {
        return bonus;
    }
    //行为
    @Override
    public void work() {
        System.out.println(getName() + "正在管理");
    }
}
