package oopextendsTest5;

public class SmartDevice {
    /*1.所有的智能设备有以下属性:商品名，商品价格
        行为:计算商品总价格:*/
    String name;
    double price;

    //计算商品总价格
    /*  [0~1000)元,不打折
        [1000~5000)元,9折
        [5000 ~10000)元,8折
        [10000 ~)元,7折*/
    public double calculateTotalPrice() {
        if (price >= 0 && price < 1000) {
            return price;
        } else if (price >= 1000 && price < 5000) {
            return price * 0.9;
        } else if (price >= 5000 && price < 10000) {
            return price * 0.8;
        } else if (price >= 10000) {
            return price * 0.7;
        } else {
            return 0;
        }
    }
}
