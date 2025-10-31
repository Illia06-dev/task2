
class Car {
    private String model;
    private String brand;
    private int year;
    private int price;
    private String color;
    private int quantity;

    public Car(String model, String brand, int year, int price, String color, int quantity) {
        this.model = model;
        this.brand = brand;
        this.year = year;
        this.price = price;
        this.color = color;
        this.quantity = quantity;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    @Override
    public String toString() {
        return "Car{" +
                "model='" + model + '\'' +
                ", brand='" + brand + '\'' +
                ", year=" + year +
                ", price=" + price +
                ", color='" + color + '\'' +
                ", quantity=" + quantity +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Car car = (Car) o;
        return year == car.year &&
                price ==  car.quantity &&
                Objects.equals(model, car.model) &&
                Objects.equals(brand, car.brand) &&
                Objects.equals(color, car.color);
    }

    @Override
    public int hashCode() {
        return Objects.hash(model, brand, year, price, color, quantity);
    }

    void sell(int sold) {
        quantity -= sold;
    }

    void deliver(int deliver) {
        quantity += deliver;
    }
}
public class CarDemo {
    public static void main(String[] args) {
        Car car = new Car ("Mustang", "Ford", 2024, 400000, "grey",10);

        System.out.println("Initial state");
        System.out.println(car.toString());
        car.sell(3);
        System.out.println("/nAfter sell(3):");
        System.out.println("model: " + car.getModel());
        System.out.println("brand: " + car.getBrand());
        System.out.println("year: " + car.getYear());
        System.out.println("price: " + car.getPrice());
        System.out.println("color: " + car.getColor());
        System.out.println("quantity: " + car.getQuantity());
        car.setColor("red");
        car.setPrice(38000);
        car.setModel("Mustang GT");
        car.deliver(5);
        System.out.println("\nAfter updates + delivery(5): " + car.toString());
    }
}

