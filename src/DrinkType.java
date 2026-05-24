public enum DrinkType {
    AMERICANO("아메리카노", 3000, true, 2),
    LATTE("라떼", 4000, true, 6),
    ICED_TEA("아이스티", 3500, false, 4);

    private final String name;
    private final int basePrice;
    private final boolean canChooseHot;
    private final int makingTime;

    DrinkType(String name, int basePrice, boolean canChooseHot, int makingTime) {
        this.name = name;
        this.basePrice = basePrice;
        this.canChooseHot = canChooseHot;
        this.makingTime = makingTime;
    }

    public String getName() {
        return name;
    }

    public int getBasePrice() {
        return basePrice;
    }

    public boolean canChooseHot() {
        return canChooseHot;
    }

    public int getMakingTime() {
        return makingTime;
    }
}