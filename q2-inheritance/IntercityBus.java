// Name: Bess Kuukua Aseda Bassaw | ID: 22485193 | Question 1
public class IntercityBus extends Vehicle {
    private String company;

    public IntercityBus(String reg, int capacity, double baseFare, String company) {
        super(reg, capacity, baseFare);
        this.company = company;
    }

    public String getCompany() {
        return company;
    }

    @Override
    public String getDetails() {
        return super.getDetails() + " | Company: " + company;
    }
}
