
 // Role 1: Patient : Amr Hany Ahmed - 25102306
public class Patient {
    private int patientId;
    private String name;
    private String contactInfo;
    private AppointmentLinkedList appointmentHistory;

    public Patient(int patientId, String name, String contactInfo) {
        this.patientId = patientId;
        this.name = name;
        this.contactInfo = contactInfo;
        this.appointmentHistory = new AppointmentLinkedList();
    }

    public int getPatientId() {
        return this.patientId;
    }

    public String getName() {
        return this.name;
    }

    public String getContactInfo() {
        return this.contactInfo;
    }

    public AppointmentLinkedList getAppointmentHistory() {
        return this.appointmentHistory;
    }

    public void setContactInfo(String contactInfo) {
        this.contactInfo = contactInfo;
    }

    public void addAppointmentToHistory(Appointment app) {
        this.appointmentHistory.addAppointment(app);
    }

    public void displayInfo() {
        System.out.println("Patient ID: " + this.patientId + " | Name: " + this.name + " | Contact: " + this.contactInfo);
    }

    public void displayHistory() {
        System.out.println("\n--- Visit History for " + this.name + " (ID: " + this.patientId + ") ---");
        this.appointmentHistory.displayAll();
    }
}
