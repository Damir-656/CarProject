import java.time.Year;

public class Main {
    public static void main(String[] args) {
        Car[] cars = {
            new Car(1, "Toyota", "Camry", 2018, "Черный", 1800000, "A123BC"),
            new Car(2, "BMW", "X5", 2020, "Белый", 4500000, "B234CD"),
            new Car(3, "Toyota", "Corolla", 2017, "Синий", 1200000, "C345DE")
        };

        Car[] toyotas = getCarByBrand(cars, "Toyota");
        System.out.println("Машин Toyota: " + toyotas.length);

        Car[] oldToyotas = getCarByBrandAndYearOperational(cars, "Toyota", 5);
        System.out.println("Toyota старше 5 лет: " + oldToyotas.length);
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

    public static Car[] getCarByBrandAndYearOperational(Car[] cars, String brand, int years) {
        int currentYear = Year.now().getValue();
        int count = 0;
        for (Car c : cars) {
            if (c.getBrand().equalsIgnoreCase(brand) && (currentYear - c.getYear()) > years)
                count++;
        }

        Car[] result = new Car[count];
        int i = 0;
        for (Car c : cars) {
            if (c.getBrand().equalsIgnoreCase(brand) && (currentYear - c.getYear()) > years)
                result[i++] = c;
        }
        return result;
    }
}


