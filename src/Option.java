public enum Option {
    SHOT("샷 추가", 500),
    SYRUP("시럽 추가", 300),
    NONE("없음", 0);

    private final String label;
    private final int extraPrice;

    Option(String label, int extraPrice) {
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
