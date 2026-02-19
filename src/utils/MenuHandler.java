package utils;

import dealership.CarDealership;
import model.Car;
import model.CarType;
import java.util.Scanner;

public class MenuHandler {
    private Scanner scanner;
    private CarDealership dealership;

    public MenuHandler(CarDealership dealership) {
        this.scanner = new Scanner(System.in);
        this.dealership = dealership;
    }

    public void showMainMenu() {
        System.out.println("\nАВТОСАЛОН");
        System.out.println("1. Показать годы выпуска");
        System.out.println("2. Управление моделями");
        System.out.println("3. Сравнение по VIN");
        System.out.println("4. Анализ автопарка");
        System.out.println("5. Добавить машину");
        System.out.println("6. Поиск по производителю");
        System.out.println("7. Средняя цена по типу");
        System.out.println("8. Статистика");
        System.out.println("9. Машины по году");
        System.out.println("0. Выход");
        System.out.print("Выберите: ");
    }

    public int getChoice() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    public Car inputNewCar() {
        System.out.println("\nНовая машина");

        System.out.print("VIN: ");
        String vin = scanner.nextLine();

        System.out.print("Модель: ");
        String model = scanner.nextLine();

        System.out.print("Производитель: ");
        String manufacturer = scanner.nextLine();

        int year = readInt("Год (2000 2026): ", 2000, 2026);
        int mileage = readInt("Пробег: ", 0, 500000);
        double price = readDouble("Цена: ", 0, 1000000);

        System.out.println("Тип:");
        CarType[] types = CarType.values();
        for (int i = 0; i < types.length; i++) {
            System.out.println((i + 1) + ". " + types[i]);
        }
        int typeChoice = readInt("Выберите: ", 1, types.length);

        return new Car(vin, model, manufacturer, year, mileage, price, types[typeChoice - 1]);
    }

    public String inputManufacturer() {
        System.out.print("Производитель: ");
        return scanner.nextLine();
    }

    public void waitForEnter() {
        System.out.println();
        System.out.print("Нажмите Enter...");
        scanner.nextLine();
    }

    private int readInt(String prompt, int min, int max) {
        while (true) {
            try {
                System.out.print(prompt);
                int value = Integer.parseInt(scanner.nextLine());
                if (value >= min && value <= max) return value;
                System.out.printf("Ошибка: от %d до %d%n", min, max);
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: введите число");
            }
        }
    }

    private double readDouble(String prompt, double min, double max) {
        while (true) {
            try {
                System.out.print(prompt);
                double value = Double.parseDouble(scanner.nextLine());
                if (value >= min && value <= max) return value;
                System.out.printf("Ошибка: от %.0f до %.0f%n", min, max);
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: введите число");
            }
        }
    }

    public void close() {
        scanner.close();
    }
}