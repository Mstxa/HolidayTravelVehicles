public class TradeInVehicle extends Vehicle {
    private final double allowance;

    public TradeInVehicle(String serialNumber, String name, String model, int year, double baseCost,
            Manufacturer manufacturer, double allowance) {
        super(serialNumber, name, model, year, baseCost, manufacturer);
        this.allowance = allowance;
    }

    public double getAllowance() {
        return allowance;
    }

    @Override
    public String toString() {
        return super.toString() + ", allowance=" + allowance;
    }
}
