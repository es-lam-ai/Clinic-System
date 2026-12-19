// Role 3: Appointment : Abdelrahman Mohamed Ahmed - 25102377

public class Appointment {
    private int appointmentId;
    private int patientId;
    private int clinicianId;
    private String date;
    private String time;
    private String status;

    public Appointment(int appointmentId, int patientId, int clinicianId, String date, String time) {
        this.appointmentId = appointmentId;
        this.patientId = patientId;
        this.clinicianId = clinicianId;
        this.date = date;
        this.time = time;
        this.status = "Upcoming";
    }

    public int getAppointmentId() {
        return this.appointmentId;
    }

    public int getPatientId() {
        return this.patientId;
    }

    public int getClinicianId() {
        return this.clinicianId;
    }

    public String getDate() {
        return this.date;
    }

    public String getTime() {
        return this.time;
    }

    public String getStatus() {
        return this.status;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void displayInfo() {
        System.out.println("Appointment #" + this.appointmentId + " | Date: " + this.date + " at " + this.time + " | Patient ID: " + this.patientId + " | Doctor ID: " + this.clinicianId + " | Status: [" + this.status + "]");
    }
}
