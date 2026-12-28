package oopextendsTest5;

public class Phone extends SmartDevice {

    @Override
    public double calculateTotalPrice() {
        //手机额外9折
        double totalPrice = super.calculateTotalPrice() * 0.9;
        return totalPrice;
    }
}
