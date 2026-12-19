public class Lamp implements SmartDevice{
    private boolean isOn;

    @Override
    public void turnOn() {
        System.out.println("Лампа включена");
        isOn = true;
    }

    @Override
    public void turnOff() {
        System.out.println("Лампа выключена");
        isOn = false;
    }

    @Override
    public void isOn() {
        if (isOn) {
            System.out.println("Лампа включена");
        } else {
            System.out.println("Лампа выключена");
        }
    }
}
