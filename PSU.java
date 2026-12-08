public class PSU extends Component {
    private int wattage;

    public PSU(String name, String brand, double price, int powerDraw, int wattage) {
        super(name, brand, price, powerDraw);
        this.wattage = wattage;
    }

    public int getWattage() {
        return wattage;
    }

    @Override
    public String getCategory() {
        return "PSU";
    }

    @Override
    public String getSpecs() {
        return String.format("Output: %dW", wattage);
    }

    @Override
    public boolean isCompatibleWith(Component other) {
        return true;
    }
}