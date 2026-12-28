package oopextendsTest4;

public class ThirdGenerationPhone extends SecondGenerationPhone {
    //打电话升级为视频通话
    @Override
    public void call() {
        System.out.println("视频通话");
        System.out.println("打电话");
    }

    public void playGame() {
        System.out.println("玩游戏");
    }
}
