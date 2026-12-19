import java.util.List;

public class ClinicSystem {
    private PatientBST patients;
    private ClinicianBST clinicians;
    private AppointmentLinkedList allAppointments;
    private int nextAppointmentId;

    private ClinicDatabase db;                                           // DB

    public ClinicSystem() {
        patients = new PatientBST();
        clinicians = new ClinicianBST();
        allAppointments = new AppointmentLinkedList();
        nextAppointmentId = 1001;

        try {                                                            // DB
            db = new ClinicDatabase("clinic.db");
            System.out.println("[Database] Connected to clinic.db");
        } catch (Exception e) {
            db = null; // program still works, just without saving
            System.out.println("[Database] Not available (" + e.getMessage()
                    + "). Running without saving.");
        }
    }

    // ---------------- Patients ----------------
    // Amr Hany Ahmed
    //25102306
    public void addPatient(int id, String name, String contactInfo) {
        Patient p = new Patient(id, name, contactInfo);
        if (patients.insert(p)) {
            if (db != null) db.savePatient(p);                           // DB
            System.out.println("Welcome, " + name + "! Your patient profile (ID: " + id + ") is ready.");
        } else {
            System.out.println("Sorry, a patient with ID " + id + " already exists.");
        }
    }

    public Patient findPatient(int id) {
        return patients.search(id);
    }

    public void updatePatientContact(int id, String newContact) {
        Patient p = patients.search(id);
        if (p == null) {
            System.out.println("We couldn't find a patient with ID " + id + ".");
            return;
        }
        p.setContactInfo(newContact);
        if (db != null) db.savePatient(p);                               // DB
        System.out.println("Updated! " + p.getName() + "'s contact info is now: " + newContact);
    }

    public void displayAllPatients() {
        patients.displayAll();
    }

    // ---------------- Clinicians ----------------
    //Yassin Islam Ahmed
    //24100666
    public void addClinician(int id, String name, String specialty) {
        Clinician c = new Clinician(id, name, specialty);
        if (clinicians.insert(c)) {
            if (db != null) db.saveClinician(c);                         // DB
            System.out.println("Dr. " + name + " (" + specialty + ") has been added to our clinic.");
        } else {
            System.out.println("Sorry, a doctor with ID " + id + " already exists.");
        }
    }

    public Clinician findClinician(int id) {
        return clinicians.search(id);
    }

    public void displayAllClinicians() {
        clinicians.displayAll();
    }

    // ---------------- Appointments ----------------
    //Abdelrahman Mohamed Ahmed
    // 25102377
    public void bookAppointment(int patientId, int clinicianId, String date, String time) {
        Patient patient = patients.search(patientId);
        if (patient == null) {
            System.out.println("We couldn't find your patient profile (ID: " + patientId + "). Please register first.");
            return;
        }
        Clinician clinician = clinicians.search(clinicianId);
        if (clinician == null) {
            System.out.println("We couldn't find a doctor with ID " + clinicianId + ".");
            return;
        }
        if (!clinician.isValidTimeSlot(time)) {
            System.out.println("Sorry, " + time + " is outside Dr. " + clinician.getName() + "'s working hours.");
            clinician.displaySchedule();
            return;
        }
        if (allAppointments.isSlotBooked(clinicianId, date, time)) {
            System.out.println("Sorry, Dr. " + clinician.getName() + " is already booked on " + date + " at " + time + ".");
            clinician.getWaitingList().enqueue(patient);
            if (db != null) db.saveWaitingList(clinician);               // DB
            System.out.println("No worries! " + patient.getName() + " has been added to Dr. " + clinician.getName()
                    + "'s waiting list. We will let you know as soon as a slot opens up.");
            return;
        }
        Appointment a = new Appointment(nextAppointmentId++, patientId, clinicianId, date, time);
        allAppointments.addAppointment(a);
        patient.addAppointmentToHistory(a);
        if (db != null) db.saveAppointment(a);                           // DB
        System.out.println("Booking confirmed! Here are your details:");
        a.displayInfo();
    }

    public void cancelAppointment(int appointmentId) {
        Appointment a = allAppointments.findById(appointmentId);
        if (a == null) {
            System.out.println("We couldn't find Appointment #" + appointmentId + ".");
            return;
        }
        if (!a.getStatus().equalsIgnoreCase("Upcoming")) {
            System.out.println("Appointment #" + appointmentId + " is already " + a.getStatus() + ".");
            return;
        }
        a.setStatus("Canceled");
        if (db != null) db.saveAppointment(a);                           // DB
        System.out.println("Appointment #" + appointmentId + " has been canceled.");
        offerSlotToWaitingPatient(a.getClinicianId(), a.getDate(), a.getTime());
    }

