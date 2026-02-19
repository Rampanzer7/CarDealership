package utils;

import model.Car;
import dealership.CarDealership;
import java.util.*;
import java.util.stream.Collectors;

public class CarAnalyzer {

    public static void analyzeYears(int[] years) {
        System.out.println("Годы выпуска 50 машин:");
        for (int i = 0; i < years.length; i++) {
            System.out.print(years[i] + " ");
            if ((i + 1) % 10 == 0) System.out.println();
        }

        System.out.println("\nПосле 2015 года:");
        Arrays.stream(years)
                .filter(year -> year > 2015)
                .forEach(year -> System.out.print(year + " "));

        double avgAge = Arrays.stream(years)
                .mapToDouble(year -> 2026 - year)
                .average()
                .orElse(0);
        System.out.printf("%nСредний возраст: %.1f лет%n", avgAge);
    }

    public static void analyzeModels(List<String> models) {
        System.out.println("Исходный список (" + models.size() + "):");
        models.forEach(m -> System.out.println("  " + m));

        Set<String> uniqueSorted = new TreeSet<>(Comparator.reverseOrder());
        uniqueSorted.addAll(models);

        System.out.println("\nБез дубликатов:");
        uniqueSorted.forEach(m -> System.out.println("  " + m));

        Set<String> modified = new TreeSet<>(Comparator.reverseOrder());
        for (String model : uniqueSorted) {
            if (model.contains("Tesla")) {
                modified.add("ELECTRO_CAR");
            } else {
                modified.add(model);
            }
        }

        System.out.println("\nС заменой Tesla:");
        modified.forEach(m -> System.out.println("  " + m));
    }

    public static void demonstrateEqualsAndHashCode(Set<Car> cars) {
        System.out.println("Анализ списка машин по VIN:");

        List<Car> carList = new ArrayList<>(cars);
        Collections.sort(carList);

        for (Car car : carList) {
            System.out.println("  " + car.getYear() + " " + car.getManufacturer() + " " + car.getModel() + " VIN:" + car.getVin());
        }

        Set<String> vinSet = new HashSet<>();
        boolean hasDuplicates = false;

        for (Car car : carList) {
            if (!vinSet.add(car.getVin())) {
                hasDuplicates = true;
                break;
            }
        }

        if (hasDuplicates) {
            System.out.println("\nВ списке есть дубликаты по VIN");
        } else {
            System.out.println("\nВ списке нет дубликатов по VIN");
        }
    }

    public static void analyzeDealership(CarDealership dealership) {
        List<Car> allCars = dealership.getAllCars();

        System.out.println("Всего: " + allCars.size());

        System.out.println("\nМашины с пробегом меньше 50000 км:");
        List<Car> lowMileageCars = allCars.stream()
                .filter(car -> car.getMileage() < 50000)
                .collect(Collectors.toList());

        if (lowMileageCars.isEmpty()) {
            System.out.println("  Нет таких машин");
        } else {
            lowMileageCars.forEach(car ->
                    System.out.println("  " + car.getManufacturer() + " " + car.getModel() +
                            " (" + car.getYear() + ") пробег: " + car.getMileage() + " км"));
        }

        double avgMileage = allCars.stream()
                .mapToInt(Car::getMileage)
                .average()
                .orElse(0);
        System.out.printf("%n Средний пробег всех машин: %.1f км%n", avgMileage);

        System.out.println("\nТоп 3 по цене:");
        allCars.stream()
                .sorted(Comparator.comparingDouble(Car::getPrice).reversed())
                .limit(3)
                .forEach(car -> System.out.println("  " + car.toShortString()));

        System.out.println("\nПо производителям:");
        Map<String, List<Car>> byManufacturer = allCars.stream()
                .collect(Collectors.groupingBy(Car::getManufacturer));

        for (Map.Entry<String, List<Car>> entry : byManufacturer.entrySet()) {
            System.out.println("  " + entry.getKey() + ": " + entry.getValue().size());
            for (Car car : entry.getValue()) {
                System.out.println("    " + car.getModel() + " (" + car.getYear() + ")");
            }
        }
    }
}