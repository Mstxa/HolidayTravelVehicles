import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        // Manufacturer and vehicle (NewVehicle example)
        Manufacturer toyota = new Manufacturer("Toyota");
        Vehicle v = new NewVehicle("SN-0001", "Yaris", "Smart", 2025, 550000, toyota);

        // Actors
        Customer c = new Customer("C001", "Alice", "Bangkok", "0812345678");
        Salesperson s = new Salesperson("S001", "Bob", "0899999999");

        // Options
        Option opt1 = new Option("O01", "Air Conditioning", 25000);
        Option opt2 = new Option("O02", "Premium Audio", 18000);

        // Invoice
        Invoice inv = new Invoice("INV-1001", LocalDate.now(), 15000, 500, "Alice", c, s, v);
        inv.addOption(opt1);
        inv.addOption(opt2);

        System.out.println(inv);
        System.out.println("Final price: " + inv.getFinalPrice());
    }
}
