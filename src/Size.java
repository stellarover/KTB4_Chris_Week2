public enum Size {
    SMALL("Small", 0),
    REGULAR("Regular", 500),
    LARGE("Large", 1000);

    private final String label;
    private final int extraPrice;

    Size(String label, int extraPrice) {
        this.label = label;
        this.extraPrice = extraPrice;
    }

    public String getLabel() {
        return label;
    }

    public int getExtraPrice() {
        return extraPrice;
    }
}