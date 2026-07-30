import java.util.*;

public class DijkstraShortestPath {

    private final Map<String, Map<String, Integer>> roadNetwork = new HashMap<>();

    public DijkstraShortestPath() {

        addRoad("Edinburgh", "Stirling", 50);
        addRoad("Edinburgh", "Glasgow", 70);
        addRoad("Edinburgh", "Perth", 100);
        addRoad("Stirling", "Perth", 40);
        addRoad("Perth", "Dundee", 60);
        addRoad("Glasgow", "Stirling", 50);
    }

    private void addRoad(String firstCity, String secondCity, int distance) {
        roadNetwork.putIfAbsent(firstCity, new HashMap<>());
        roadNetwork.putIfAbsent(secondCity, new HashMap<>());

        roadNetwork.get(firstCity).put(secondCity, distance);
        roadNetwork.get(secondCity).put(firstCity, distance);
    }

    public void findShortestPath(String sourceCity, String destinationCity) {

        Map<String, Integer> shortestDistances = new HashMap<>();
        Map<String, String> previousCity = new HashMap<>();
        PriorityQueue<CityDistance> citiesToVisit = new PriorityQueue<>(Comparator.comparingInt(city -> city.distance));

        for (String city : roadNetwork.keySet()) {
            shortestDistances.put(city, Integer.MAX_VALUE);
        }
        shortestDistances.put(sourceCity, 0);
        citiesToVisit.offer(new CityDistance(sourceCity, 0));

        while (!citiesToVisit.isEmpty()) {
            CityDistance currentCityData = citiesToVisit.poll();
            String currentCity = currentCityData.city;

            for (Map.Entry<String, Integer> road :
                    roadNetwork.get(currentCity).entrySet()) {

                String neighboringCity = road.getKey();
                int roadDistance = road.getValue();

                int newDistance = shortestDistances.get(currentCity) + roadDistance;

                if (newDistance<shortestDistances.get(neighboringCity)) {

                    shortestDistances.put(neighboringCity, newDistance);
                    previousCity.put(neighboringCity, currentCity);
                    citiesToVisit.offer(new CityDistance(neighboringCity, newDistance));
                }
            }
        }

        List<String> shortestPath = new ArrayList<>();
        String currentCity = destinationCity;

        while (currentCity!=null) {
            shortestPath.add(currentCity);
            currentCity = previousCity.get(currentCity);
        }
        Collections.reverse(shortestPath);

        System.out.print("Shortest Path: ");
        System.out.println(String.join(" - ", shortestPath));
        System.out.println("Total Distance: " + shortestDistances.get(destinationCity));
    }

    private static class CityDistance {
        String city;
        int distance;

        CityDistance(String city, int distance) {
            this.city = city;
            this.distance = distance;
        }
    }

    public static void main(String[] args) {
        DijkstraShortestPath dijkstraShortestPath =
                new DijkstraShortestPath();

        dijkstraShortestPath.findShortestPath(
                "Edinburgh",
                "Dundee"
        );
    }
}

