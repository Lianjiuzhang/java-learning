package oopextendsTest4;

public class Test {
    public static void main(String[] args) {
        /*  第一代手机:
            功能:打电话
            第二代手机:
            功能:打电话，发短信
            第三代手机:
            功能:打电话升级为视频通话，发短信，玩游戏*/
        //创建第一代手机对象
        FirstGenerationPhone firstGenerationPhone = new FirstGenerationPhone();
        firstGenerationPhone.call();
        //创建第二代手机对象
        SecondGenerationPhone secondGenerationPhone = new SecondGenerationPhone();
        secondGenerationPhone.call();
        secondGenerationPhone.sendMessage();
        //创建第三代手机对象
        ThirdGenerationPhone thirdGenerationPhone = new ThirdGenerationPhone();
        thirdGenerationPhone.call();
        thirdGenerationPhone.sendMessage();
        thirdGenerationPhone.playGame();
    }
}
