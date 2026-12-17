
class Product {
    int id;
    String name;
    double price;

    Product(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    // Level 1: Returns the original product price
    double finalPrice() {
        return price;
    }
}

class ElectronicProduct extends Product {
    int warrantyMonths;
    String brand;

    ElectronicProduct(int id, String name, double price,
                      int warrantyMonths, String brand) {

        super(id, name, price);

        this.warrantyMonths = warrantyMonths;
        this.brand = brand;
    }

    // Level 2: Adds 18% GST to the original price
    @Override
    double finalPrice() {
        return super.finalPrice() * 1.18;
    }
}

class Smartphone extends ElectronicProduct {
    int ram;
    int storage;
    int battery;
    double exchangeDiscount;

    Smartphone(int id, String name, double price,
               int warrantyMonths, String brand,
               int ram, int storage, int battery,
               double exchangeDiscount) {

        super(id, name, price, warrantyMonths, brand);

        this.ram = ram;
        this.storage = storage;
        this.battery = battery;
        this.exchangeDiscount = exchangeDiscount;
    }

    // Level 3: Subtracts exchange discount after GST
    @Override
    double finalPrice() {
        return super.finalPrice() - exchangeDiscount;
    }
}

class Main5 {
    public static void main(String[] args) {

        Smartphone s = new Smartphone(
            101, "Smartphone", 50000,
            12, "Samsung",
            8, 128, 5000,
            5000
        );

        System.out.println("Product ID: " + s.id);
        System.out.println("Product Name: " + s.name);
        System.out.println("Brand: " + s.brand);
        System.out.println("Warranty: " + s.warrantyMonths + " months");
        System.out.println("RAM: " + s.ram + " GB");
        System.out.println("Storage: " + s.storage + " GB");
        System.out.println("Battery: " + s.battery + " mAh");

        System.out.println("Final Price: Rs. " + s.finalPrice());
    }
}
