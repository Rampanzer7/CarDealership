import dealership.CarDealership;
import model.Car;
import model.CarType;
import utils.DataGenerator;
import utils.CarAnalyzer;
import utils.MenuHandler;
import java.util.List;

public class Main {
    private static CarDealership dealership;
    private static MenuHandler menu;

    public static void main(String[] args) {
        dealership = new CarDealership("Автосалон");
        dealership.addCars(DataGenerator.generateSampleCars());
        menu = new MenuHandler(dealership);

        while (true) {
            menu.showMainMenu();
            int choice = menu.getChoice();

            switch (choice) {
                case 1:  showCarYears(); break;
                case 2:  manageModels(); break;
                case 3:  compareCars(); break;
                case 4:  analyzeFleet(); break;
                case 5:  addCar(); break;
                case 6:  searchByBrand(); break;
                case 7:  averagePriceByType(); break;
                case 8:  fullStats(); break;
                case 9:  showCarsByYear(); break;
                case 0:
                    menu.close();
                    return;
                default:
                    System.out.println("Неверный выбор");
            }
        }
    }

    private static void showCarYears() {
        System.out.println("\nГОДЫ ВЫПУСКА");
        int[] years = DataGenerator.generateRandomYears(50);
        CarAnalyzer.analyzeYears(years);
        menu.waitForEnter();
    }

    private static void manageModels() {
        System.out.println("\nМОДЕЛИ АВТО");
        CarAnalyzer.analyzeModels(DataGenerator.generateModelList());
        menu.waitForEnter();
    }

    private static void compareCars() {
        System.out.println("\nСРАВНЕНИЕ ПО VIN");
        CarAnalyzer.demonstrateEqualsAndHashCode(DataGenerator.generateTestCarsForEquals());
        menu.waitForEnter();
    }

    private static void analyzeFleet() {
        System.out.println("\nАНАЛИЗ АВТОПАРКА");
        CarAnalyzer.analyzeDealership(dealership);
        menu.waitForEnter();
    }

    private static void addCar() {
        Car newCar = menu.inputNewCar();
        if (dealership.addCar(newCar)) {
            System.out.println("Машина добавлена");
        } else {
            System.out.println("VIN уже существует");
        }
        menu.waitForEnter();
    }

    private static void searchByBrand() {
        String brand = menu.inputManufacturer();
        var cars = dealership.findCarsByManufacturer(brand);
        if (cars.isEmpty()) {
            System.out.println("Машины не найдены");
        } else {
            System.out.println("Найдено: " + cars.size());
            cars.forEach(car -> System.out.println("  " + car.toShortString()));
        }
        menu.waitForEnter();
    }

    private static void averagePriceByType() {
        System.out.println("\nСредняя цена по типам:");
        for (CarType type : CarType.values()) {
            double avg = dealership.getAveragePriceByType(type);
            if (avg > 0) {
                System.out.printf("  %s: $%.2f%n", type, avg);
            }
        }
        menu.waitForEnter();
    }

    private static void fullStats() {
        System.out.println("\nСТАТИСТИКА");
        System.out.println("Всего машин: " + dealership.getSize());

        System.out.println("\nПо типам:");
        dealership.countCarsByType().forEach((type, count) ->
                System.out.println("  " + type + ": " + count));

        dealership.getOldestCar().ifPresent(car ->
                System.out.println("\nСамая старая: " + car.toShortString()));
        dealership.getNewestCar().ifPresent(car ->
                System.out.println("Самая новая: " + car.toShortString()));

        double avgMileage = dealership.getAllCars().stream()
                .mapToInt(Car::getMileage)
                .average()
                .orElse(0);
        System.out.printf("%n Средний пробег: %.1f км%n", avgMileage);

        menu.waitForEnter();
    }

    private static void showCarsByYear() {
        System.out.println("\nМАШИНЫ ПО ГОДУ (от новых к старым):");
        List<Car> sortedCars = dealership.getCarsSortedByYear();
        if (sortedCars.isEmpty()) {
            System.out.println("  Нет машин");
        } else {
            for (Car car : sortedCars) {
                System.out.println("  " + car.getYear() + " " + car.getManufacturer() + " " + car.getModel() + " - $" + car.getPrice());
            }
        }
        menu.waitForEnter();
    }
}