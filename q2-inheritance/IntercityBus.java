//David Ackom Hayford | Student ID: 22483130 | Question 2

public class IntercityBus extends Vehicle {
    private String company;

    public IntercityBus(String registrationNumber, int capacity, double baseFare, String company) {
        super(registrationNumber, capacity, baseFare);
        this.company = company;
    }

    public String getCompany() {
        return company;
    }

    // Inherits Vehicle.calculateFare(km) without overriding it

    @Override
    public String getDetails() {
        return super.getDetails() + " | Company: " + company;
    }
}
