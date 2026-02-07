package vetclinic;

public interface Treatable {
    void administerMedication(String medication);
    void scheduleCheckup(String date);
    String getMedicalHistory();
}