    public void rescheduleAppointment(int appointmentId, String newDate, String newTime) {
        Appointment a = allAppointments.findById(appointmentId);
        if (a == null) {
            System.out.println("We couldn't find Appointment #" + appointmentId + ".");
            return;
        }
        if (!a.getStatus().equalsIgnoreCase("Upcoming")) {
            System.out.println("Only upcoming appointments can be rescheduled.");
            return;
        }
        Clinician clinician = clinicians.search(a.getClinicianId());
        if (!clinician.isValidTimeSlot(newTime)) {
            System.out.println("Sorry, " + newTime + " is outside Dr. " + clinician.getName() + "'s working hours.");
            clinician.displaySchedule();
            return;
        }
        if (allAppointments.isSlotBooked(a.getClinicianId(), newDate, newTime)) {
            System.out.println("Sorry, Dr. " + clinician.getName() + " is already booked on " + newDate + " at " + newTime + ".");
            return;
        }
        String oldDate = a.getDate();
        String oldTime = a.getTime();
        a.setDate(newDate);
        a.setTime(newTime);
        if (db != null) db.saveAppointment(a);                           // DB
        System.out.println("Your appointment has been rescheduled! New details:");
        a.displayInfo();
        offerSlotToWaitingPatient(a.getClinicianId(), oldDate, oldTime);
    }

    public void completeAppointment(int appointmentId) {
        Appointment a = allAppointments.findById(appointmentId);
        if (a == null) {
            System.out.println("We couldn't find Appointment #" + appointmentId + ".");
            return;
        }
        if (!a.getStatus().equalsIgnoreCase("Upcoming")) {
            System.out.println("Appointment #" + appointmentId + " is already marked as " + a.getStatus() + ".");
            return;
        }
        a.setStatus("Completed");
        if (db != null) db.saveAppointment(a);                           // DB
        System.out.println("Appointment #" + appointmentId + " is now marked as Completed. Wishing the patient good health!");
    }

    private void offerSlotToWaitingPatient(int clinicianId, String date, String time) {
        Clinician clinician = clinicians.search(clinicianId);
        if (clinician == null || clinician.getWaitingList().isEmpty()) {
            return;
        }
        Patient next = clinician.getWaitingList().dequeue();
        Appointment a = new Appointment(nextAppointmentId++, next.getPatientId(), clinicianId, date, time);
        allAppointments.addAppointment(a);
        next.addAppointmentToHistory(a);
        if (db != null) {                                                // DB
            db.saveWaitingList(clinician);
            db.saveAppointment(a);
        }
        System.out.println("\n>>> Good news for the waiting list! <<<");
        System.out.println("The open slot (" + date + " at " + time + ") with Dr. " + clinician.getName()
                + " has been offered and booked for " + next.getName() + " (ID: " + next.getPatientId() + ").");
        a.displayInfo();
    }

    // ---------------- Reports ----------------
    // Ashraf Al-Rashidi
    // 25100325
    public void showAllAppointmentsSorted() {
        System.out.println("\n--- All Clinic Appointments (Sorted by Date & Time) ---");
        allAppointments.sortByDate();
        allAppointments.displayAll();
    }

    public void showReportByDate(String date) {
        System.out.println("\n--- Appointments on " + date + " ---");
        allAppointments.sortByDate();
        allAppointments.displayByDate(date);
    }

    public void showReportByClinician(int clinicianId) {
        Clinician c = clinicians.search(clinicianId);
        if (c == null) {
            System.out.println("We couldn't find a doctor with ID " + clinicianId + ".");
            return;
        }
        System.out.println("\n--- Appointments for Dr. " + c.getName() + " ---");
        allAppointments.sortByDate();
        allAppointments.displayByClinician(clinicianId);
    }

    public void showReportByStatus(String status) {
        System.out.println("\n--- " + status + " Appointments ---");
        allAppointments.sortByDate();
        allAppointments.displayByStatus(status);
    }

    public void showSummaryCounts() {
        allAppointments.displayStatusCounts();
    }

    // ---------------- For the GUI ----------------

    public List<Patient> getPatients() {
        return patients.toList();
    }

    public List<Clinician> getClinicians() {
        return clinicians.toList();
    }

    public List<Appointment> getAppointments() {
        allAppointments.sortByDate();
        return allAppointments.toList();
    }


    public void loadSampleData() {
        if (db != null && !db.isEmpty()) {                               // DB
            nextAppointmentId = db.loadAll(patients, clinicians, allAppointments);
            System.out.println("[Database] Data loaded from clinic.db");
            return;
        }

        Clinician[] sampleClinicians = {
            new Clinician(201, "Ahmed Hassan", "Cardiology"),
            new Clinician(202, "Mona El-Sayed", "Pediatrics"),
            new Clinician(203, "Khaled Omar", "Dermatology")
        };
        Patient[] samplePatients = {
            new Patient(101, "Omar Ali", "01012345678"),
            new Patient(102, "Sara Mahmoud", "01198765432"),
            new Patient(103, "Youssef Adel", "01255544433")
        };
        for (Clinician c : sampleClinicians) {
            clinicians.insert(c);
            if (db != null) db.saveClinician(c);                         // DB
        }
        for (Patient p : samplePatients) {
            patients.insert(p);
            if (db != null) db.savePatient(p);                           // DB
        }
    }
}
