package device;//Необходимо разработать систему управления бытовыми устройствами в умном доме.
//В доме имеются следующие устройства:
//Лампа (device.Lamp).
//Телевизор (device.Television).
//Кондиционер (device.AirConditioner).
//Все устройства можно включить, выключить и проверить их состояние. При этом каждое устройство выполняет своё действие.
//Создать интерфейс device.SmartDevice.
//Объявить методы turnOn(), turnOff() и isOn().
//Реализовать интерфейс в трёх классах.
//Хранить состояние каждого устройства в закрытом поле.
//Создать класс device.SmartHome, который может управлять любыми устройствами.
//Реализовать возможность одновременного включения и выключения всех устройств.

public class SmartHome {
    public static void main(String[] args) {
        Device[] smartDevice = {
                new Lamp(false),
                new Television(false),
                new AirConditioner(false)
        };
        for (Device s : smartDevice) {
            s.turnOn();
            s.isOn();
        }

    }
}
