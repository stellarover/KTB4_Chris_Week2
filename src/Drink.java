public class Drink {
	private final DrinkType type;
    private final Temperature temperature;
    private final Size size;
    private final Option option;
    
    public Drink(DrinkType type, Temperature temperature, Size size, Option option) {
        this.type = type;
        this.temperature = temperature;
        this.size = size;
        this.option = option;
    }

    public String getName() {
        return type.getName();
    }

    public Temperature getTemperature() {
        return temperature;
    }

    public Size getSize() {
        return size;
    }

    public Option getOption() {
        return option;
    }

    public int getTotalPrice() {
        return type.getBasePrice() + size.getExtraPrice() + option.getExtraPrice();
    }

    public int getMakingTime() {
        return type.getMakingTime();
    }
}
