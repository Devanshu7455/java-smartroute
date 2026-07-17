package model;

public class Road {
    private final Location destination;
    private final double staticDistance;
    private double trafficFactor;

    public Road(Location destination, double staticDistance) {
        this.destination = destination;
        this.staticDistance = staticDistance;
        this.trafficFactor = 1.0;
    }

    public Location getDestination() { return destination; }
    public double getStaticDistance() { return staticDistance; }
    public double getTrafficFactor() { return trafficFactor; }

    public void setTrafficFactor(double trafficFactor) {
        if (trafficFactor < 1.0) trafficFactor = 1.0;
        if (trafficFactor > 5.0) trafficFactor = 5.0;
        this.trafficFactor = trafficFactor;
    }

    public double getDynamicCost() { return staticDistance * trafficFactor; }
}
