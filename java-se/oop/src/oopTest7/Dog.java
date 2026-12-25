package oopTest7;

public class Dog {
    private String name;
    private int age;

    //name
    //value:表示将来要赋的值
    public void setName(String value) {
        //设置name的值
        name = value;
    }

    public String getName() {
        //返回name的值
        return name;
    }

    //age
    //num:表示将来要赋的值
    public void setAge(int num) {
        //设置age的值
        if (num > 0 && num < 15) {
            age = num;
        } else {
            System.out.println("年龄设置错误");
        }
    }

    public int getAge() {
        //返回age的值
        return age;
    }

    //行为：吃骨头
    public void eat() {
        System.out.println(age + "岁的" + name + "在吃骨头");
    }
}
