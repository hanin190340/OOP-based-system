class HandBag extends Bag  {
    private String material;          // e.g., "Leather", "Canvas"
    private String size;              // e.g., "Small", "Large"
    private Integer id;

    public boolean isHasInnerPocket() {
        return hasInnerPocket;
    }

    public void setHasInnerPocket(boolean hasInnerPocket) {
        this.hasInnerPocket = hasInnerPocket;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public String getMaterial() {
        return material;
    }

    public void setMaterial(String material) {
        this.material = material;
    }

    private boolean hasInnerPocket;  // Has zipped inner pocket

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }
}
