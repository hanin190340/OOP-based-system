public class ToteBag extends HandBag {
    String material;
    double handleDropLength; // in cm or inches
    String closureType;

    public double getHandleDropLength() {
        return handleDropLength;
    }

    public void setHandleDropLength(double handleDropLength) {
        this.handleDropLength = handleDropLength;
    }

    public String getMaterial() {
        return material;
    }

    public void setMaterial(String material) {
        this.material = material;
    }

    public String getClosureType() {
        return closureType;
    }

    public void setClosureType(String closureType) {
        this.closureType = closureType;
    }


}
