
public class ConsultationService extends MedicalService {

    private String consultationType;
    private double consultationFee;
    private double specialistFee;

    public ConsultationService(String serviceCode, String patientName,
                               String serviceDate, String consultationType,
                               double consultationFee, double specialistFee) {

        super(serviceCode, patientName, serviceDate);

        this.consultationType = consultationType;
        this.consultationFee = consultationFee;
        this.specialistFee = specialistFee;
    }

    @Override
    public double calculateCharge() {
        return consultationFee + specialistFee;
    }

    @Override
    public void displayServiceDetails() {

        super.displayServiceDetails();

        System.out.println("Service Type: Consultation");
        System.out.println("Consultation Type: " + consultationType);

        System.out.printf(
            "Consultation Fee: GHS %.2f%n", consultationFee
        );

        System.out.printf(
            "Specialist Fee: GHS %.2f%n", specialistFee
        );
    }
}
