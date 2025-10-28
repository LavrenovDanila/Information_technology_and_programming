abstract class Gadget {
    private static int totalGadgets = 0;

    private String brand;
    private double price;
    private String model;

    public Gadget() {
        this.brand = "Unknown";
        this.price = 0.0;
        this.model = "Generic";
        totalGadgets++;
    }

    public Gadget(String brand, double price, String model) {
        this.brand = brand;
        this.price = price;
        this.model = model;
        totalGadgets++;
    }

    public String getBrand() { return brand; }
    public void setBrand(String brand) { this.brand = brand; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }

    public static int getTotalGadgets() {
        return totalGadgets;
    }

    public abstract void turnOn();
    public abstract void displayInfo();
}

// Дочерний класс: Часы
class Watch extends Gadget {
    private boolean isWaterproof;
    private String strapMaterial;
    private int batteryLifeHours;

    public Watch() {
        super();
        this.isWaterproof = false;
        this.strapMaterial = "Plastic";
        this.batteryLifeHours = 24;
    }

    public Watch(String brand, double price, String model, boolean isWaterproof, String strapMaterial, int batteryLifeHours) {
        super(brand, price, model);
        this.isWaterproof = isWaterproof;
        this.strapMaterial = strapMaterial;
        this.batteryLifeHours = batteryLifeHours;
    }

    public boolean isWaterproof() { return isWaterproof; }
    public void setWaterproof(boolean waterproof) { isWaterproof = waterproof; }
    public String getStrapMaterial() { return strapMaterial; }
    public void setStrapMaterial(String strapMaterial) { this.strapMaterial = strapMaterial; }
    public int getBatteryLifeHours() { return batteryLifeHours; }
    public void setBatteryLifeHours(int batteryLifeHours) { this.batteryLifeHours = batteryLifeHours; }

    @Override
    public void turnOn() {
        System.out.println("Watch " + getModel() + " is now showing time.");
    }

    @Override
    public void displayInfo() {
        System.out.println("=== Watch Info ===");
        System.out.println("Brand: " + getBrand());
        System.out.println("Model: " + getModel());
        System.out.println("Price: $" + getPrice());
        System.out.println("Waterproof: " + isWaterproof);
        System.out.println("Strap Material: " + strapMaterial);
        System.out.println("Battery Life: " + batteryLifeHours + " hours");
        System.out.println();
    }
}

// Дочерний класс: Смартфон
class Smartphone extends Gadget {
    private int cameraMP;
    private double screenSizeInches;
    private boolean has5G;

    public Smartphone() {
        super();
        this.cameraMP = 12;
        this.screenSizeInches = 6.1;
        this.has5G = false;
    }

    public Smartphone(String brand, double price, String model, int cameraMP, double screenSizeInches, boolean has5G) {
        super(brand, price, model);
        this.cameraMP = cameraMP;
        this.screenSizeInches = screenSizeInches;
        this.has5G = has5G;
    }

    public int getCameraMP() { return cameraMP; }
    public void setCameraMP(int cameraMP) { this.cameraMP = cameraMP; }
    public double getScreenSizeInches() { return screenSizeInches; }
    public void setScreenSizeInches(double screenSizeInches) { this.screenSizeInches = screenSizeInches; }
    public boolean isHas5G() { return has5G; }
    public void setHas5G(boolean has5G) { this.has5G = has5G; }

    @Override
    public void turnOn() {
        System.out.println("Smartphone " + getModel() + " is booting up...");
    }

    @Override
    public void displayInfo() {
        System.out.println("=== Smartphone Info ===");
        System.out.println("Brand: " + getBrand());
        System.out.println("Model: " + getModel());
        System.out.println("Price: $" + getPrice());
        System.out.println("Camera: " + cameraMP + " MP");
        System.out.println("Screen Size: " + screenSizeInches + " inches");
        System.out.println("5G Support: " + (has5G ? "Yes" : "No"));
        System.out.println();
    }
}

// Дочерний класс: Ноутбук
class Laptop extends Gadget {
    private String processor;
    private int ramGB;
    private double weightKg;

    public Laptop() {
        super();
        this.processor = "Intel Core i3";
        this.ramGB = 4;
        this.weightKg = 1.8;
    }

    public Laptop(String brand, double price, String model, String processor, int ramGB, double weightKg) {
        super(brand, price, model);
        this.processor = processor;
        this.ramGB = ramGB;
        this.weightKg = weightKg;
    }

    public String getProcessor() { return processor; }
    public void setProcessor(String processor) { this.processor = processor; }
    public int getRamGB() { return ramGB; }
    public void setRamGB(int ramGB) { this.ramGB = ramGB; }
    public double getWeightKg() { return weightKg; }
    public void setWeightKg(double weightKg) { this.weightKg = weightKg; }

    @Override
    public void turnOn() {
        System.out.println("Laptop " + getModel() + " is starting Windows/macOS/Linux...");
    }

    @Override
    public void displayInfo() {
        System.out.println("=== Laptop Info ===");
        System.out.println("Brand: " + getBrand());
        System.out.println("Model: " + getModel());
        System.out.println("Price: $" + getPrice());
        System.out.println("Processor: " + processor);
        System.out.println("RAM: " + ramGB + " GB");
        System.out.println("Weight: " + weightKg + " kg");
        System.out.println();
    }
}

// Демонстрационный класс
public class GadgetsDemo {
    public static void main(String[] args) {
        Watch appleWatch = new Watch("Apple", 399.99, "Series 11", true, "Silicone", 18);
        Smartphone samsungPhone = new Smartphone("Samsung", 899.99, "Galaxy S24", 50, 6.1, true);
        Laptop dellLaptop = new Laptop("Dell", 1299.99, "XPS 13", "Intel Core i9", 16, 1.2);
        Gadget genericGadget = new Smartphone();
        appleWatch.displayInfo();
        samsungPhone.displayInfo();
        dellLaptop.displayInfo();
        Gadget[] gadgets = {appleWatch, samsungPhone, dellLaptop};
        for (Gadget g : gadgets) {
            g.turnOn();
        }
        System.out.println("Total gadgets created: " + Gadget.getTotalGadgets());
    }
}