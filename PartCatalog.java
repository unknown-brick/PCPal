import java.util.ArrayList;

public class PartCatalog {
    private ArrayList<Component> components;

    public PartCatalog() {
        this.components = new ArrayList<>();
        loadParts();
    }

    public void loadParts() {
        components.clear();

        // ==================== CPUs ====================
        components.add(new CPU("Ryzen 5 5500", "AMD", 89.99, 65, "AM4", 6));
        components.add(new CPU("Core i3-14100F", "Intel", 109.99, 58, "LGA1700", 4));
        components.add(new CPU("Ryzen 5 5600X", "AMD", 134.99, 65, "AM4", 6));
        components.add(new CPU("Ryzen 5 7600", "AMD", 184.99, 65, "AM5", 6));
        components.add(new CPU("Ryzen 5 9600X", "AMD", 219.99, 65, "AM5", 6));
        components.add(new CPU("Core i5-14600K", "Intel", 249.99, 125, "LGA1700", 14));
        components.add(new CPU("Core Ultra 5 245K", "Intel", 269.99, 125, "LGA1851", 14));
        components.add(new CPU("Ryzen 7 7800X3D", "AMD", 379.99, 120, "AM5", 8));
        components.add(new CPU("Ryzen 7 9800X3D", "AMD", 479.99, 120, "AM5", 8));
        components.add(new CPU("Core Ultra 7 265K", "Intel", 389.99, 125, "LGA1851", 20));
        components.add(new CPU("Ryzen 9 9950X3D", "AMD", 679.99, 170, "AM5", 16));
        components.add(new CPU("Core Ultra 9 285K", "Intel", 589.99, 125, "LGA1851", 24));

        // ==================== MOTHERBOARDS ====================
        components.add(new Motherboard("A520M-A PRO", "MSI", 69.99, 30, "AM4", "DDR4", "Micro-ATX"));
        components.add(new Motherboard("H610M-E D4", "ASUS", 79.99, 30, "LGA1700", "DDR4", "Micro-ATX"));
        components.add(new Motherboard("B550M Pro4", "ASRock", 109.99, 35, "AM4", "DDR4", "Micro-ATX"));
        components.add(new Motherboard("B650M Pro RS WiFi", "ASRock", 149.99, 40, "AM5", "DDR5", "Micro-ATX"));
        components.add(new Motherboard("B760M DS3H DDR4", "Gigabyte", 119.99, 40, "LGA1700", "DDR4", "Micro-ATX"));
        components.add(new Motherboard("B860M AORUS Elite", "Gigabyte", 189.99, 45, "LGA1851", "DDR5", "Micro-ATX"));
        components.add(new Motherboard("MAG B850 Tomahawk MAX WiFi", "MSI", 229.99, 50, "AM5", "DDR5", "ATX"));
        components.add(new Motherboard("Z790 AORUS Elite AX", "Gigabyte", 249.99, 55, "LGA1700", "DDR5", "ATX"));
        components.add(new Motherboard("Z890 Pro RS", "ASRock", 219.99, 50, "LGA1851", "DDR5", "ATX"));
        components.add(new Motherboard("ROG Crosshair X870E Hero", "ASUS", 599.99, 65, "AM5", "DDR5", "ATX"));
        components.add(new Motherboard("ROG Maximus Z890 Hero", "ASUS", 649.99, 65, "LGA1851", "DDR5", "ATX"));

        // ==================== RAM ====================
        components.add(new RAM("Vengeance LPX 16GB (2x8GB) 3200MHz", "Corsair", 42.99, 8, "DDR4", 16));
        components.add(new RAM("Ripjaws V 32GB (2x16GB) 3600MHz", "G.Skill", 64.99, 10, "DDR4", 32));
        components.add(new RAM("Vulcan 16GB (2x8GB) 5600MHz", "TeamGroup", 59.99, 10, "DDR5", 16));
        components.add(new RAM("Vengeance 32GB (2x16GB) 6000MHz CL30", "Corsair", 109.99, 14, "DDR5", 32));
        components.add(new RAM("Trident Z5 Neo RGB 32GB (2x16GB) 6400MHz", "G.Skill", 134.99, 16, "DDR5", 32));
        components.add(new RAM("Dominator Titanium 64GB (2x32GB) 6400MHz", "Corsair", 249.99, 20, "DDR5", 64));
        components.add(new RAM("Trident Z5 RGB 96GB (2x48GB) 6800MHz", "G.Skill", 379.99, 25, "DDR5", 96));

        // ==================== GPUs ====================
        components.add(new GPU("Radeon RX 7600 8GB", "AMD", 249.99, 165, 8, 241));
        components.add(new GPU("Arc B580 12GB", "Intel", 259.99, 190, 12, 272));
        components.add(new GPU("GeForce RTX 4060 Ti 8GB", "NVIDIA", 379.99, 160, 8, 244));
        components.add(new GPU("Radeon RX 9060 XT 16GB", "AMD", 399.99, 180, 16, 267));
        components.add(new GPU("GeForce RTX 5070 12GB", "NVIDIA", 549.99, 250, 12, 242));
        components.add(new GPU("Radeon RX 9070 16GB", "AMD", 549.99, 220, 16, 280));
        components.add(new GPU("Radeon RX 9070 XT 16GB", "AMD", 649.99, 304, 16, 304));
        components.add(new GPU("GeForce RTX 5070 Ti 16GB", "NVIDIA", 749.99, 300, 16, 304));
        components.add(new GPU("GeForce RTX 5080 16GB", "NVIDIA", 999.99, 360, 16, 304));
        components.add(new GPU("GeForce RTX 5090 32GB", "NVIDIA", 1999.99, 575, 32, 336));

        // ==================== PSUs ====================
        components.add(new PSU("Smart 500W 80+ White", "Thermaltake", 44.99, 0, 500));
        components.add(new PSU("CX650 650W 80+ Bronze", "Corsair", 64.99, 0, 650));
        components.add(new PSU("RM750e 750W 80+ Gold ATX 3.1", "Corsair", 99.99, 0, 750));
        components.add(new PSU("TUF Gaming 850W 80+ Gold", "ASUS", 119.99, 0, 850));
        components.add(new PSU("Focus GX-850 850W 80+ Gold ATX 3.0", "Seasonic", 139.99, 0, 850));
        components.add(new PSU("ROG Strix 1000W 80+ Platinum", "ASUS", 199.99, 0, 1000));
        components.add(new PSU("HX1200i 1200W 80+ Platinum", "Corsair", 259.99, 0, 1200));
        components.add(new PSU("Dark Power Pro 13 1600W 80+ Titanium", "be quiet!", 449.99, 0, 1600));

        // ==================== STORAGE ====================
        components.add(new Storage("NV2 1TB M.2 NVMe", "Kingston", 59.99, 5, "NVMe PCIe 4.0", 1000));
        components.add(new Storage("990 EVO 2TB NVMe SSD", "Samsung", 129.99, 6, "NVMe PCIe 4.0/5.0", 2000));
        components.add(new Storage("SN850X 4TB NVMe SSD", "WD_BLACK", 259.99, 8, "NVMe PCIe 4.0", 4000));
        components.add(new Storage("MX500 1TB 2.5\" SSD", "Crucial", 64.99, 4, "SATA III", 1000));

        // ==================== CASES ====================
        components.add(new Case("H5 Flow Compact ATX", "NZXT", 84.99, 5, "ATX", 365));
        components.add(new Case("Pop Mini Air Micro-ATX", "Fractal Design", 89.99, 5, "Micro-ATX", 365));
        components.add(new Case("O11 Dynamic EVO RGB", "Lian Li", 159.99, 8, "ATX", 455));
    }

