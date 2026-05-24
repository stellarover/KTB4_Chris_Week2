public enum Temperature {
    HOT("HOT"),
    ICE("ICE");

    private final String label;

    Temperature(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}