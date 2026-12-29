package oopextendsTest9;

public class Employee {
    //属性
    private String id;
    private String name;
    private double salary;
    //构造方法
    public Employee() {
    }
    public Employee(String id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }
    //set/get
    public void setId(String id) {
        this.id = id;
    }
    public String getId() {
        return id;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getName() {
        return name;
    }
    public void setSalary(double salary) {
        this.salary = salary;
    }
    public double getSalary() {
        return salary;
    }
    //方法
    public void work() {
        System.out.println(getName() + "正在工作");
    }
    public void eat() {
        System.out.println(getName() + "正在吃米饭");
    }
}
