public class HikingBackpack extends TravelBag {
    String internalFrameSystem;
    boolean hydrationReservoirCompatibility;
    int volumeInLiters;

    public boolean isHydrationReservoirCompatibility() {
        return hydrationReservoirCompatibility;
    }

    public void setHydrationReservoirCompatibility(boolean hydrationReservoirCompatibility) {
        this.hydrationReservoirCompatibility = hydrationReservoirCompatibility;
    }

    public String getInternalFrameSystem() {
        return internalFrameSystem;
    }

    public void setInternalFrameSystem(String internalFrameSystem) {
        this.internalFrameSystem = internalFrameSystem;
    }

    public int getVolumeInLiters() {
        return volumeInLiters;
    }

    public void setVolumeInLiters(int volumeInLiters) {
        this.volumeInLiters = volumeInLiters;
    }


}
