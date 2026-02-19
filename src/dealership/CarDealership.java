package dealership;

import model.Car;
import model.CarType;
import java.util.*;
import java.util.stream.Collectors;

public class CarDealership {
    private Set<Car> cars;
    private String name;

    public CarDealership(String name) {
        this.name = name;
        this.cars = new HashSet<>();
    }

    public boolean addCar(Car car) {
        return car != null && cars.add(car);
    }

    public void addCars(Collection<Car> carsToAdd) {
        cars.addAll(carsToAdd);
    }

    public List<Car> findCarsByManufacturer(String manufacturer) {
        return cars.stream()
                .filter(car -> car.getManufacturer().equalsIgnoreCase(manufacturer))
                .collect(Collectors.toList());
    }

    public double getAveragePriceByType(CarType type) {
        return cars.stream()
                .filter(car -> car.getType() == type)
                .mapToDouble(Car::getPrice)
                .average()
                .orElse(0.0);
    }

    public List<Car> getCarsSortedByYear() {
        return cars.stream()
                .sorted()
                .collect(Collectors.toList());
    }

    public Map<CarType, Long> countCarsByType() {
        return cars.stream()
                .collect(Collectors.groupingBy(Car::getType, Collectors.counting()));
    }

    public Optional<Car> getOldestCar() {
        return cars.stream()
                .min(Comparator.comparingInt(Car::getYear));
    }

    public Optional<Car> getNewestCar() {
        return cars.stream()
                .max(Comparator.comparingInt(Car::getYear));
    }

    public List<Car> getAllCars() {
        return new ArrayList<>(cars);
    }

    public int getSize() {
        return cars.size();
    }

    public String getName() {
        return name;
    }
}