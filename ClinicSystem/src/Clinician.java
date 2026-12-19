//Yassin Islam Ahmed
//24100666

public class Clinician {
    private int clinicianId;
    private String name;
    private String specialty;
    private String[] availableSlots;
    private WaitingQueue waitingList;

    public Clinician(int clinicianId, String name, String specialty) {
        this.clinicianId = clinicianId;
        this.name = name;
        this.specialty = specialty;
        this.availableSlots = new String[]{"09:00 AM", "10:00 AM", "11:00 AM", "01:00 PM", "02:00 PM"};
        this.waitingList = new WaitingQueue();
    }

    public int getClinicianId() {
        return this.clinicianId;
    }

    public String getName() {
        return this.name;
    }

    public String getSpecialty() {
        return this.specialty;
    }

    public String[] getAvailableSlots() {
        return this.availableSlots;
    }

    public WaitingQueue getWaitingList() {
        return this.waitingList;
    }

    public boolean isValidTimeSlot(String time) {
        for (int i = 0; i < this.availableSlots.length; ++i) {
            if (!this.availableSlots[i].equalsIgnoreCase(time)) continue;
            return true;
        }
        return false;
    }

    public void displayInfo() {
        System.out.println("Doctor ID: " + this.clinicianId + " | Dr. " + this.name + " | Specialty: " + this.specialty);
    }

    public void displaySchedule() {
        System.out.print("Daily Hours for Dr. " + this.name + ": ");
        for (int i = 0; i < this.availableSlots.length; ++i) {
            System.out.print(this.availableSlots[i]);
            if (i >= this.availableSlots.length - 1) continue;
            System.out.print(" | ");
        }
        System.out.println();
    }

    public void displayWaitingList() {
        System.out.println("\n--- Waiting List for Dr. " + this.name + " (" + this.specialty + ") ---");
        this.waitingList.displayQueue();
    }
}
