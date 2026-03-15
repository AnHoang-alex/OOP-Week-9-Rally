package main;

import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.util.ArrayList;
import java.util.Comparator;

public class RallyRaceResult implements RaceResult{
    private String raceName;
    private String location;
    private  Map<Driver, Integer> results;

    public RallyRaceResult(String raceName, String location) {
        this.raceName = raceName;
        this.location = location;
        this.results = new HashMap<>();
    }

    public String getRaceName() {
        return this.raceName;
    }

    public String getLocation() {
        return this.location;
    }

    @Override
    public void recordResult(Driver driver, int position, int points) {
        // update driver's points and result
        driver.addPoints(points);
        results.put(driver,points);
    }

    // return a driver's points in the race 
    @Override
    public int getDriverPoints(Driver driver) {
        return results.get(driver);
    }

    // return standings of the race
    @Override
    public List<Driver> getResults() {
        List<Driver> sortedResults = new ArrayList<Driver>(results.keySet()); // drivers participating
        sortedResults.sort(Comparator.comparingInt(results::get).reversed()); // rank the drivers
        return sortedResults;
    }
}
