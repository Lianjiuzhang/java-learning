package If;

import java.util.Scanner;

public class IfDemo2 {
    public static void main(String[] args) {
        //定义一个变量记录游戏人物生命值
        int hp = 200;

        //键盘录入一个值，表示当前人物受到的伤害
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入当前人物受到的伤害：");
        int damage = sc.nextInt();

        //计算当前的生命值
        hp = hp - damage;

        //游戏人物不会死亡，最少1点血
        if (hp <= 0) {
            hp = 1;
        }

        //输出当前生命值
        System.out.println("当前生命值：" + hp);

        //键盘录入一个值，表示当前人物受到的治疗
        System.out.println("请输入当前人物受到的治疗：");
        int heal = sc.nextInt();

        //计算当前的生命值
        hp = hp + heal;

        //游戏人物不会超过200点血
        if (hp > 200) {
            hp = 200;
        }

        //输出当前生命值
        System.out.println("当前生命值：" + hp);
    }
}
