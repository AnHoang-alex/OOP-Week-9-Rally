package main;

import java.util.List;
import java.util.Map;
import java.util.HashMap;

public class ChampionshipStatistics {

    private ChampionshipStatistics() {}

    // calculate the average point
    public static double calculateAveragePointsPerDriver(List<Driver> drivers) {
        return ChampionshipManager.getTotalChampionshipPoints()/ChampionshipManager.getTotalDrivers();
    }

    // finding the most successful country by total points
    public static String findMostSuccessfulCountry(List<Driver> drivers){
        if (drivers == null || drivers.isEmpty()) {
            return "No data";
        }
        Map<String, Integer> countryPoints = new HashMap<String, Integer>(); // map of country name and its total points)
        String mostSuccessfulCountry = "";
        for (Driver driver : drivers) {
            // add points to corresponding country
            if(countryPoints.containsKey(driver.getCountry())) {
                countryPoints.put(driver.getCountry(),countryPoints.get(driver.getCountry() + driver.getPoints()));
            }
            else {
                countryPoints.put(driver.getCountry(),driver.getPoints());
            }
            // updating most succesful country base on total points
            if (mostSuccessfulCountry == "" || countryPoints.get(driver.getCountry()) > countryPoints.get(mostSuccessfulCountry)) {
                mostSuccessfulCountry = driver.getCountry();
            }
        } 
        return mostSuccessfulCountry;
    }

    public static int getTotalRacesHeld() {
        return ChampionshipManager.getTotalRaces();
    }
}
