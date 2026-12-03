
public class MedicalEquipment {

    private String equipmentId;
    private String equipmentName;
    private String manufacturer;
    private double purchasePrice;

    public MedicalEquipment(String equipmentId, String equipmentName,
                            String manufacturer, double purchasePrice) {

        if (purchasePrice <= 0) {
            throw new IllegalArgumentException(
                "Purchase price must be greater than zero."
            );
        }

        this.equipmentId = equipmentId;
        this.equipmentName = equipmentName;
        this.manufacturer = manufacturer;
        this.purchasePrice = purchasePrice;
    }

    public String getEquipmentId() {
        return equipmentId;
    }

    public String getEquipmentName() {
        return equipmentName;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public double getPurchasePrice() {
        return purchasePrice;
    }

    public void displayEquipmentDetails() {
        System.out.println("Equipment ID: " + equipmentId);
        System.out.println("Equipment Name: " + equipmentName);
        System.out.println("Manufacturer: " + manufacturer);
        System.out.printf("Purchase Price: GHS %.2f%n", purchasePrice);
    }

    public double calculateDepreciatedValue(int years) {

        if (years < 0) {
            throw new IllegalArgumentException(
                "Years cannot be negative."
            );
        }

        return purchasePrice * Math.pow(0.90, years);
    }
}
