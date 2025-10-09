class TravelBackpack extends Bag {
    private int capacityInLiters;       // e.g., 40
    private boolean hasWaterResistance; // Rain-safe
    private int numberOfCompartments;// e.g., 5


    public int getNumberOfCompartments() {
        return numberOfCompartments;
    }

    public void setNumberOfCompartments(int numberOfCompartments) {
        this.numberOfCompartments = numberOfCompartments;
    }

    public boolean isHasWaterResistance() {
        return hasWaterResistance;
    }

    public void setHasWaterResistance(boolean hasWaterResistance) {
        this.hasWaterResistance = hasWaterResistance;
    }

    public int getCapacityInLiters() {
        return capacityInLiters;
    }

    public void setCapacityInLiters(int capacityInLiters) {
        this.capacityInLiters = capacityInLiters;
    }


}
