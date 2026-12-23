package Test;

import java.util.Random;

public class Test2 {
    public static void main(String[] args) {
        /*给你两个整数M和N，M表示红包的总额，N表示红包的个数现在有N个人来抽红包，每个人都是随机的，打印每个人领的红包金额
        *注1:每个人最少1分钱
        *注2:每个人领完红包之后，至少预留1*N分钱
        *注3:最后一个人是拿剩余的总额*/
        //定义红包总额
        int M = 20000;//分
        //定义红包个数
        int N = 5;

        //判断红包金额要足够
        if (M < N) {
            System.out.println("红包金额不足");
        }else {
            //利用循环抽取红包
            Random random = new Random();
            for (int i = 1; i <= N - 1; i++) {
                int money = random.nextInt(M - (N - i)) + 1;
                //减去已经抽取的红包金额
                M -= money;

                System.out.println("第" + i + "个人抽到的红包金额是：" + money + "分");
            }
            System.out.println("第" + N + "个人抽到的红包金额是：" + M + "分");
        }
    }
}
