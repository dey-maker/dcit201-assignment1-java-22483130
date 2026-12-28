//David Ackom Hayford |22483130 | Question 2

public class Taxi extends Vehicle {
    private boolean airConditioned;

    // Capacity is always 4, passed directly to super(...)
    public Taxi(String reg, double baseFare, boolean airConditioned) {
        super(reg, 4, baseFare);
        this.airConditioned = airConditioned;
    }

    @Override
    public double calculateFare(double km) {
        double normalFare = super.calculateFare(km);
        return airConditioned ? normalFare * 1.20 : normalFare;
    }

    @Override
    public String getDetails() {
        return super.getDetails() + " | A/C: " + (airConditioned ? "Yes" : "No");
    }

 
}
