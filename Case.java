public class Case extends Component {
    private String formFactor; // examples are: Mini-ITX, Micro-ATX, ATX
    private int maxGpuLengthMm;

    public Case(String name, String brand, double price, int powerDraw, String formFactor, int maxGpuLengthMm) {
        super(name, brand, price, powerDraw);
        this.formFactor = formFactor;
        this.maxGpuLengthMm = maxGpuLengthMm;
    }

    public String getFormFactor() {
        return formFactor;
    }

    public int getMaxGpuLengthMm() {
        return maxGpuLengthMm;
    }

    @Override
    public String getCategory() {
        return "Case";
    }

    @Override
    public String getSpecs() {
        return String.format("Form Factor: %s, Max GPU Length: %dmm", formFactor, maxGpuLengthMm);
    }

    public boolean isFormFactorSupported(String moboFormFactor) {
        if ("ATX".equalsIgnoreCase(this.formFactor)) {
            return "ATX".equalsIgnoreCase(moboFormFactor)
                    || "Micro-ATX".equalsIgnoreCase(moboFormFactor)
                    || "Mini-ITX".equalsIgnoreCase(moboFormFactor);
        }
        if ("Micro-ATX".equalsIgnoreCase(this.formFactor)) {
            return "Micro-ATX".equalsIgnoreCase(moboFormFactor)
                    || "Mini-ITX".equalsIgnoreCase(moboFormFactor);
        }
        if ("Mini-ITX".equalsIgnoreCase(this.formFactor)) {
            return "Mini-ITX".equalsIgnoreCase(moboFormFactor);
        }
        return true;
    }

    @Override
    public boolean isCompatibleWith(Component other) {
        if (other instanceof Motherboard mobo) {
            return isFormFactorSupported(mobo.getFormFactor());
        }
        if (other instanceof GPU gpu) {
            return gpu.getLengthMm() <= this.maxGpuLengthMm;
        }
        return true;
    }
}