public class Main {
    public static void main(String[] args) {
        Car[] cars = {
            new Car(1, "Toyota", "Camry", 2018, "Черный", 1800000, "A123BC"),
            new Car(2, "BMW", "X5", 2020, "Белый", 4500000, "B234CD"),
            new Car(3, "Toyota", "Corolla", 2017, "Синий", 1200000, "C345DE")
        };

        Car[] toyotas = getCarByBrand(cars, "Toyota");
        System.out.println("Найдено машин Toyota: " + toyotas.length);
    }

    public static Car[] getCarByBrand(Car[] cars, String brand) {
        int count = 0;
        for (Car c : cars) {
            if (c.getBrand().equalsIgnoreCase(brand)) count++;
        }

        Car[] result = new Car[count];
        int i = 0;
        for (Car c : cars) {
            if (c.getBrand().equalsIgnoreCase(brand)) result[i++] = c;
        }
        return result;
    }
}

