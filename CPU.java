public class CPU extends Component {
    private String socket;
    private int cores;

    public CPU(String name, String brand, double price, int powerDraw, String socket, int cores) {
        super(name, brand, price, powerDraw);
        this.socket = socket;
        this.cores = cores;
    }

    public String getSocket() {
        return socket;
    }

    public int getCores() {
        return cores;
    }

    @Override
    public String getCategory() {
        return "CPU";
    }

    @Override
    public String getSpecs() {
        return String.format("Socket: %s, Cores: %d", socket, cores);
    }

    @Override
    public boolean isCompatibleWith(Component other) {
        if (other instanceof Motherboard mobo) {
            return this.socket.equalsIgnoreCase(mobo.getSocket());
        }
        return true;
    }
}