public class RAM extends Component {
    private String type; // again stuff like DDR4 or DDR5
    private int sizeGB;

    public RAM(String name, String brand, double price, int powerDraw, String type, int sizeGB) {
        super(name, brand, price, powerDraw);
        this.type = type;
        this.sizeGB = sizeGB;
    }

    public String getType() {
        return type;
    }

    public int getSizeGB() {
        return sizeGB;
    }

    @Override
    public String getCategory() {
        return "RAM";
    }

    @Override
    public String getSpecs() {
        return String.format("Type: %s, Capacity: %dGB", type, sizeGB);
    }

    @Override
    public boolean isCompatibleWith(Component other) {
        if (other instanceof Motherboard mobo) {
            return this.type.equalsIgnoreCase(mobo.getRamType());
        }
        return true;
    }
}