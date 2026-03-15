package main;

import java.util.List;
import java.util.ArrayList;
import java.util.Comparator;

/**
 * Class that manages the entire rally championship.
 * Maintains the list of registered drivers and race results,
 * and provides static methods for standings and points calculations.
 */

public class ChampionshipManager {
    private static ChampionshipManager instance;
    
    // List of drivers and races 
    private List<Driver> drivers;
    private List<RallyRaceResult> races;
    private static int totalDrivers;
    private static int totalRaces;

    public List<Driver> getDrivers() {
        return drivers;
    }

    List<RallyRaceResult> getRaces() {
        return races;
    }

    public static int getTotalDrivers() {
        return totalDrivers;
    }

    public static int getTotalRaces() {
        return totalRaces;
    }

    // Singleton class 
    private ChampionshipManager() {
        this.drivers = new ArrayList<>();
        this.races = new ArrayList<>();
    }

    public static ChampionshipManager getInstance() {
        if(instance == null) {
            instance = new ChampionshipManager();
        }
        return instance;
    }

    public void registerDriver(Driver driver) {
        drivers.add(driver);
        totalDrivers++;
    }

    public void addRaceResult(RallyRaceResult result) {
        races.add(result);
        totalRaces++;
    }
    
    
    // Returns all drivers sorted by total points in descending order.
    public static List<Driver> getDriverStandings() {
        List<Driver> standings = new ArrayList<Driver>(getInstance().drivers); // get array of all drivers
        standings.sort(Comparator.comparingInt(Driver::getPoints).reversed()); // sort the array
        return standings;
    }

    // Returns the driver leading the championship using getDriverStandings()
    public static Driver getLeadingDriver() {
        return ChampionshipManager.getDriverStandings().getFirst();
    }

    public static int getTotalChampionshipPoints() {
        int total = 0;
        // loop through all drivers and sum their points
        for (Driver driver : getInstance().drivers) {
            total += driver.getPoints();
        } 
        return total;
    }
}
