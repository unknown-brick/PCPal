public class Motherboard extends Component {
    private String socket;
    private String ramType; // for stuff like DDR4 or DDR5
    private String formFactor; // examples are: Micro-ATX, ATX

    public Motherboard(String name, String brand, double price, int powerDraw,
                       String socket, String ramType, String formFactor) {
        super(name, brand, price, powerDraw);
        this.socket = socket;
        this.ramType = ramType;
        this.formFactor = formFactor;
    }

    public String getSocket() {
        return socket;
    }

    public String getRamType() {
        return ramType;
    }

    public String getFormFactor() {
        return formFactor;
    }

    @Override
    public String getCategory() {
        return "Motherboard";
    }

    @Override
    public String getSpecs() {
        return String.format("Socket: %s, RAM: %s, Form Factor: %s", socket, ramType, formFactor);
    }

    @Override
    public boolean isCompatibleWith(Component other) {
        if (other instanceof CPU cpu) {
            return this.socket.equalsIgnoreCase(cpu.getSocket());
        }
        if (other instanceof RAM ram) {
            return this.ramType.equalsIgnoreCase(ram.getType());
        }
        if (other instanceof Case pcCase) {
            return pcCase.isFormFactorSupported(this.formFactor);
        }
        return true;
    }
}