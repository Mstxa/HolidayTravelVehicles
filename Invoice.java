import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Invoice {
    private final String invoiceID;
    private final LocalDate date;
    private double finalPrice;
    private double taxes;
    private double licenseFee;
    private String signature;

    private final Customer customer;
    private final Salesperson salesperson;
    private final Vehicle vehicle;
    private final List<Option> options = new ArrayList<>();

    public Invoice(String invoiceID, LocalDate date, double taxes, double licenseFee, String signature,
            Customer customer, Salesperson salesperson, Vehicle vehicle) {
        this.invoiceID = invoiceID;
        this.date = date;
        this.taxes = taxes;
        this.licenseFee = licenseFee;
        this.signature = signature;
        this.customer = customer;
        this.salesperson = salesperson;
        this.vehicle = vehicle;
        recomputeFinalPrice();
    }

    public void addOption(Option option) {
        options.add(option);
        recomputeFinalPrice();
    }

    public void setTaxes(double taxes) {
        this.taxes = taxes;
        recomputeFinalPrice();
    }

    public void setLicenseFee(double licenseFee) {
        this.licenseFee = licenseFee;
        recomputeFinalPrice();
    }

    public void setSignature(String signature) {
        this.signature = signature;
    }

    private void recomputeFinalPrice() {
        double optionsTotal = options.stream().mapToDouble(Option::getPrice).sum();
        double base = vehicle.getBaseCost() + optionsTotal + taxes + licenseFee;
        if (vehicle instanceof TradeInVehicle) {
            TradeInVehicle tiv = (TradeInVehicle) vehicle;
            base -= Math.max(0.0, tiv.getAllowance());
        }
        this.finalPrice = base;
    }

    public String getInvoiceID() {
        return invoiceID;
    }

    public LocalDate getDate() {
        return date;
    }

    public double getFinalPrice() {
        return finalPrice;
    }

    public double getTaxes() {
        return taxes;
    }

    public double getLicenseFee() {
        return licenseFee;
    }

    public String getSignature() {
        return signature;
    }

    public Customer getCustomer() {
        return customer;
    }

    public Salesperson getSalesperson() {
        return salesperson;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public List<Option> getOptions() {
        return List.copyOf(options);
    }

    @Override
    public String toString() {
        return "Invoice{" +
                "invoiceID='" + invoiceID + '\'' +
                ", date=" + date +
                ", finalPrice=" + finalPrice +
                ", taxes=" + taxes +
                ", licenseFee=" + licenseFee +
                ", signature='" + signature + '\'' +
                ", customer=" + customer +
                ", salesperson=" + salesperson +
                ", vehicle=" + vehicle +
                ", options=" + options +
                '}';
    }
}
