package oopextendsTest8;

public class Teacher extends Person {
    //属性
    private String subject;
    //行为
    public void teach() {
        System.out.println("教书");
    }

    public Teacher() {
    }

    public Teacher(String name, int age, String subject) {
        super(name, age);
        this.subject = subject;
    }

    //set/get
    public void setSubject(String subject) {
        this.subject = subject;
    }
    public String getSubject() {
        return subject;
    }
}
