package Test;

import java.util.Scanner;

public class Test6 {
    public static void main(String[] args) {
        /*  彩票规则:
            前区:1~35选5个号码(唯一)
            后区:1~12选2个号码(唯一)
            跨区可重复

            中奖规则:
            一等奖:5+2
            二等奖:5+1
            三等奖:5+0/4+2
            四等奖:4+1/3+2
            五等奖:4+0/3+1/2+2
            六等奖:3+0/1+2/2+1/0+2

            1.利用Random随机,生成才彩票号码
            2.利用Scanner模拟购买彩票
            3.判断中奖*/
        //利用Random随机,生成才彩票号码
        int[] lotteryNumbers = createLotteryNumbers();
        printLotteryNumbers(lotteryNumbers);

        //利用Scanner模拟购买彩票
        int[] buyNumbers = buyLotteryNumbers();
        printLotteryNumbers(buyNumbers);

        //判断中奖
        //判断中了几个前区（红球）
        //判断中了几个后区（蓝球）
        getWinnerNumbers(lotteryNumbers, buyNumbers);
    }

    //判断arr2在arr1中出现了几次
    //arr1：彩票号码
    //arr2：购买的号码
    public static void getWinnerNumbers(int[] arr1, int[] arr2) {
        //判断前区中了几个
        int count1 = getCount(arr1, arr2, 0, 5);
        //判断后区中了几个
        int count2 = getCount(arr1, arr2, 5, 7);

        //判断中奖情况
        if (count1 == 5 && count2 == 2) {
            System.out.println("一等奖");
        } else if (count1 == 5 && count2 == 1) {
            System.out.println("二等奖");
        } else if (count1 == 5 && count2 == 0 || count1 == 4 && count2 == 2) {
            System.out.println("三等奖");
        } else if (count1 == 4 && count2 == 1 || count1 == 3 && count2 == 2) {
            System.out.println("四等奖");
        } else if (count1 == 4 && count2 == 0 || count1 == 3 && count2 == 1 || count1 == 2 && count2 == 2) {
            System.out.println("五等奖");
        } else if (count1 == 3 && count2 == 0 || count1 == 2 && count2 == 1 || count1 == 1 && count2 == 2 || count1 == 0 && count2 == 2) {
            System.out.println("六等奖");
        } else {
            System.out.println("很遗憾，没有中奖");
        }
    }

    //判断前区或者后区中了几个
    public static int getCount(int[] arr1, int[] arr2, int start, int end) {
        int count = 0;
        for (int i = start; i < end; i++) {
            boolean flag = contains(arr1, start, end, arr2[i]);
            if (flag) {
                count++;
            }
        }
        //在start和end之间中了几个号码
        return count;
    }

    //利用Scanner模拟购买彩票
    public static int[] buyLotteryNumbers() {
        //创建一个数组来存储购买的彩票号码
        int[] arr = new int[7];
        //利用Scanner输入前区号码
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < 5; ) {
            System.out.print("请输入第" + (i + 1) + "个前区号码:");
            int num = sc.nextInt();
            //范围
            if (num < 1 || num > 35) {
                System.out.println("输入的号码范围有误,请重新输入");
                continue;
            }
            //唯一
            boolean flag = contains(arr, 0, 5, num);
            if (flag) {
                System.out.println("输入的号码已存在,请重新输入");
                continue;
            }
            arr[i] = num;
            i++;
        }
        //利用Scanner输入后区号码
        for (int i = 5; i < 7; ) {
            System.out.print("请输入第" + (i - 4) + "个后区号码:");
            int num = sc.nextInt();
            //范围
            if (num < 1 || num > 12) {
                System.out.println("输入的号码范围有误,请重新输入");
                continue;
            }
            //唯一
            boolean flag = contains(arr, 5, 7, num);
            if (flag) {
                System.out.println("输入的号码已存在,请重新输入");
                continue;
            }
            arr[i] = num;
            i++;
        }
        return arr;
    }

    //利用Random随机,生成才彩票号码
    public static int[] createLotteryNumbers() {
        // 前区:1~35选5个号码(唯一)
        // 后区:1~12选2个号码(唯一)
        int[] arr = new int[7];
        //利用Random随机,生成前区号码
        java.util.Random r = new java.util.Random();
        for (int i = 0; i < 5; ) {
            int num = r.nextInt(35) + 1;
            //在前区判断num是否唯一
            boolean flag = contains(arr, 0, 5, num);
            if (!flag) {
                arr[i] = num;
                i++;
            } else {
                i--;
            }
        }
        //利用Random随机,生成后区号码
        for (int i = 5; i < 7; ) {
            int num = r.nextInt(12) + 1;
            //在后区判断num是否唯一
            boolean flag = contains(arr, 5, 7, num);
            if (!flag) {
                arr[i] = num;
                i++;
            } else {
                i--;
            }
        }

        return arr;
    }

    //判断num是否包含在arr中
    public static boolean contains(int[] arr, int start, int end, int num) {
        for (int i = start; i < end; i++) {
            if (arr[i] == num) {
                return true;
            }
        }
        return false;
    }

    //打印
    public static void printLotteryNumbers(int[] arr) {
        System.out.print("[");
        for (int i = 0; i < arr.length; i++) {
            if (i == arr.length - 1) {
                System.out.print(arr[i]);
            } else {
                System.out.print(arr[i] + "，");
            }
        }
        System.out.println("]");
    }
}
