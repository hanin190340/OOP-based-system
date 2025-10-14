public class CarryOnBackpack extends TravelBag {
    String airlineComplianceDimensions; // e.g., "22x14x9 in"
    boolean tsaFriendlyLaptopCompartment;
    boolean stowableShoulderStraps;

    public boolean isStowableShoulderStraps() {
        return stowableShoulderStraps;
    }

    public void setStowableShoulderStraps(boolean stowableShoulderStraps) {
        this.stowableShoulderStraps = stowableShoulderStraps;
    }

    public boolean isTsaFriendlyLaptopCompartment() {
        return tsaFriendlyLaptopCompartment;
    }

    public void setTsaFriendlyLaptopCompartment(boolean tsaFriendlyLaptopCompartment) {
        this.tsaFriendlyLaptopCompartment = tsaFriendlyLaptopCompartment;
    }

    public String getAirlineComplianceDimensions() {
        return airlineComplianceDimensions;
    }

    public void setAirlineComplianceDimensions(String airlineComplianceDimensions) {
        this.airlineComplianceDimensions = airlineComplianceDimensions;
    }


}
