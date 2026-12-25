package oopTest8;

public class Test {
    public static void main(String[] args) {
        //创建对象
        Student student = new Student();
        student.setName("张三");
        student.setAge(18);
        student.setSex("男");
        student.setHeight(183);
        student.setWeight(65);

        //大一
        System.out.println(student.getName() + "," + student.getAge() + "," + student.getSex() + "," + student.getHeight() + "," + student.getWeight());
        student.study();

        //大二期间张三体重增加了10kg
        student.setWeight(student.getWeight() + 10);
        student.setAge(student.getAge() + 1);
        System.out.println(student.getName() + "," + student.getAge() + "," + student.getSex() + "," + student.getHeight() + "," + student.getWeight());

        //大三期间身高增加了2cm，体重减少3kg
        int newHeight = student.getHeight() + 2;
        int newWeight2 = student.getWeight() - 3;
        int newAge = student.getAge() + 1;
        student.setHeight(newHeight);
        student.setWeight(newWeight2);
        student.setAge(newAge);
        System.out.println(student.getName() + "," + student.getAge() + "," + student.getSex() + "," + student.getHeight() + "," + student.getWeight());

        //大四
        student.setAge(student.getAge() + 1);
        System.out.println(student.getName() + "," + student.getAge() + "," + student.getSex() + "," + student.getHeight() + "," + student.getWeight());
    }
}
