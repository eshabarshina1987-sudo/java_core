//1. Класс Car — Создайте класс Car с полями (марка, модель, год выпуска и ещё 3 поля не свое усмотрение),
// конструктором и методами drive(km) - проехать какое-то расстояние и info() - отображает сколько проехали.
public class Car {
    String make;
    String model;
    int yearOfManufacture;
    String bodyType;
    String fuelType;
    double mileage;

    public Car (String make, String model,int yearOfManufacture,String bodyType,String fuelType,double mileage) {
        this.make = make;
        this.model = model;
        this.yearOfManufacture = yearOfManufacture;
        this.bodyType = bodyType;
        this.fuelType = fuelType;
        this.mileage = mileage;
    }

    void driveCar (double mileage) {
        this.mileage += mileage;
    }

    void infoCar () {
        System.out.println("марка:"+make+",\nмодель:"+model+",\nгод выпуска:"+yearOfManufacture+
                ",\nтип кузова:"+bodyType+",\nтип топлива:"+fuelType+",\nпробег:"+mileage);
    }
}