    public ArrayList<Component> getByCategory(String category) {
        ArrayList<Component> filtered = new ArrayList<>();
        for (Component c : components) {
            if (c.getCategory().equalsIgnoreCase(category)) {
                filtered.add(c);
            }
        }
        return filtered;
    }

    public ArrayList<Component> getAllComponents() {
        return new ArrayList<>(components);
    }

    public Component findExactMatch(String input) {
        if (input == null || input.isBlank()) {
            return null;
        }
        String cleaned = input.trim().toLowerCase();

        for (Component c : components) {
            String fullName = (c.getBrand() + " " + c.getName()).toLowerCase();
            if (c.getName().toLowerCase().equals(cleaned) || fullName.equals(cleaned)) {
                return c;
            }
        }
        return null;
    }

    public Component findClosestMatch(String input) {
        if (input == null || input.isBlank() || components.isEmpty()) {
            return null;
        }
        String cleaned = input.trim().toLowerCase();

        Component bestMatch = null;
        int bestScore = Integer.MAX_VALUE;

        for (Component c : components) {
            String fullName = (c.getBrand() + " " + c.getName()).toLowerCase();
            int distName = levenshteinDistance(cleaned, c.getName().toLowerCase());
            int distFull = levenshteinDistance(cleaned, fullName);
            int score = Math.min(distName, distFull);

            if (c.getName().toLowerCase().contains(cleaned) || fullName.contains(cleaned)) {
                score = Math.max(0, score - 4);
            }

            if (score < bestScore) {
                bestScore = score;
                bestMatch = c;
            }
        }

        int threshold = Math.max(4, cleaned.length() / 2 + 2);
        return bestScore <= threshold ? bestMatch : null;
    }

    private int levenshteinDistance(String a, String b) {
        int[][] dp = new int[a.length() + 1][b.length() + 1];

        for (int i = 0; i <= a.length(); i++) {
            dp[i][0] = i;
        }
        for (int j = 0; j <= b.length(); j++) {
            dp[0][j] = j;
        }

        for (int i = 1; i <= a.length(); i++) {
            for (int j = 1; j <= b.length(); j++) {
                int cost = (a.charAt(i - 1) == b.charAt(j - 1)) ? 0 : 1;
                dp[i][j] = Math.min(
                        Math.min(dp[i - 1][j] + 1, dp[i][j - 1] + 1),
                        dp[i - 1][j - 1] + cost
                );
            }
        }
        return dp[a.length()][b.length()];
    }
}