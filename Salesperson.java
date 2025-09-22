public class Salesperson {
    private final String salespersonID;
    private final String name;
    private final String phone;

    public Salesperson(String salespersonID, String name, String phone) {
        this.salespersonID = salespersonID;
        this.name = name;
        this.phone = phone;
    }

    public String getSalespersonID() {
        return salespersonID;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    @Override
    public String toString() {
        return "Salesperson{" +
                "salespersonID='" + salespersonID + '\'' +
                ", name='" + name + '\'' +
                ", phone='" + phone + '\'' +
                '}';
    }
}
