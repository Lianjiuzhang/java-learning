package oopTest8;

public class Student {
    private String name;
    private int age;
    private String sex;
    private int height;
    private int weight;

    //针对每一个私有化的成员变量，写一个set和get方法
    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public int getAge() {
        return age;
    }

    public void setSex(String sex) {
        this.sex = sex;
    }

    public String getSex() {
        return sex;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public int getHeight() {
        return height;
    }

    public void setWeight(int weight) {
        this.weight = weight;
    }

    public int getWeight() {
        return weight;
    }

    //行为：学习
    public void study() {
        System.out.println(name + "正在学习");
    }
}
