package While;

public class WhileDemo3 {
    public static void main(String[] args) {
        //复利计算器
        //定义一个变量，用于记录本金
        double principal = 100000;
        //定义一个变量，用于记录年利率
        double annualInterestRate = 0.017;
        //定义一个变量，用于记录期望的金额
        double targetAmount = 200000;
        //定义一个变量，用于记录年数
        /*int year1 = 0;

        //while循环
        while (principal < targetAmount) {
            principal += principal * annualInterestRate;
            year1++;
        }
        System.out.println("需要" + year1 + "年才能达到" + targetAmount + "元");*/

        //单利
        //计算一年的利息
        double interest = principal * annualInterestRate;
        //计算达到目标金额需要的年数
        double year2 = (targetAmount - principal) / interest;
        System.out.println("需要" + year2 + "年才能达到" + targetAmount + "元");
    }
}
