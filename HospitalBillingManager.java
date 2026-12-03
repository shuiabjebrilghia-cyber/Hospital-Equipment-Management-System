
import java.util.ArrayList;

public class HospitalBillingManager {

    public static void main(String[] args) {

        ArrayList<MedicalService> services = new ArrayList<>();

        // Laboratory services
        services.add(new LaboratoryService(
            "LAB001", "John Mensah", "2026-12-01",
            5, 100.00
        ));

        services.add(new LaboratoryService(
            "LAB002", "Mary Owusu", "2026-12-01",
            3, 150.00
        ));

        // Imaging services
        services.add(new ImagingService(
            "IMG001", "Kwame Asante", "2026-12-02",
            "MRI Scan", 1200.00, 300.00
        ));

        services.add(new ImagingService(
            "IMG002", "Akosua Boateng", "2026-12-02",
            "CT Scan", 800.00, 200.00
        ));

        // Consultation services
        services.add(new ConsultationService(
            "CON001", "Kofi Appiah", "2026-12-02",
            "General Consultation", 200.00, 0.00
        ));

        services.add(new ConsultationService(
            "CON002", "Ama Osei", "2026-12-02",
            "Cardiology Consultation", 300.00, 250.00
        ));

        double totalAmount = 0;
        double highestCharge = -1;

        MedicalService mostExpensiveService = null;

        System.out.println("HOSPITAL MEDICAL SERVICE BILLING SYSTEM");

        for (MedicalService service : services) {

            System.out.println("\n-----------------------------");

            service.displayServiceDetails();

            double charge = service.calculateCharge();

            System.out.printf(
                "Total Service Charge: GHS %.2f%n", charge
            );

            totalAmount += charge;

            if (charge > highestCharge) {
                highestCharge = charge;
                mostExpensiveService = service;
            }
        }

        System.out.println("\n-----------------------------");

        System.out.printf(
            "TOTAL AMOUNT PAYABLE: GHS %.2f%n",
            totalAmount
        );

        System.out.println("\nMOST EXPENSIVE SERVICE:");

        mostExpensiveService.displayServiceDetails();

        System.out.printf(
            "Highest Charge: GHS %.2f%n",
            mostExpensiveService.calculateCharge()
        );

        System.out.println("\nBilling calculations completed.");
    }
}
