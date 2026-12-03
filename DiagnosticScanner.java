
public class DiagnosticScanner extends MedicalEquipment {

    private String scanningType;
    private int maximumScanDuration;

    public DiagnosticScanner(String equipmentId, String equipmentName,
                             String manufacturer, double purchasePrice,
                             String scanningType, int maximumScanDuration) {

        super(equipmentId, equipmentName, manufacturer, purchasePrice);

        this.scanningType = scanningType;
        this.maximumScanDuration = maximumScanDuration;
    }

    @Override
    public void displayEquipmentDetails() {

        super.displayEquipmentDetails();

        System.out.println("Equipment Type: Diagnostic Scanner");
        System.out.println("Scanning Type: " + scanningType);
        System.out.println("Maximum Scan Duration: "
                + maximumScanDuration + " minutes");
    }
}
