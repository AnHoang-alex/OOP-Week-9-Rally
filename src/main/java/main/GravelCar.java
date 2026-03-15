package main;

public class GravelCar extends RallyCar {
    private double suspensionTravel;

    public GravelCar(String make, String model, int horsepower, double suspensionTravel) {
        super(make,model,horsepower);
        this.suspensionTravel = suspensionTravel;
    }

    public double getSuspensionTravel() {
        return this.suspensionTravel;
    }
    
    @Override
    public double calculatePerformance() {
        return getHorsepower() + this.suspensionTravel;
    }
}
