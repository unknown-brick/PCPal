import java.util.ArrayList;

public class Build {
    private ArrayList<Component> parts;

    public Build() {
        this.parts = new ArrayList<>();
    }

    public void addPart(Component c) {
        if (c == null) {
            throw new IllegalArgumentException("Cannot add a null component.");
        }
        parts.removeIf(existing -> existing.getCategory().equalsIgnoreCase(c.getCategory()));
        parts.add(c);
    }

    public Component getByCategory(String category) {
        if (category == null) {
            return null;
        }
        for (Component p : parts) {
            if (p.getCategory().equalsIgnoreCase(category)) {
                return p;
            }
        }
        return null;
    }

    public ArrayList<Component> getParts() {
        return new ArrayList<>(parts);
    }

    public double getTotalPrice() {
        double total = 0.0;
        for (Component p : parts) {
            total += p.getPrice();
        }
        return total;
    }

    public int getTotalPowerDraw() {
        int totalWatts = 0;
        for (Component p : parts) {
            totalWatts += p.getPowerDraw();
        }
        return totalWatts;
    }

    public boolean checkCompatibility() throws IncompatibleComponentException {
        ArrayList<String> issues = new ArrayList<>();

        CPU cpu = null;
        Motherboard mobo = null;
        RAM ram = null;
        GPU gpu = null;
        PSU psu = null;
        Case pcCase = null;

        for (Component p : parts) {
            if (p instanceof CPU c) cpu = c;
            else if (p instanceof Motherboard m) mobo = m;
            else if (p instanceof RAM r) ram = r;
            else if (p instanceof GPU g) gpu = g;
            else if (p instanceof PSU s) psu = s;
            else if (p instanceof Case k) pcCase = k;
        }

        if (cpu != null && mobo != null && !cpu.isCompatibleWith(mobo)) {
            issues.add(String.format("Socket mismatch: CPU '%s' requires '%s', but Motherboard '%s' uses '%s'.",
                    cpu.getName(), cpu.getSocket(), mobo.getName(), mobo.getSocket()));
        }

        if (ram != null && mobo != null && !ram.isCompatibleWith(mobo)) {
            issues.add(String.format("RAM type mismatch: RAM '%s' is %s, but Motherboard '%s' supports %s.",
                    ram.getName(), ram.getType(), mobo.getName(), mobo.getRamType()));
        }

        if (pcCase != null && mobo != null && !pcCase.isCompatibleWith(mobo)) {
            issues.add(String.format("Form factor mismatch: Case '%s' (%s) does not support Motherboard '%s' (%s).",
                    pcCase.getName(), pcCase.getFormFactor(), mobo.getName(), mobo.getFormFactor()));
        }

        if (pcCase != null && gpu != null && !pcCase.isCompatibleWith(gpu)) {
            issues.add(String.format("GPU clearance issue: GPU '%s' is %dmm long, but Case '%s' only supports up to %dmm.",
                    gpu.getName(), gpu.getLengthMm(), pcCase.getName(), pcCase.getMaxGpuLengthMm()));
        }

        int totalDraw = getTotalPowerDraw();
        if (psu != null && totalDraw > psu.getWattage()) {
            issues.add(String.format("Insufficient PSU wattage: Build draws %dW, but PSU '%s' only provides %dW.",
                    totalDraw, psu.getName(), psu.getWattage()));
        }

        if (!issues.isEmpty()) {
            throw new IncompatibleComponentException(String.join("\n- ", issues));
        }

        return true;
    }
}