public abstract class Vehicle {
    private final String serialNumber;
    private final String name;
    private final String model;
    private final int year;
    private final double baseCost;
    private final Manufacturer manufacturer;

    protected Vehicle(String serialNumber, String name, String model, int year, double baseCost,
            Manufacturer manufacturer) {
        this.serialNumber = serialNumber;
        this.name = name;
        this.model = model;
        this.year = year;
        this.baseCost = baseCost;
        this.manufacturer = manufacturer;
    }

    public String getSerialNumber() {
        return serialNumber;
    }

    public String getName() {
        return name;
    }

    public String getModel() {
        return model;
    }

    public int getYear() {
        return year;
    }

    public double getBaseCost() {
        return baseCost;
    }

    public Manufacturer getManufacturer() {
        return manufacturer;
    }

    @Override
    public String toString() {
        return "Vehicle{" +
                "serialNumber='" + serialNumber + '\'' +
                ", name='" + name + '\'' +
                ", model='" + model + '\'' +
                ", year=" + year +
                ", baseCost=" + baseCost +
                ", manufacturer=" + manufacturer +
                '}';
    }
}
