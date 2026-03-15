package main;

public class Driver {
    private String name; 
    private String country;
    private int points;
    private RallyCar car; 

    public Driver(String name, String country, RallyCar car) {
        this.name = name;
        this.country = country;
        this.car = car;
    } 

    String getName() {
        return this.name;
    }

    String getCountry() {
        return this.country;
    }

    int getPoints() {
        return this.points;
    }

    RallyCar getCar() {
        return this.car;
    }

    void setCar(RallyCar car) {
        this.car = car;
    }

    void addPoints(int points) {
        this.points += points;
    }
}
