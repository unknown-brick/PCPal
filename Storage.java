public class Storage extends Component {
    private String interfaceType; // these are for stuff like: NVMe PCIe 4.0, SATA III
    private int capacityGB;

    public Storage(String name, String brand, double price, int powerDraw, String interfaceType, int capacityGB) {
        super(name, brand, price, powerDraw);
        this.interfaceType = interfaceType;
        this.capacityGB = capacityGB;
    }

    public String getInterfaceType() {
        return interfaceType;
    }

    public int getCapacityGB() {
        return capacityGB;
    }

    @Override
    public String getCategory() {
        return "Storage";
    }

    @Override
    public String getSpecs() {
        return String.format("Interface: %s, Capacity: %dGB", interfaceType, capacityGB);
    }

    @Override
    public boolean isCompatibleWith(Component other) {
        return true;
    }
}