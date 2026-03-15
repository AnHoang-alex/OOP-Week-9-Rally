package main;

public class Main {

    public static void main(String[] args) {

        // Create cars for each driver
        GravelCar gravelCar1 = new GravelCar("Toyota", "model1", 380, 220.0);
        GravelCar gravelCar2 = new GravelCar("Hyundai", "model1", 370, 210.0);
        GravelCar gravelCar3 = new GravelCar("Ford", "model1", 360, 200.0);
        GravelCar gravelCar4 =  new GravelCar("Hyundai", "model1", 370, 205.0);
        AsphaltCar asphaltCar1 = new AsphaltCar("Toyota", "model1", 380, 85.0);
        AsphaltCar asphaltCar2 = new AsphaltCar("Hyundai", "model1", 370, 80.0);
        AsphaltCar asphaltCar3 = new AsphaltCar("Ford", "model1", 360, 78.0);
        AsphaltCar asphaltCar4 = new AsphaltCar("Hyundai", "model1", 370, 82.0);

        // Create drivers with gravel cars
        Driver ogier     = new Driver("Sébastien Ogier", "France", gravelCar1);
        Driver rovanpera = new Driver("Kalle Rovanperä", "Finland", gravelCar2);
        Driver tanak     = new Driver("Ott Tänak", "Estonia", gravelCar3);
        Driver neuville  = new Driver("Thierry Neuville", "Belgium", gravelCar4);

        // Register drivers 
        ChampionshipManager manager = ChampionshipManager.getInstance();
        manager.registerDriver(ogier);
        manager.registerDriver(rovanpera);
        manager.registerDriver(tanak);
        manager.registerDriver(neuville);

        // RACE 1
        RallyRaceResult race1 = new RallyRaceResult("Rally Finland", "Jyväskylä");
        race1.recordResult(ogier,     1, 25);
        race1.recordResult(tanak,     2, 18);
        race1.recordResult(rovanpera, 3, 15);
        race1.recordResult(neuville,  4, 12);
        manager.addRaceResult(race1);

        // CAR SWITCH 
        ogier.setCar(asphaltCar1);
        rovanpera.setCar(asphaltCar2);
        tanak.setCar(asphaltCar3);
        neuville.setCar(asphaltCar4);

        // RACE 2
        RallyRaceResult race2 = new RallyRaceResult("Monte Carlo Rally", "Monaco");
        race2.recordResult(rovanpera, 1, 25);
        race2.recordResult(neuville,  2, 18);
        race2.recordResult(ogier,     3, 15);
        race2.recordResult(tanak,     4, 12);
        manager.addRaceResult(race2);

        // ===== CHAMPIONSHIP STANDINGS =====
        System.out.println("===== CHAMPIONSHIP STANDINGS =====");
        int rank = 1;
        for (Driver d : ChampionshipManager.getDriverStandings()) {
            System.out.printf("%d. %s (%s): %d points%n",
                    rank++, d.getName(), d.getCountry(), d.getPoints());
        }

        // ===== CHAMPIONSHIP LEADER =====
        System.out.println("\n===== CHAMPIONSHIP LEADER =====");
        Driver leader = ChampionshipManager.getLeadingDriver();
        System.out.printf("%s with %d points%n", leader.getName(), leader.getPoints());

        // ===== CHAMPIONSHIP STATISTICS =====
        System.out.println("\n===== CHAMPIONSHIP STATISTICS =====");
        System.out.println("Total Drivers: " + ChampionshipManager.getTotalDrivers());
        System.out.println("Total Races: "   + ChampionshipManager.getTotalRaces());
        System.out.printf("Average Points Per Driver: %.2f%n",
                ChampionshipStatistics.calculateAveragePointsPerDriver(manager.getDrivers()));
        System.out.println("Most Successful Country: "
                + ChampionshipStatistics.findMostSuccessfulCountry(manager.getDrivers()));
        System.out.println("Total Championship Points: "
                + ChampionshipManager.getTotalChampionshipPoints());

        // ===== RACE RESULTS =====
        System.out.println("\n===== RACE RESULTS =====");
        for (RallyRaceResult race : manager.getRaces()) {
            System.out.println("Race: " + race.getRaceName() + " (" + race.getLocation() + ")");
            int position = 1;
            for (Driver d : race.getResults()) {
                System.out.printf("  Position %d: %s - %d points%n",
                        position++, d.getName(), race.getDriverPoints(d));
            }
        }

        // ===== CAR PERFORMANCE RATINGS =====
        System.out.println("\n===== CAR PERFORMANCE RATINGS =====");

        // Calculate gravel average
        double gravelAvg = (gravelCar1.calculatePerformance() + 
                            gravelCar2.calculatePerformance() + 
                            gravelCar3.calculatePerformance() + 
                            gravelCar4.calculatePerformance()) / 4.0;

        // Calculate asphalt average
        double asphaltAvg = (asphaltCar1.calculatePerformance() + 
                            asphaltCar2.calculatePerformance() + 
                            asphaltCar3.calculatePerformance() + 
                            asphaltCar4.calculatePerformance()) / 4.0;

        System.out.printf("Average Gravel Car Performance: %.1f%n", gravelAvg);
        System.out.printf("Average Asphalt Car Performance: %.1f%n", asphaltAvg);
    }
}