package model;

import java.util.*;

public class NavigationGraph {
    private final Map<Location, List<Road>> adjacencyList = new HashMap<>();
    private final Map<String, Location> locationRegistry = new HashMap<>();

    public void addLocation(String id, String name) {
        Location location = new Location(id, name);
        adjacencyList.putIfAbsent(location, new ArrayList<>());
        locationRegistry.put(id, location);
    }

    public Location getLocation(String id) { return locationRegistry.get(id); }
    public Collection<Location> getAllLocations() { return locationRegistry.values(); }

    public void addRoad(String sourceId, String destId, double distance) {
        Location src = locationRegistry.get(sourceId);
        Location dest = locationRegistry.get(destId);
        if (src != null && dest != null) {
            adjacencyList.get(src).add(new Road(dest, distance));
            adjacencyList.get(dest).add(new Road(src, distance));
        }
    }

    public List<Road> getConnectedRoads(Location location) {
        return adjacencyList.getOrDefault(location, Collections.emptyList());
    }

    public boolean updateTraffic(String sourceId, String destId, double trafficFactor) {
        Location src = locationRegistry.get(sourceId);
        Location dest = locationRegistry.get(destId);
        if (src == null || dest == null) return false;

        boolean updated = false;
        for (Road road : adjacencyList.getOrDefault(src, Collections.emptyList())) {
            if (road.getDestination().equals(dest)) {
                road.setTrafficFactor(trafficFactor);
                updated = true;
            }
        }
        for (Road road : adjacencyList.getOrDefault(dest, Collections.emptyList())) {
            if (road.getDestination().equals(src)) {
                road.setTrafficFactor(trafficFactor);
                updated = true;
            }
        }
        return updated;
    }
}
