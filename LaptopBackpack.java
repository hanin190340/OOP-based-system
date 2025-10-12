public class LaptopBackpack extends LaptopBag {
    boolean dedicatedLaptopCompartment;
    boolean usbChargingPort;
    String weightDistributionSystem;

    public boolean isUsbChargingPort() {
        return usbChargingPort;
    }

    public void setUsbChargingPort(boolean usbChargingPort) {
        this.usbChargingPort = usbChargingPort;
    }

    public boolean isDedicatedLaptopCompartment() {
        return dedicatedLaptopCompartment;
    }

    public void setDedicatedLaptopCompartment(boolean dedicatedLaptopCompartment) {
        this.dedicatedLaptopCompartment = dedicatedLaptopCompartment;
    }

    public String getWeightDistributionSystem() {
        return weightDistributionSystem;
    }

    public void setWeightDistributionSystem(String weightDistributionSystem) {
        this.weightDistributionSystem = weightDistributionSystem;
    }


}
