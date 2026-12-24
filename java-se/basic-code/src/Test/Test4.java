package Test;

import java.util.Random;

public class Test4 {
    public static void main(String[] args) {
        /*  学校选举学生会主席，有5个候选人全校1000名同学参与投票(每人一票，可以弃权，或者选1-5号)。
            投票使用Random模拟。0:弃权，1~5:给对应的候选人投票
            要求1:
                统计每个候选人的得票数和得票率，找出得票最多的候选人?
            要求2:
                统计弃票数和弃票率是多少?*/
        //定义一个数组来存储每个候选人的得票数
        int[] arr = new int[6]; // 0:弃权，1~5:给对应的候选人投票

        //循环1000次，模拟投票
        for (int i = 0; i < 1000; i++) {
            //随机生成一个0~5的整数，表示投票结果
            Random random = new Random();
            int vote = random.nextInt(0, 6);
            arr[vote]++;
        }

        //输出每个候选人的得票数和得票率
        for (int i = 1; i < arr.length; i++) {
            System.out.println("候选人" + i + "的得票数是:" + arr[i] + "，得票率是:" + (arr[i] / 10.0) + "%");
        }

        //找出得票最多的候选人
        int maxVotes = 0;
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > maxVotes) {
                maxVotes = arr[i];
            }
        }
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] == maxVotes) {
                System.out.println("得票最多的候选人是候选人" + i + "，得票数是:" + maxVotes + "，得票率是:" + (maxVotes / 10.0) + "%");
            }
        }

        //输出弃票数和弃票率
        System.out.println("弃票数是:" + arr[0] + "，弃票率是:" + (arr[0] / 10.0) + "%");
    }
}
