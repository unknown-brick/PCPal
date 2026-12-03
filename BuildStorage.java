import java.io.*;

public class BuildStorage {
    private String filePath;

    public BuildStorage(String filePath) {
        this.filePath = filePath;
    }

    public String getFilePath() {
        return filePath;
    }

    public void setFilePath(String filePath) {
        this.filePath = filePath;
    }

    public void saveBuild(Build b) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            for (Component c : b.getParts()) {
                if (c instanceof CPU cpu) {
                    writer.write(String.join("|", "CPU", cpu.getName(), cpu.getBrand(),
                            String.valueOf(cpu.getPrice()), String.valueOf(cpu.getPowerDraw()),
                            cpu.getSocket(), String.valueOf(cpu.getCores())));
                } else if (c instanceof Motherboard mobo) {
                    writer.write(String.join("|", "MOTHERBOARD", mobo.getName(), mobo.getBrand(),
                            String.valueOf(mobo.getPrice()), String.valueOf(mobo.getPowerDraw()),
                            mobo.getSocket(), mobo.getRamType(), mobo.getFormFactor()));
                } else if (c instanceof RAM ram) {
                    writer.write(String.join("|", "RAM", ram.getName(), ram.getBrand(),
                            String.valueOf(ram.getPrice()), String.valueOf(ram.getPowerDraw()),
                            ram.getType(), String.valueOf(ram.getSizeGB())));
                } else if (c instanceof GPU gpu) {
                    writer.write(String.join("|", "GPU", gpu.getName(), gpu.getBrand(),
                            String.valueOf(gpu.getPrice()), String.valueOf(gpu.getPowerDraw()),
                            String.valueOf(gpu.getVramGB()), String.valueOf(gpu.getLengthMm())));
                } else if (c instanceof PSU psu) {
                    writer.write(String.join("|", "PSU", psu.getName(), psu.getBrand(),
                            String.valueOf(psu.getPrice()), String.valueOf(psu.getPowerDraw()),
                            String.valueOf(psu.getWattage())));
                } else if (c instanceof Storage st) {
                    writer.write(String.join("|", "STORAGE", st.getName(), st.getBrand(),
                            String.valueOf(st.getPrice()), String.valueOf(st.getPowerDraw()),
                            st.getInterfaceType(), String.valueOf(st.getCapacityGB())));
                } else if (c instanceof Case pcCase) {
                    writer.write(String.join("|", "CASE", pcCase.getName(), pcCase.getBrand(),
                            String.valueOf(pcCase.getPrice()), String.valueOf(pcCase.getPowerDraw()),
                            pcCase.getFormFactor(), String.valueOf(pcCase.getMaxGpuLengthMm())));
                }
                writer.newLine();
            }
        }
    }

    public Build loadBuild() throws IOException {
        File file = new File(filePath);
        if (!file.exists()) {
            throw new FileNotFoundException("Saved build file not found at: " + filePath);
        }

        Build loaded = new Build();
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.isBlank()) continue;
                String[] tokens = line.split("\\|");
                String type = tokens[0];

                switch (type) {
                    case "CPU" -> loaded.addPart(new CPU(
                            tokens[1], tokens[2], Double.parseDouble(tokens[3]),
                            Integer.parseInt(tokens[4]), tokens[5], Integer.parseInt(tokens[6])));
                    case "MOTHERBOARD" -> loaded.addPart(new Motherboard(
                            tokens[1], tokens[2], Double.parseDouble(tokens[3]),
                            Integer.parseInt(tokens[4]), tokens[5], tokens[6], tokens[7]));
                    case "RAM" -> loaded.addPart(new RAM(
                            tokens[1], tokens[2], Double.parseDouble(tokens[3]),
                            Integer.parseInt(tokens[4]), tokens[5], Integer.parseInt(tokens[6])));
                    case "GPU" -> loaded.addPart(new GPU(
                            tokens[1], tokens[2], Double.parseDouble(tokens[3]),
                            Integer.parseInt(tokens[4]), Integer.parseInt(tokens[5]), Integer.parseInt(tokens[6])));
                    case "PSU" -> loaded.addPart(new PSU(
                            tokens[1], tokens[2], Double.parseDouble(tokens[3]),
                            Integer.parseInt(tokens[4]), Integer.parseInt(tokens[5])));
                    case "STORAGE" -> loaded.addPart(new Storage(
                            tokens[1], tokens[2], Double.parseDouble(tokens[3]),
                            Integer.parseInt(tokens[4]), tokens[5], Integer.parseInt(tokens[6])));
                    case "CASE" -> loaded.addPart(new Case(
                            tokens[1], tokens[2], Double.parseDouble(tokens[3]),
                            Integer.parseInt(tokens[4]), tokens[5], Integer.parseInt(tokens[6])));
                    default -> throw new IOException("Unknown component type in save file: " + type);
                }
            }
        }
        return loaded;
    }
}