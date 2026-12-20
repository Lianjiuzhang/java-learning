package If;

public class IfDemo5 {
    public static void main(String[] args) {
        //定义一个小数表示考试成绩
        double score = 59.9;

        //判断成绩是否合理
        if (score < 0 || score > 100) {
            System.out.println("成绩不合理");
        }else {
            //判断成绩是否及格
            if (score >= 60) {
                System.out.println("成绩及格");
            } else {
                System.out.println("成绩不及格");
            }
        }
    }
}
