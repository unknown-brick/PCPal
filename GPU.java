public class GPU extends Component {
    private int vramGB;
    private int lengthMm;

    public GPU(String name, String brand, double price, int powerDraw, int vramGB, int lengthMm) {
        super(name, brand, price, powerDraw);
        this.vramGB = vramGB;
        this.lengthMm = lengthMm;
    }

    public int getVramGB() {
        return vramGB;
    }

    public int getLengthMm() {
        return lengthMm;
    }

    @Override
    public String getCategory() {
        return "GPU";
    }

    @Override
    public String getSpecs() {
        return String.format("VRAM: %dGB, Length: %dmm", vramGB, lengthMm);
    }

    @Override
    public boolean isCompatibleWith(Component other) {
        if (other instanceof Case pcCase) {
            return this.lengthMm <= pcCase.getMaxGpuLengthMm();
        }
        return true;
    }
}