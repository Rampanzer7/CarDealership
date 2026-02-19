package utils;

import model.Car;
import model.CarType;
import java.util.*;

public class DataGenerator {
    private static final Random random = new Random();

    private static final String[] MANUFACTURERS =
            {"Toyota", "BMW", "Tesla", "Honda", "Audi", "Volkswagen", "Kia", "Nissan"};
    private static final String[][] MODELS = {
            {"Camry", "Corolla", "RAV4"},
            {"X5", "X3", "3 Series"},
            {"Model S", "Model 3", "Model Y"},
            {"Civic", "Accord", "CR-V"},
            {"A6", "Q7", "Q5"},
            {"Golf", "Passat", "Tiguan"},
            {"Sorento", "Sportage", "Rio"},
            {"Leaf", "Qashqai", "Juke"}
    };

    public static int[] generateRandomYears(int count) {
        int[] years = new int[count];
        for (int i = 0; i < count; i++) {
            years[i] = 2000 + random.nextInt(26);
        }
        return years;
    }

    public static List<String> generateModelList() {
        return Arrays.asList(
                "Toyota Camry", "BMW X5", "Tesla Model S", "Audi A6",
                "Toyota Camry", "Mercedes E-Class", "Tesla Model 3",
                "BMW X5", "Volkswagen Passat", "Tesla Model S",
                "Honda Accord", "Audi A6", "Ford Focus"
        );
    }

    public static List<Car> generateSampleCars() {
        List<Car> cars = new ArrayList<>();
        String[] vins = {"VIN001", "VIN002", "VIN003", "VIN004", "VIN005",
                "VIN006", "VIN007", "VIN008", "VIN009", "VIN010",
                "VIN011", "VIN012"};

        for (int i = 0; i < vins.length; i++) {
            int mfrIndex = i % MANUFACTURERS.length;
            int modelIndex = i % MODELS[mfrIndex].length;
            cars.add(new Car(
                    vins[i],
                    MODELS[mfrIndex][modelIndex],
                    MANUFACTURERS[mfrIndex],
                    2019 + random.nextInt(5),
                    5000 + random.nextInt(60000),
                    20000 + random.nextInt(70000),
                    CarType.values()[random.nextInt(CarType.values().length)]
            ));
        }
        return cars;
    }

    public static Set<Car> generateTestCarsForEquals() {
        Set<Car> testCars = new HashSet<>();
        testCars.add(new Car("VIN123", "Camry", "Toyota", 2020, 15000, 25000.0, CarType.SEDAN));
        testCars.add(new Car("VIN456", "X5", "BMW", 2022, 8000, 45000.0, CarType.SUV));
        testCars.add(new Car("VIN123", "Corolla", "Toyota", 2021, 5000, 22000.0, CarType.SEDAN));
        testCars.add(new Car("VIN789", "Model S", "Tesla", 2023, 2000, 75000.0, CarType.ELECTRIC));
        return testCars;
    }
}