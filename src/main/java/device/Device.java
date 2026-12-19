package device;

public class Device implements SmartDevice {
    private boolean state;

    public Device(boolean state) {
        this.state = state;
    }



    @Override
    public void turnOn() {
        state = true;
    }

    @Override
    public void turnOff() {
        state = false;
    }

    @Override
    public void isOn() {
        if (state) {
            System.out.println("включено");
        } else {
            System.out.println("выключено");
        }
    }
}
