public abstract class Component {
    private String name;
    private String brand;
    private double price;
    private int powerDraw; // in watts

    public Component(String name, String brand, double price, int powerDraw) {
        setName(name);
        setBrand(brand);
        setPrice(price);
        setPowerDraw(powerDraw);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Component name cannot be empty.");
        }
        this.name = name.trim();
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        if (brand == null || brand.isBlank()) {
            throw new IllegalArgumentException("Component brand cannot be empty.");
        }
        this.brand = brand.trim();
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (price < 0) {
            throw new IllegalArgumentException("Price cannot be negative.");
        }
        this.price = price;
    }

    public int getPowerDraw() {
        return powerDraw;
    }

    public void setPowerDraw(int powerDraw) {
        if (powerDraw < 0) {
            throw new IllegalArgumentException("Power draw cannot be negative.");
        }
        this.powerDraw = powerDraw;
    }

    public abstract String getCategory();

    public abstract String getSpecs();

    public abstract boolean isCompatibleWith(Component other);

    @Override
    public String toString() {
        return String.format("[%s] %s %s - $%.2f (%dW) | %s",
                getCategory(), brand, name, price, powerDraw, getSpecs());
    }
}