import java.util.*;

public class AQIMonitoringSystem {

    // Simple Station class
    static class Station {
        String name;
        double pm25;

        public Station(String name, double pm25) {
            this.name = name;
            this.pm25 = pm25;
        }

        // AQI Calculation based on PM2.5 standard breakpoints
        public int calculateAQI() {
            if (pm25 <= 12.0) return (int) ((50.0 / 12.0) * pm25);
            if (pm25 <= 35.4) return (int) (((100 - 51) / (35.4 - 12.1)) * (pm25 - 12.1) + 51);
            if (pm25 <= 55.4) return (int) (((150 - 101) / (55.4 - 35.5)) * (pm25 - 35.5) + 101);
            if (pm25 <= 150.4) return (int) (((200 - 151) / (150.4 - 55.5)) * (pm25 - 55.5) + 151);
            if (pm25 <= 250.4) return (int) (((300 - 201) / (250.4 - 150.5)) * (pm25 - 150.5) + 201);
            return (int) (((500 - 301) / (500.4 - 250.5)) * (pm25 - 250.5) + 301);
        }

        public String getCategory(int aqi) {
            if (aqi <= 50) return "Good";
            if (aqi <= 100) return "Moderate";
            if (aqi <= 150) return "Unhealthy for Sensitive Groups";
            if (aqi <= 200) return "Unhealthy";
            if (aqi <= 300) return "Very Unhealthy";
            return "Hazardous";
        }
    }

    private static final List<Station> stations = new ArrayList<>();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        // Initialize sample stations
        stations.add(new Station("Downtown High-Traffic Zone", 42.5));
        stations.add(new Station("Industrial Park B", 165.0));
        stations.add(new Station("Suburban Residential Area", 8.2));

        while (true) {
            System.out.println("\n--- AIR QUALITY MONITORING SYSTEM ---");
            System.out.println("1. View Current AQI Status");
            System.out.println("2. View Mitigation Strategies");
            System.out.println("3. Add / Update Station");
            System.out.println("4. Run Sensor Simulation");
            System.out.println("5. Exit");
            System.out.print("Select an option (1-5): ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // Clear newline

            if (choice == 1) {
                displayAQIStatus();
            } else if (choice == 2) {
                displayMitigation();
            } else if (choice == 3) {
                addOrUpdateStation();
            } else if (choice == 4) {
                simulateSensorData();
            } else if (choice == 5) {
                System.out.println("Exiting system. Goodbye!");
                break;
            } else {
                System.out.println("Invalid option! Try again.");
            }
        }
    }

    private static void displayAQIStatus() {
        System.out.println("\nStation Name | AQI | Category | PM2.5");
        System.out.println("--------------------------------------------------");
        for (Station s : stations) {
            int aqi = s.calculateAQI();
            String category = s.getCategory(aqi);
            System.out.println(s.name + " | " + aqi + " | " + category + " | " + s.pm25);
        }
    }

    private static void displayMitigation() {
        System.out.println("\nSelect a station number:");
        for (int i = 0; i < stations.size(); i++) {
            System.out.println((i + 1) + ". " + stations.get(i).name);
        }
        System.out.print("Choice: ");
        int choice = scanner.nextInt() - 1;

        if (choice >= 0 && choice < stations.size()) {
            Station s = stations.get(choice);
            int aqi = s.calculateAQI();
            String category = s.getCategory(aqi);

            System.out.println("\nLocation: " + s.name);
            System.out.println("AQI: " + aqi + " (" + category + ")");
            System.out.println("Advisory:");

            if (aqi <= 50) {
                System.out.println("- Air quality is good. Ideal for outdoor activities.");
            } else if (aqi <= 100) {
                System.out.println("- Moderate air. Sensitive groups should limit long outdoor activities.");
            } else if (aqi <= 200) {
                System.out.println("- Unhealthy. Wear masks and reduce outdoor exposure.");
            } else {
                System.out.println("- Severe pollution! Stay indoors and use air purifiers.");
            }
        } else {
            System.out.println("Invalid station selected.");
        }
    }

    private static void addOrUpdateStation() {
        System.out.print("Enter Station Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter PM2.5 Concentration: ");
        double pm25 = scanner.nextDouble();

        for (Station s : stations) {
            if (s.name.equalsIgnoreCase(name)) {
                s.pm25 = pm25;
                System.out.println("Station updated successfully!");
                return;
            }
        }

        stations.add(new Station(name, pm25));
        System.out.println("New station added successfully!");
    }

    private static void simulateSensorData() {
        Random rand = new Random();
        for (Station s : stations) {
            s.pm25 = Math.max(2.0, s.pm25 + (rand.nextDouble() * 20 - 10));
        }
        System.out.println("Sensor values updated!");
        displayAQIStatus();
    }
}