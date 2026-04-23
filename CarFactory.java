package fawry.quantum;

public class CarFactory {

    public static Car createCar(String type) {
        switch (type) {
            case "gas":
                return new Car((Engine) new GasolineEngine());
            case "electric":
                return new Car(new ElectronicEngine());
            case "hybrid":
                return new Car(new MixedHybridEngine());
            default:
                throw new IllegalArgumentException("Invalid type");
        }
    }

    public static void replaceEngine(Car car, String type) {
        switch (type) {
            case "gas":
                car.setEngine((Engine) new GasolineEngine());
                break;
            case "electric":
                car.setEngine(new ElectronicEngine());
                break;
            case "hybrid":
                car.setEngine(new MixedHybridEngine());
                break;
        }
    }
}