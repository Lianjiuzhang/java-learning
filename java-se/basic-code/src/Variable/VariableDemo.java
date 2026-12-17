package Variable;

public class VariableDemo {
    public static void main(String[] args) {
        //定义变量记录我方的攻击力
        int myAttack = 220;

        //定义变量记录我方的防御力
        int myDefense = 85;

        //定义变量记录我方血量
        double myHP = 1012.5;

        //定义变量记录我方的技能加成
        double mySkill = 1.2;

        //定义变量记录敌方攻击力
        int enemyAttack = 210;

        //定义变量记录敌方防御力
        int enemyDefense = 80;

        //定义变量记录敌方血量
        double enemyHP = 1223.3;

        //定义变量记录敌方的技能加成
        double enemySkill = 1.3;

        //我方第一次进行普通攻击，造成多少伤害，对方还剩多少血量？
        double myAttackDamage = myAttack - enemyDefense;
        enemyHP = enemyHP - myAttackDamage;
        System.out.println("我方第一次进行普通攻击，造成多少伤害：" + myAttackDamage + "，对方还剩多少血量：" + enemyHP);

        //我方第二次进行技能攻击，造成多少伤害，对方还剩多少血量？
        double mySkillDamage = myAttack * mySkill - enemyDefense;
        enemyHP = enemyHP - mySkillDamage;
        System.out.println("我方第二次进行技能攻击，造成多少伤害：" + mySkillDamage + "，对方还剩多少血量：" + enemyHP);
    }
}