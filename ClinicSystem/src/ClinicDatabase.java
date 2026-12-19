// Role 4: Database : Islam Safwat - 24100503

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class ClinicDatabase {

    private final Connection conn;

    public ClinicDatabase(String fileName) throws SQLException {
        conn = DriverManager.getConnection("jdbc:sqlite:" + fileName);
        try (Statement st = conn.createStatement()) {
            st.execute("PRAGMA foreign_keys = ON");
        }
        createTables();
        Runtime.getRuntime().addShutdownHook(new Thread(this::close));
    }

    private void createTables() throws SQLException {
        try (Statement st = conn.createStatement()) {
            st.execute(
                "CREATE TABLE IF NOT EXISTS patients (" +
                "  patient_id   INTEGER PRIMARY KEY," +
                "  name         TEXT NOT NULL," +
                "  contact_info TEXT)");

            st.execute(
                "CREATE TABLE IF NOT EXISTS clinicians (" +
                "  clinician_id INTEGER PRIMARY KEY," +
                "  name         TEXT NOT NULL," +
                "  specialty    TEXT NOT NULL)");

            st.execute(
                "CREATE TABLE IF NOT EXISTS appointments (" +
                "  appointment_id INTEGER PRIMARY KEY," +
                "  patient_id     INTEGER NOT NULL REFERENCES patients(patient_id)," +
                "  clinician_id   INTEGER NOT NULL REFERENCES clinicians(clinician_id)," +
                "  date           TEXT NOT NULL," +
                "  time           TEXT NOT NULL," +
                "  status         TEXT NOT NULL DEFAULT 'Upcoming'" +
                "                 CHECK (status IN ('Upcoming','Completed','Canceled')))");


            st.execute(
                "CREATE UNIQUE INDEX IF NOT EXISTS no_double_booking " +
                "ON appointments(clinician_id, date, time) WHERE status <> 'Canceled'");

            st.execute(
                "CREATE TABLE IF NOT EXISTS waiting_list (" +
                "  wait_id      INTEGER PRIMARY KEY AUTOINCREMENT," +
                "  clinician_id INTEGER NOT NULL REFERENCES clinicians(clinician_id)," +
                "  patient_id   INTEGER NOT NULL REFERENCES patients(patient_id))");
        }
    }

    public boolean isEmpty() {
        try (Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(
                 "SELECT (SELECT COUNT(*) FROM patients) + (SELECT COUNT(*) FROM clinicians)")) {
            return rs.next() && rs.getInt(1) == 0;
        } catch (SQLException e) {
            report("checking database", e);
            return true;
        }
    }


    public int loadAll(PatientBST patients, ClinicianBST clinicians,
                       AppointmentLinkedList allAppointments) {
        int maxAppointmentId = 1000;
        try (Statement st = conn.createStatement()) {

            // 1) patients -> PatientBST
            try (ResultSet rs = st.executeQuery(
                    "SELECT patient_id, name, contact_info FROM patients")) {
                while (rs.next()) {
                    patients.insert(new Patient(rs.getInt(1), rs.getString(2), rs.getString(3)));
                }
            }

            // 2) clinicians -> ClinicianBST
            try (ResultSet rs = st.executeQuery(
                    "SELECT clinician_id, name, specialty FROM clinicians")) {
                while (rs.next()) {
                    clinicians.insert(new Clinician(rs.getInt(1), rs.getString(2), rs.getString(3)));
                }
            }

            // 3) appointments -> AppointmentLinkedList + each patient's history list
            try (ResultSet rs = st.executeQuery(
                    "SELECT appointment_id, patient_id, clinician_id, date, time, status " +
                    "FROM appointments ORDER BY appointment_id")) {
                while (rs.next()) {
                    Appointment a = new Appointment(rs.getInt(1), rs.getInt(2), rs.getInt(3),
                                                    rs.getString(4), rs.getString(5));
                    a.setStatus(rs.getString(6));
                    allAppointments.addAppointment(a);

                    Patient p = patients.search(a.getPatientId());     // BST lookup
                    if (p != null) {
                        p.addAppointmentToHistory(a);
                    }
                    if (a.getAppointmentId() > maxAppointmentId) {
                        maxAppointmentId = a.getAppointmentId();
                    }
                }
            }

            // 4) waiting_list -> each clinician's WaitingQueue, oldest first
            try (ResultSet rs = st.executeQuery(
                    "SELECT clinician_id, patient_id FROM waiting_list ORDER BY wait_id")) {
                while (rs.next()) {
                    Clinician c = clinicians.search(rs.getInt(1));
                    Patient p = patients.search(rs.getInt(2));
                    if (c != null && p != null) {
                        c.getWaitingList().enqueue(p);
                    }
                }
            }
        } catch (SQLException e) {
            report("loading data", e);
        }
        return maxAppointmentId + 1;
    }


    public void savePatient(Patient p) {
        String sql = "INSERT INTO patients(patient_id, name, contact_info) VALUES (?,?,?) " +
                     "ON CONFLICT(patient_id) DO UPDATE SET " +
                     "name = excluded.name, contact_info = excluded.contact_info";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, p.getPatientId());
            ps.setString(2, p.getName());
            ps.setString(3, p.getContactInfo());
            ps.executeUpdate();
        } catch (SQLException e) {
            report("saving patient " + p.getPatientId(), e);
        }
    }

    public void saveClinician(Clinician c) {
        String sql = "INSERT INTO clinicians(clinician_id, name, specialty) VALUES (?,?,?) " +
                     "ON CONFLICT(clinician_id) DO UPDATE SET " +
                     "name = excluded.name, specialty = excluded.specialty";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, c.getClinicianId());
            ps.setString(2, c.getName());
            ps.setString(3, c.getSpecialty());
            ps.executeUpdate();
        } catch (SQLException e) {
            report("saving clinician " + c.getClinicianId(), e);
        }
    }

    public void saveAppointment(Appointment a) {
        String sql = "INSERT INTO appointments(appointment_id, patient_id, clinician_id, date, time, status) " +
                     "VALUES (?,?,?,?,?,?) " +
                     "ON CONFLICT(appointment_id) DO UPDATE SET " +
                     "date = excluded.date, time = excluded.time, status = excluded.status";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, a.getAppointmentId());
            ps.setInt(2, a.getPatientId());
            ps.setInt(3, a.getClinicianId());
            ps.setString(4, a.getDate());
            ps.setString(5, a.getTime());
            ps.setString(6, a.getStatus());
            ps.executeUpdate();
        } catch (SQLException e) {
            report("saving appointment #" + a.getAppointmentId(), e);
        }
    }


    public void saveWaitingList(Clinician c) {
        try {
            conn.setAutoCommit(false);
            try (PreparedStatement del = conn.prepareStatement(
                     "DELETE FROM waiting_list WHERE clinician_id = ?");
                 PreparedStatement ins = conn.prepareStatement(
                     "INSERT INTO waiting_list(clinician_id, patient_id) VALUES (?,?)")) {
                del.setInt(1, c.getClinicianId());
                del.executeUpdate();
                for (Patient p : c.getWaitingList().toList()) {   // front -> rear
                    ins.setInt(1, c.getClinicianId());
                    ins.setInt(2, p.getPatientId());
                    ins.executeUpdate();
                }
            }
            conn.commit();
        } catch (SQLException e) {
            try { conn.rollback(); } catch (SQLException ignored) { }
            report("saving waiting list of clinician " + c.getClinicianId(), e);
        } finally {
            try { conn.setAutoCommit(true); } catch (SQLException ignored) { }
        }
    }

    public void close() {
        try {
            if (!conn.isClosed()) conn.close();
        } catch (SQLException ignored) { }
    }

    private void report(String action, SQLException e) {
        System.out.println("[Database] Error while " + action + ": " + e.getMessage());
    }
}
