public class Manufacturer {
    private final String name;

    public Manufacturer(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "Manufacturer{name='" + name + "'}";
    }
}
