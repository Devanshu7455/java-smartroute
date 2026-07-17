package algorithm;

import model.Location;
import model.NavigationGraph;
import model.Road;
import java.util.*;

public class DijkstraRouter {
    private static class PathNode implements Comparable<PathNode> {
        final Location location;
        final double accumulatedCost;

        PathNode(Location location, double accumulatedCost) {
            this.location = location;
            this.accumulatedCost = accumulatedCost;
        }

        @Override
        public int compareTo(PathNode other) {
            return Double.compare(this.accumulatedCost, other.accumulatedCost);
        }
    }

    public static List<Location> findShortestPath(NavigationGraph graph, Location start, Location end) {
        if (start == null || end == null) return Collections.emptyList();

        Map<Location, Double> shortestCosts = new HashMap<>();
        Map<Location, Location> parentMap = new HashMap<>();
        PriorityQueue<PathNode> minHeap = new PriorityQueue<>();

        shortestCosts.put(start, 0.0);
        minHeap.add(new PathNode(start, 0.0));

        while (!minHeap.isEmpty()) {
            PathNode current = minHeap.poll();
            Location u = current.location;

            if (u.equals(end)) break;

            if (current.accumulatedCost > shortestCosts.getOrDefault(u, Double.MAX_VALUE)) continue;

            for (Road road : graph.getConnectedRoads(u)) {
                Location v = road.getDestination();
                double weight = road.getDynamicCost();
                double newCost = shortestCosts.get(u) + weight;

                if (newCost < shortestCosts.getOrDefault(v, Double.MAX_VALUE)) {
                    shortestCosts.put(v, newCost);
                    parentMap.put(v, u);
                    minHeap.add(new PathNode(v, newCost));
                }
            }
        }

        List<Location> path = new LinkedList<>();
        Location curr = end;
        while (curr != null) {
            path.add(0, curr);
            curr = parentMap.get(curr);
        }

        return (path.isEmpty() || !path.get(0).equals(start)) ? Collections.emptyList() : path;
    }

    public static double calculatePathCost(NavigationGraph graph, List<Location> path) {
        if (path == null || path.size() < 2) return 0.0;
        double totalCost = 0.0;

        for (int i = 0; i < path.size() - 1; i++) {
            Location u = path.get(i);
            Location v = path.get(i + 1);
            boolean linkFound = false;

            for (Road road : graph.getConnectedRoads(u)) {
                if (road.getDestination().equals(v)) {
                    totalCost += road.getDynamicCost();
                    linkFound = true;
                    break;
                }
            }
            if (!linkFound) return Double.MAX_VALUE;
        }
        return totalCost;
    }
}
