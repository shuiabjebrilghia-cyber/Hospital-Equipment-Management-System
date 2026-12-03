
public class HospitalEquipmentApp {

    public static void main(String[] args) {

        PatientMonitor monitor1 = new PatientMonitor(
            "PM001", "Heart Monitor", "Philips",
            12000.00, 8, true
        );

        PatientMonitor monitor2 = new PatientMonitor(
            "PM002", "Vital Signs Monitor", "GE Healthcare",
            15000.00, 12, false
        );

        DiagnosticScanner scanner1 = new DiagnosticScanner(
            "DS001", "MRI Scanner", "Siemens",
            250000.00, "MRI", 60
        );

        DiagnosticScanner scanner2 = new DiagnosticScanner(
            "DS002", "CT Scanner", "Canon",
            180000.00, "CT Scan", 45
        );

        MedicalEquipment[] equipment = {
            monitor1, monitor2, scanner1, scanner2
        };

        double totalPurchaseValue = 0;

        System.out.println("HOSPITAL EQUIPMENT MANAGEMENT SYSTEM");

        for (MedicalEquipment item : equipment) {

            System.out.println("\n-----------------------------");

            item.displayEquipmentDetails();

            System.out.printf(
                "Depreciated Value After 3 Years: GHS %.2f%n",
                item.calculateDepreciatedValue(3)
            );

            totalPurchaseValue += item.getPurchasePrice();
        }

        System.out.printf(
            "\nTotal Original Purchase Value: GHS %.2f%n",
            totalPurchaseValue
        );

        System.out.println("\nTesting Zero Years:");

        System.out.printf(
            "Value after 0 years: GHS %.2f%n",
            monitor1.calculateDepreciatedValue(0)
        );

        System.out.println("\nTesting Negative Years:");

        try {
            monitor1.calculateDepreciatedValue(-2);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
