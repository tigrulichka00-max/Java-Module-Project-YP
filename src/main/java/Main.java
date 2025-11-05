import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

record Car(String name, int speed) {


    public double getTimeForDistance(int distanceKm) {
        double timeHours = (double) distanceKm / speed;
        return timeHours * 3600;
    }


    public String toString() {
        return "Машина: " + name + ", Скорость: " + speed + " км/ч";
    }
}

class CarRace {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Car> cars = new ArrayList<>();


        final int DISTANCE_KM = 1;

        System.out.println("ГОНКА МАШИН");
        System.out.println("Введите данные для 3 машин (название и скорость в км/ч, от 1 до 250):");

        // Ввод данных для 3 машин
        for (int i = 1; i <= 3; i++) {
            System.out.println("\nМашина #" + i + ":");
            System.out.print("Название машины: ");
            String name = scanner.nextLine();


            int speed;
            do {
                System.out.print("Скорость (км/ч, от 1 до 250): ");
                speed = scanner.nextInt();
                if (speed < 1 || speed > 250) {
                    System.out.println("Неправильно! Скорость должна быть от 1 до 250 км/ч. Введите заново.");
                }
            } while (speed < 1 || speed > 250);

            scanner.nextLine();

            cars.add(new Car(name, speed));
        }


        System.out.println("\n РЕЗУЛЬТАТЫ ГОНКИ (дистанция: " + (DISTANCE_KM * 1000) + " метров) ");
        Car winner = null;
        double minTime = Double.MAX_VALUE;

        for (Car car : cars) {
            double time = car.getTimeForDistance(DISTANCE_KM);
            System.out.println(car + " — Время: " + String.format("%.2f", time) + " секунд");

            if (time < minTime) {
                minTime = time;
                winner = car;
            }
        }


        assert winner != null;
        System.out.println("\n🏆 ПОБЕДИТЕЛЬ: " + winner.name() + " (время: " + String.format("%.2f", minTime) + " секунд)!");

        scanner.close();
    }
}