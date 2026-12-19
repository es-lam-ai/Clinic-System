/*
    Role 5: Hossam Reda 25102725 - GUI Core
    - ClinicGUI.java (main frame, sidebar, helpers, Appointments page)
    - NavButton
    - GradientPanel
    - StatusRenderer
    - PatientOption
    - ClinicianOption

    Role 6: Ashraf Al-Rashidi - 25100325
    Dashboard, Reports and Integration
    - ClinicGUI.java (Overview page, Reports page)


 */

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Insets;
import java.awt.RenderingHints;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import java.util.function.Predicate;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;

public class ClinicGUI
extends JFrame {
    private static final Color ATENEO = new Color(20, 62, 35);
    private static final Color SAPPHIRE = new Color(46, 112, 49);
    private static final Color QUEEN = new Color(30, 165, 41);
    private static final Color BABY_BLUE = new Color(200, 230, 201);
    private static final Color ICEBERG = new Color(129, 199, 201);
    private static final Color SILVER_LAKE = new Color(76, 175, 80);
    private static final Color WHITE = Color.WHITE;
    private static final Color PAGE_BG = new Color(241, 248, 243);
    private static final Color BORDER = new Color(200, 239, 201);
    private static final Color MUTED = new Color(75, 107, 85);
    private static final Font FONT = new Font("SansSerif", 0, 13);
    private static final Font FONT_MEDIUM = new Font("SansSerif", 1, 13);
    private static final Font FONT_TITLE = new Font("SansSerif", 1, 26);
    private final ClinicSystem clinic;
    private final JPanel content = new JPanel(new BorderLayout());
    private final Map<String, NavButton> navigation = new LinkedHashMap<String, NavButton>();
    private String currentPage = "Overview";

    public ClinicGUI(ClinicSystem clinic) {
        super("Alamein Care Clinic");
        this.clinic = clinic;
        this.setDefaultCloseOperation(3);
        this.setMinimumSize(new Dimension(1050, 680));
        this.setSize(1280, 800);
        this.setLocationRelativeTo(null);
        this.setLayout(new BorderLayout());
        this.getContentPane().setBackground(PAGE_BG);
        this.add((Component)this.createSidebar(), "West");
        this.add((Component)this.content, "Center");
        this.showPage("Overview");
    }

    private JPanel createSidebar() {
        JPanel sidebar = new JPanel();
        sidebar.setPreferredSize(new Dimension(235, 0));
        sidebar.setBackground(ATENEO);
        sidebar.setBorder(new EmptyBorder(26, 17, 20, 17));
        sidebar.setLayout(new BoxLayout(sidebar, 1));
        JPanel brand = new JPanel(new BorderLayout(12, 0));
        brand.setOpaque(false);
        brand.setMaximumSize(new Dimension(Integer.MAX_VALUE, 55));
        JLabel mark = new JLabel("+", 0);
        mark.setOpaque(true);
        mark.setBackground(BABY_BLUE);
        mark.setForeground(ATENEO);
        mark.setFont(new Font("SansSerif", 1, 25));
        mark.setPreferredSize(new Dimension(43, 43));
        mark.setBorder(BorderFactory.createLineBorder(ICEBERG, 1));
        brand.add((Component)mark, "West");
        JPanel brandText = new JPanel();
        brandText.setOpaque(false);
        brandText.setLayout(new BoxLayout(brandText, 1));
        JLabel title = this.label("Alamein Care", 16, 1, WHITE);
        JLabel subtitle = this.label("CLINIC SYSTEM", 9, 1, BABY_BLUE);
        brandText.add(Box.createVerticalGlue());
        brandText.add(title);
        brandText.add(Box.createVerticalStrut(3));
        brandText.add(subtitle);
        brandText.add(Box.createVerticalGlue());
        brand.add((Component)brandText, "Center");
        sidebar.add(brand);
        sidebar.add(Box.createVerticalStrut(35));
        sidebar.add(this.label("WORKSPACE", 10, 1, BABY_BLUE));
        sidebar.add(Box.createVerticalStrut(10));
        this.addNavigation(sidebar, "Overview", "\u25a6");
        this.addNavigation(sidebar, "Patients", "\u25cf");
        this.addNavigation(sidebar, "Clinicians", "\u271a");
        this.addNavigation(sidebar, "Appointments", "\u25a1");
        this.addNavigation(sidebar, "Reports", "\u2261");
        sidebar.add(Box.createVerticalGlue());
        JPanel openCard = new JPanel(new BorderLayout(10, 0));
        openCard.setOpaque(false);
        openCard.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(SILVER_LAKE, 1), new EmptyBorder(12, 12, 12, 12)));
        JLabel dot = this.label("\u25cf", 13, 0, BABY_BLUE);
        openCard.add((Component)dot, "West");
        JPanel openText = new JPanel();
        openText.setOpaque(false);
        openText.setLayout(new BoxLayout(openText, 1));
        openText.add(this.label("Clinic is open", 12, 1, WHITE));
        openText.add(Box.createVerticalStrut(3));
        openText.add(this.label("09:00 AM \u2013 05:00 PM", 10, 0, BABY_BLUE));
        openCard.add((Component)openText, "Center");
        sidebar.add(openCard);
        return sidebar;
    }

    private void addNavigation(JPanel sidebar, String name, String symbol) {
        NavButton button = new NavButton(symbol + "   " + name);
        button.addActionListener(event -> this.showPage(name));
        this.navigation.put(name, button);
        sidebar.add(button);
        sidebar.add(Box.createVerticalStrut(5));
    }

    private void showPage(String page) {
        this.currentPage = page;
        this.navigation.forEach((name, button) -> button.setSelected(name.equals(page)));
        this.content.removeAll();
        this.content.add((Component)this.createTopBar(page), "North");
        JScrollPane scroll = new JScrollPane(switch (page) {
            case "Patients" -> this.createPatientsPage();
            case "Clinicians" -> this.createCliniciansPage();
            case "Appointments" -> this.createAppointmentsPage();
            case "Reports" -> this.createReportsPage();
            default -> this.createOverviewPage();
        });
        scroll.setBorder(null);
        scroll.getVerticalScrollBar().setUnitIncrement(16);
        scroll.getViewport().setBackground(PAGE_BG);
        this.content.add((Component)scroll, "Center");
        this.content.revalidate();
        this.content.repaint();
    }

    private JPanel createTopBar(String page) {
        JPanel bar = new JPanel(new BorderLayout());
        bar.setBackground(WHITE);
        bar.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, BORDER), new EmptyBorder(15, 28, 14, 28)));
        bar.setPreferredSize(new Dimension(0, 78));
        JPanel heading = new JPanel();
        heading.setOpaque(false);
        heading.setLayout(new BoxLayout(heading, 1));
        heading.add(this.label("ALAMEIN CARE CLINIC", 9, 1, QUEEN));
        heading.add(Box.createVerticalStrut(3));
        heading.add(this.label(page, 22, 1, ATENEO));
        bar.add((Component)heading, "West");
        JPanel right = new JPanel(new FlowLayout(2, 12, 4));
        right.setOpaque(false);
        JLabel date = this.label(LocalDate.now().toString(), 12, 0, MUTED);
        date.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(BORDER), new EmptyBorder(8, 12, 8, 12)));
        right.add(date);
        JLabel avatar = this.label("AM", 11, 1, WHITE);
        avatar.setHorizontalAlignment(0);
        avatar.setOpaque(true);
        avatar.setBackground(ATENEO);
        avatar.setPreferredSize(new Dimension(38, 38));
        right.add(avatar);
        bar.add((Component)right, "East");
        return bar;
    }

    private JPanel createOverviewPage() {
        JPanel page = this.pagePanel();
        GradientPanel hero = new GradientPanel();
        hero.setLayout(new BorderLayout(20, 0));
        hero.setBorder(new EmptyBorder(27, 30, 27, 30));
        hero.setPreferredSize(new Dimension(0, 175));
        JPanel heroText = new JPanel();
        heroText.setOpaque(false);
        heroText.setLayout(new BoxLayout(heroText, 1));
        heroText.add(this.label("CLINIC WORKSPACE", 10, 1, BABY_BLUE));
        heroText.add(Box.createVerticalStrut(9));
        heroText.add(this.label("Good care starts with a clear day.", 28, 1, WHITE));
        heroText.add(Box.createVerticalStrut(8));
        heroText.add(this.label("Manage patients, appointments, and schedules from one focused workspace.", 13, 0, WHITE));
        hero.add((Component)heroText, "Center");
        JButton book = this.primaryButton("Book appointment");
        book.addActionListener(event -> this.showBookingDialog());
        JPanel heroAction = new JPanel(new GridBagLayout());
        heroAction.setOpaque(false);
        heroAction.add(book);
        hero.add((Component)heroAction, "East");
        page.add(hero);
        page.add(Box.createVerticalStrut(18));
        List<Patient> patients = this.clinic.getPatients();
        List<Clinician> clinicians = this.clinic.getClinicians();
        List<Appointment> appointments = this.clinic.getAppointments();
        long upcoming = appointments.stream().filter(a -> a.getStatus().equalsIgnoreCase("Upcoming")).count();
        long completed = appointments.stream().filter(a -> a.getStatus().equalsIgnoreCase("Completed")).count();
        JPanel stats = new JPanel(new GridLayout(1, 4, 14, 0));
        stats.setOpaque(false);
        stats.add(this.statCard("Registered patients", patients.size(), "Active profiles", BABY_BLUE));
        stats.add(this.statCard("Upcoming visits", upcoming, "Across all clinicians", ICEBERG));
        stats.add(this.statCard("Clinic clinicians", clinicians.size(), "Available today", SILVER_LAKE));
        stats.add(this.statCard("Completed visits", completed, "All-time total", QUEEN));
        stats.setMaximumSize(new Dimension(Integer.MAX_VALUE, 112));
        page.add(stats);
        page.add(Box.createVerticalStrut(18));
        JPanel lower = new JPanel(new GridLayout(1, 2, 18, 0));
        lower.setOpaque(false);
        lower.add(this.createUpcomingPanel(appointments));
        lower.add(this.createQuickActions());
        lower.setMaximumSize(new Dimension(Integer.MAX_VALUE, 370));
        page.add(lower);
        page.add(Box.createVerticalGlue());
        return page;
    }

    private JPanel statCard(String title, long value, String note, Color accent) {
        JPanel card = this.cardPanel();
        card.setLayout(new BorderLayout(14, 0));
        JLabel icon = this.label("\u25cf", 20, 1, ATENEO);
        icon.setHorizontalAlignment(0);
        icon.setOpaque(true);
        icon.setBackground(accent);
        icon.setPreferredSize(new Dimension(43, 43));
        card.add((Component)icon, "West");
        JPanel text = new JPanel();
        text.setOpaque(false);
        text.setLayout(new BoxLayout(text, 1));
        text.add(this.label(title, 11, 1, MUTED));
        text.add(Box.createVerticalStrut(3));
        text.add(this.label(String.valueOf(value), 25, 1, ATENEO));
        text.add(Box.createVerticalStrut(3));
        text.add(this.label(note, 9, 0, MUTED));
        card.add((Component)text, "Center");
        return card;
    }

    private JPanel createUpcomingPanel(List<Appointment> appointments) {
        JPanel panel = this.sectionPanel("Upcoming appointments", "Next scheduled visits");
        ArrayList<Appointment> upcoming = new ArrayList<Appointment>();
        for (Appointment appointment : appointments) {
            if (!appointment.getStatus().equalsIgnoreCase("Upcoming")) continue;
            upcoming.add(appointment);
        }
        JTable table = this.appointmentTable(upcoming);
        panel.add((Component)new JScrollPane(table), "Center");
        return panel;
    }

    private JPanel createQuickActions() {
        JPanel panel = this.sectionPanel("Quick actions", "Common clinic tasks");
        JPanel actions = new JPanel(new GridLayout(4, 1, 0, 8));
        actions.setOpaque(false);
        actions.setBorder(new EmptyBorder(5, 0, 0, 0));
        actions.add(this.actionButton("Register patient", "Create a new patient profile", this::showPatientDialog));
        actions.add(this.actionButton("Book appointment", "Reserve an available time slot", this::showBookingDialog));
        actions.add(this.actionButton("Add clinician", "Expand the clinical team", this::showClinicianDialog));
        actions.add(this.actionButton("View reports", "Review clinic activity", () -> this.showPage("Reports")));
        panel.add((Component)actions, "Center");
        return panel;
    }

    private JButton actionButton(String title, String description, Runnable action) {
        JButton button = new JButton("<html><b>" + title + "</b><br><font color='#4F6F88' size='2'>" + description + "</font></html>");
        button.setHorizontalAlignment(2);
        button.setFont(FONT);
        button.setForeground(ATENEO);
        button.setBackground(PAGE_BG);
        button.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(BORDER), new EmptyBorder(9, 12, 9, 12)));
        button.setFocusPainted(false);
        button.addActionListener(event -> action.run());
        return button;
    }

    private JPanel createPatientsPage() {
        JPanel page = this.pagePanel();
        JPanel section = this.sectionPanel("Patient directory", "Search, register, and maintain patient profiles.");
        JPanel headerAction = new JPanel(new FlowLayout(2, 0, 0));
        headerAction.setOpaque(false);
        JButton add = this.primaryButton("Register patient");
        add.addActionListener(event -> this.showPatientDialog());
        headerAction.add(add);
        section.add((Component)headerAction, "East");
        List<Patient> patients = this.clinic.getPatients();
        DefaultTableModel model = this.tableModel(new String[]{"Patient ID", "Name", "Contact", "Appointments"});
        for (Patient patient : patients) {
            model.addRow(new Object[]{patient.getPatientId(), patient.getName(), patient.getContactInfo(), patient.getAppointmentHistory().getSize()});
        }
        JTable table = this.styledTable(model);
        table.getColumnModel().getColumn(1).setPreferredWidth(220);
        table.getColumnModel().getColumn(2).setPreferredWidth(190);
        JPanel center = new JPanel(new BorderLayout(0, 12));
        center.setOpaque(false);
        JTextField search = this.styledTextField();
        search.putClientProperty("JTextField.placeholderText", "Search by patient name or ID");
        center.add((Component)search, "North");
        center.add((Component)new JScrollPane(table), "Center");
        section.add((Component)center, "Center");
        JPanel actions = new JPanel(new FlowLayout(0, 8, 0));
        actions.setOpaque(false);
        JButton find = this.secondaryButton("Find patient");
        find.addActionListener(event -> this.showPatientSearchDialog());
        JButton update = this.secondaryButton("Update selected contact");
        update.addActionListener(event -> {
            int row = table.getSelectedRow();
            if (row < 0) {
                this.info("Select a patient first.", "No patient selected");
                return;
            }
            Patient patient = this.clinic.findPatient((Integer)model.getValueAt(row, 0));
            this.showUpdateContactDialog(patient);
        });
        actions.add(find);
        actions.add(update);
        section.add((Component)actions, "South");
        search.addActionListener(event -> {
            String term = search.getText().trim().toLowerCase();
            for (int row = 0; row < model.getRowCount(); ++row) {
                String value = (String.valueOf(model.getValueAt(row, 0)) + " " + String.valueOf(model.getValueAt(row, 1))).toLowerCase();
                if (!value.contains(term)) continue;
                table.setRowSelectionInterval(row, row);
                table.scrollRectToVisible(table.getCellRect(row, 0, true));
                return;
            }
            this.info("No patient matches that search.", "No result");
        });
        page.add(section);
        return page;
    }

    private JPanel createCliniciansPage() {
        JPanel page = this.pagePanel();
        JPanel section = this.sectionPanel("Clinical team", "View daily hours and manage clinician waiting lists.");
        JPanel headerAction = new JPanel(new FlowLayout(2, 0, 0));
        headerAction.setOpaque(false);
        JButton add = this.primaryButton("Add clinician");
        add.addActionListener(event -> this.showClinicianDialog());
        headerAction.add(add);
        section.add((Component)headerAction, "East");
        DefaultTableModel model = this.tableModel(new String[]{"Clinician ID", "Name", "Specialty", "Daily hours", "Waiting"});
        for (Clinician clinician : this.clinic.getClinicians()) {
            model.addRow(new Object[]{clinician.getClinicianId(), "Dr. " + clinician.getName(), clinician.getSpecialty(), String.join((CharSequence)"  \u00b7  ", clinician.getAvailableSlots()), clinician.getWaitingList().getSize()});
        }
        JTable table = this.styledTable(model);
        table.getColumnModel().getColumn(1).setPreferredWidth(180);
        table.getColumnModel().getColumn(2).setPreferredWidth(150);
        table.getColumnModel().getColumn(3).setPreferredWidth(330);
        section.add((Component)new JScrollPane(table), "Center");
        JPanel actions = new JPanel(new FlowLayout(0, 8, 0));
        actions.setOpaque(false);
        JButton waiting = this.secondaryButton("View selected waiting list");
        waiting.addActionListener(event -> {
            int row = table.getSelectedRow();
            if (row < 0) {
                this.info("Select a clinician first.", "No clinician selected");
                return;
            }
            this.showWaitingList(this.clinic.findClinician((Integer)model.getValueAt(row, 0)));
        });
        actions.add(waiting);
        section.add((Component)actions, "South");
        page.add(section);
        return page;
    }

    private JPanel createAppointmentsPage() {
        JPanel page = this.pagePanel();
        JPanel section = this.sectionPanel("Appointment schedule", "Book, reschedule, cancel, and complete clinic visits.");
        JPanel headerAction = new JPanel(new FlowLayout(2, 0, 0));
        headerAction.setOpaque(false);
        JButton book = this.primaryButton("Book appointment");
        book.addActionListener(event -> this.showBookingDialog());
        headerAction.add(book);
        section.add((Component)headerAction, "East");
        JTable table = this.appointmentTable(this.clinic.getAppointments());
        section.add((Component)new JScrollPane(table), "Center");
        JPanel actions = new JPanel(new FlowLayout(0, 8, 0));
        actions.setOpaque(false);
        JButton reschedule = this.secondaryButton("Reschedule");
        JButton complete = this.secondaryButton("Mark completed");
        JButton cancel = this.secondaryButton("Cancel appointment");
        reschedule.addActionListener(event -> this.withSelectedAppointment(table, this::showRescheduleDialog));
        complete.addActionListener(event -> this.withSelectedAppointment(table, this::completeAppointment));
        cancel.addActionListener(event -> this.withSelectedAppointment(table, this::cancelAppointment));
        actions.add(reschedule);
        actions.add(complete);
        actions.add(cancel);
        section.add((Component)actions, "South");
        page.add(section);
        return page;
    }

    private JPanel createReportsPage() {
        JPanel page = this.pagePanel();
        List<Appointment> appointments = this.clinic.getAppointments();
        long upcoming = this.count(appointments, "Upcoming");
        long completed = this.count(appointments, "Completed");
        long canceled = this.count(appointments, "Canceled");
        JPanel summary = new JPanel(new GridLayout(1, 4, 12, 0));
        summary.setOpaque(false);
        summary.add(this.reportCard("Total appointments", appointments.size(), ATENEO));
        summary.add(this.reportCard("Upcoming", upcoming, SAPPHIRE));
        summary.add(this.reportCard("Completed", completed, QUEEN));
        summary.add(this.reportCard("Canceled", canceled, SILVER_LAKE));
        summary.setMaximumSize(new Dimension(Integer.MAX_VALUE, 105));
        page.add(summary);
        page.add(Box.createVerticalStrut(18));
        JPanel section = this.sectionPanel("Detailed report", "Filter appointments by date, clinician, or status.");
        JPanel filters = new JPanel(new FlowLayout(0, 10, 0));
        filters.setOpaque(false);
        JComboBox<String> type = this.styledCombo(new String[]{"All appointments", "By date", "By clinician", "By status"});
        JTextField value = this.styledTextField();
        value.setPreferredSize(new Dimension(210, 37));
        JButton apply = this.primaryButton("Apply filter");
        JButton reset = this.secondaryButton("Reset");
        filters.add(type);
        filters.add(value);
        filters.add(apply);
        filters.add(reset);
        section.add((Component)filters, "North");
        JPanel tableHolder = new JPanel(new BorderLayout());
        tableHolder.setOpaque(false);
        tableHolder.add((Component)new JScrollPane(this.appointmentTable(appointments)), "Center");
        section.add((Component)tableHolder, "Center");
        type.addActionListener(event -> {
            int selected = type.getSelectedIndex();
            value.setEnabled(selected != 0);
            value.setText("");
            if (selected == 1) {
                value.putClientProperty("JTextField.placeholderText", "YYYY-MM-DD");
            }
            if (selected == 2) {
                value.putClientProperty("JTextField.placeholderText", "Clinician ID");
            }
            if (selected == 3) {
                value.putClientProperty("JTextField.placeholderText", "Upcoming / Completed / Canceled");
            }
        });
        value.setEnabled(false);
        apply.addActionListener(event -> {
            Predicate<Appointment> predicate = appointment -> true;
            String filterValue = value.getText().trim();
            try {
                if (type.getSelectedIndex() == 1) {
                    LocalDate.parse(filterValue);
                    predicate = appointment -> appointment.getDate().equalsIgnoreCase(filterValue);
                } else if (type.getSelectedIndex() == 2) {
                    int id = Integer.parseInt(filterValue);
                    predicate = appointment -> appointment.getClinicianId() == id;
                } else if (type.getSelectedIndex() == 3) {
                    predicate = appointment -> appointment.getStatus().equalsIgnoreCase(filterValue);
                }
            }
            catch (Exception exception) {
                this.error("Enter a valid value for the selected filter.");
                return;
            }
            ArrayList<Appointment> filtered = new ArrayList<Appointment>();
            for (Appointment appointment2 : appointments) {
                if (!predicate.test(appointment2)) continue;
                filtered.add(appointment2);
            }
            tableHolder.removeAll();
            tableHolder.add((Component)new JScrollPane(this.appointmentTable(filtered)), "Center");
            tableHolder.revalidate();
            tableHolder.repaint();
        });
        reset.addActionListener(event -> this.showPage("Reports"));
        page.add(section);
        return page;
    }

    private JPanel reportCard(String title, long value, Color background) {
        JPanel card = new JPanel();
        card.setBackground(background);
        card.setBorder(new EmptyBorder(17, 18, 17, 18));
        card.setLayout(new BoxLayout(card, 1));
        card.add(this.label(title, 11, 1, BABY_BLUE));
        card.add(Box.createVerticalStrut(7));
        card.add(this.label(String.valueOf(value), 25, 1, WHITE));
        return card;
    }

    private JTable appointmentTable(List<Appointment> appointments) {
        DefaultTableModel model = this.tableModel(new String[]{"ID", "Patient", "Clinician", "Date", "Time", "Status"});
        for (Appointment appointment : appointments) {
            Patient patient = this.clinic.findPatient(appointment.getPatientId());
            Clinician clinician = this.clinic.findClinician(appointment.getClinicianId());
            model.addRow(new Object[]{appointment.getAppointmentId(), patient == null ? "Patient #" + appointment.getPatientId() : patient.getName(), clinician == null ? "Clinician #" + appointment.getClinicianId() : "Dr. " + clinician.getName(), appointment.getDate(), appointment.getTime(), appointment.getStatus()});
        }
        JTable table = this.styledTable(model);
        table.getColumnModel().getColumn(1).setPreferredWidth(170);
        table.getColumnModel().getColumn(2).setPreferredWidth(180);
        table.getColumnModel().getColumn(5).setCellRenderer(new StatusRenderer());
        return table;
    }

    private void showPatientDialog() {
        JTextField id = this.styledTextField();
        JTextField name = this.styledTextField();
        JTextField contact = this.styledTextField();
        JPanel form = this.formPanel(new String[]{"Patient ID", "Full name", "Phone / contact"}, new JComponent[]{id, name, contact});
        if (this.confirm(form, "Register patient", "Register") != 0) {
            return;
        }
        try {
            int patientId = this.positiveInt(id.getText(), "Patient ID");
            if (this.clinic.findPatient(patientId) != null) {
                this.error("A patient with that ID already exists.");
                return;
            }
            this.requireText(name.getText(), "Full name");
            this.requireText(contact.getText(), "Contact information");
            this.clinic.addPatient(patientId, name.getText().trim(), contact.getText().trim());
            this.success(name.getText().trim() + "'s patient profile is ready.");
            this.showPage(this.currentPage);
        }
        catch (IllegalArgumentException exception) {
            this.error(exception.getMessage());
        }
    }

    private void showPatientSearchDialog() {
        String input = JOptionPane.showInputDialog(this, "Enter a patient ID:", "Find patient", 3);
        if (input == null) {
            return;
        }
        try {
            Patient patient = this.clinic.findPatient(this.positiveInt(input, "Patient ID"));
            if (patient == null) {
                this.info("No patient was found with that ID.", "Patient not found");
                return;
            }
            StringBuilder history = new StringBuilder();
            for (Appointment appointment : patient.getAppointmentHistory().toList()) {
                history.append("\n#").append(appointment.getAppointmentId()).append("  ").append(appointment.getDate()).append(" at ").append(appointment.getTime()).append("  \u00b7  ").append(appointment.getStatus());
            }
            if (history.length() == 0) {
                history.append("\nNo appointment history yet.");
            }
            this.info("<html><b>" + patient.getName() + "</b><br>Patient #" + patient.getPatientId() + "<br>Contact: " + patient.getContactInfo() + "<br><br><b>Visit history</b><br>" + history.toString().replace("\n", "<br>") + "</html>", "Patient profile");
        }
        catch (IllegalArgumentException exception) {
            this.error(exception.getMessage());
        }
    }

    private void showUpdateContactDialog(Patient patient) {
        String contact = JOptionPane.showInputDialog(this, "New contact information:", patient.getContactInfo());
        if (contact == null) {
            return;
        }
        try {
            this.requireText(contact, "Contact information");
            this.clinic.updatePatientContact(patient.getPatientId(), contact.trim());
            this.success(patient.getName() + "'s contact information was updated.");
            this.showPage("Patients");
        }
        catch (IllegalArgumentException exception) {
            this.error(exception.getMessage());
        }
    }

    private void showClinicianDialog() {
        JTextField id = this.styledTextField();
        JTextField name = this.styledTextField();
        JTextField specialty = this.styledTextField();
        JPanel form = this.formPanel(new String[]{"Clinician ID", "Full name", "Specialty"}, new JComponent[]{id, name, specialty});
        if (this.confirm(form, "Add clinician", "Add clinician") != 0) {
            return;
        }
        try {
            int clinicianId = this.positiveInt(id.getText(), "Clinician ID");
            if (this.clinic.findClinician(clinicianId) != null) {
                this.error("A clinician with that ID already exists.");
                return;
            }
            this.requireText(name.getText(), "Full name");
            this.requireText(specialty.getText(), "Specialty");
            this.clinic.addClinician(clinicianId, name.getText().trim(), specialty.getText().trim());
            this.success("Dr. " + name.getText().trim() + " was added to the clinic.");
            this.showPage(this.currentPage);
        }
        catch (IllegalArgumentException exception) {
            this.error(exception.getMessage());
        }
    }

    private void showWaitingList(Clinician clinician) {
        List<Patient> waiting = clinician.getWaitingList().toList();
        if (waiting.isEmpty()) {
            this.info("No patients are currently waiting for Dr. " + clinician.getName() + ".", "Waiting list");
            return;
        }
        StringBuilder text = new StringBuilder("<html><b>Dr. ").append(clinician.getName()).append("</b><br><br>");
        for (int index = 0; index < waiting.size(); ++index) {
            Patient patient = waiting.get(index);
            text.append(index + 1).append(". ").append(patient.getName()).append(" \u00b7 #").append(patient.getPatientId()).append(" \u00b7 ").append(patient.getContactInfo()).append("<br>");
        }
        text.append("</html>");
        this.info(text.toString(), "Waiting list");
    }

    private void showBookingDialog() {
        List<Patient> patients = this.clinic.getPatients();
        List<Clinician> clinicians = this.clinic.getClinicians();
        if (patients.isEmpty() || clinicians.isEmpty()) {
            this.error("Register at least one patient and clinician before booking.");
            return;
        }
        JComboBox<PatientOption> patient = new JComboBox<PatientOption>();
        for (Patient patient2 : patients) {
            patient.addItem(new PatientOption(patient2));
        }
        JComboBox<ClinicianOption> clinician = new JComboBox<ClinicianOption>();
        for (Clinician item : clinicians) {
            clinician.addItem(new ClinicianOption(item));
        }
        JTextField jTextField = this.styledTextField();
        jTextField.setText(LocalDate.now().plusDays(1L).toString());
        JComboBox<String> time = this.styledCombo(clinicians.get(0).getAvailableSlots());
        clinician.addActionListener(event -> {
            ClinicianOption selected = (ClinicianOption)clinician.getSelectedItem();
            time.setModel(new DefaultComboBoxModel<String>(selected.clinician.getAvailableSlots()));
        });
        JPanel form = this.formPanel(new String[]{"Patient", "Clinician", "Date (YYYY-MM-DD)", "Time"}, new JComponent[]{patient, clinician, jTextField, time});
        if (this.confirm(form, "Book appointment", "Book") != 0) {
            return;
        }
        try {
            LocalDate.parse(jTextField.getText().trim());
            PatientOption selectedPatient = (PatientOption)patient.getSelectedItem();
            ClinicianOption selectedClinician = (ClinicianOption)clinician.getSelectedItem();
            boolean conflict = this.isSlotBooked(selectedClinician.clinician.getClinicianId(), jTextField.getText().trim(), String.valueOf(time.getSelectedItem()));
            this.clinic.bookAppointment(selectedPatient.patient.getPatientId(), selectedClinician.clinician.getClinicianId(), jTextField.getText().trim(), String.valueOf(time.getSelectedItem()));
            if (conflict) {
                this.info(selectedPatient.patient.getName() + " was added to the clinician's waiting list.", "Slot already booked");
            } else {
                this.success("Appointment booked successfully.");
            }
            this.showPage(this.currentPage);
        }
        catch (DateTimeParseException exception) {
            this.error("Enter the date in YYYY-MM-DD format.");
        }
    }

    private void showRescheduleDialog(Appointment appointment) {
        if (!appointment.getStatus().equalsIgnoreCase("Upcoming")) {
            this.error("Only upcoming appointments can be rescheduled.");
            return;
        }
        JTextField date = this.styledTextField();
        date.setText(appointment.getDate());
        Clinician clinician = this.clinic.findClinician(appointment.getClinicianId());
        JComboBox<String> time = this.styledCombo(clinician.getAvailableSlots());
        time.setSelectedItem(appointment.getTime());
        JPanel form = this.formPanel(new String[]{"New date (YYYY-MM-DD)", "New time"}, new JComponent[]{date, time});
        if (this.confirm(form, "Reschedule appointment #" + appointment.getAppointmentId(), "Reschedule") != 0) {
            return;
        }
        try {
            LocalDate.parse(date.getText().trim());
            String newTime = String.valueOf(time.getSelectedItem());
            if (this.isSlotBookedExcluding(appointment.getAppointmentId(), appointment.getClinicianId(), date.getText().trim(), newTime)) {
                this.error("That clinician already has an appointment in this slot.");
                return;
            }
            this.clinic.rescheduleAppointment(appointment.getAppointmentId(), date.getText().trim(), newTime);
            this.success("Appointment #" + appointment.getAppointmentId() + " was rescheduled.");
            this.showPage("Appointments");
        }
        catch (DateTimeParseException exception) {
            this.error("Enter the date in YYYY-MM-DD format.");
        }
    }

    private void completeAppointment(Appointment appointment) {
        if (!appointment.getStatus().equalsIgnoreCase("Upcoming")) {
            this.error("Only upcoming appointments can be completed.");
            return;
        }
        int answer = JOptionPane.showConfirmDialog(this, "Mark appointment #" + appointment.getAppointmentId() + " as completed?", "Complete appointment", 0, 3);
        if (answer == 0) {
            this.clinic.completeAppointment(appointment.getAppointmentId());
            this.success("Appointment marked completed.");
            this.showPage("Appointments");
        }
    }

    private void cancelAppointment(Appointment appointment) {
        if (!appointment.getStatus().equalsIgnoreCase("Upcoming")) {
            this.error("Only upcoming appointments can be canceled.");
            return;
        }
        int answer = JOptionPane.showConfirmDialog(this, "Cancel appointment #" + appointment.getAppointmentId() + "?\nIf someone is waiting, the slot will be offered automatically.", "Cancel appointment", 0, 2);
        if (answer == 0) {
            this.clinic.cancelAppointment(appointment.getAppointmentId());
            this.success("Appointment canceled.");
            this.showPage("Appointments");
        }
    }

    private void withSelectedAppointment(JTable table, Consumer<Appointment> action) {
        int row = table.getSelectedRow();
        if (row < 0) {
            this.info("Select an appointment first.", "No appointment selected");
            return;
        }
        int id = (Integer)table.getModel().getValueAt(row, 0);
        for (Appointment appointment : this.clinic.getAppointments()) {
            if (appointment.getAppointmentId() != id) continue;
            action.accept(appointment);
            return;
        }
    }

    private boolean isSlotBooked(int clinicianId, String date, String time) {
        for (Appointment appointment : this.clinic.getAppointments()) {
            if (appointment.getClinicianId() != clinicianId || !appointment.getDate().equalsIgnoreCase(date) || !appointment.getTime().equalsIgnoreCase(time) || !appointment.getStatus().equalsIgnoreCase("Upcoming")) continue;
            return true;
        }
        return false;
    }

    private boolean isSlotBookedExcluding(int appointmentId, int clinicianId, String date, String time) {
        for (Appointment appointment : this.clinic.getAppointments()) {
            if (appointment.getAppointmentId() == appointmentId || appointment.getClinicianId() != clinicianId || !appointment.getDate().equalsIgnoreCase(date) || !appointment.getTime().equalsIgnoreCase(time) || !appointment.getStatus().equalsIgnoreCase("Upcoming")) continue;
            return true;
        }
        return false;
    }

    private long count(List<Appointment> appointments, String status) {
        return appointments.stream().filter(item -> item.getStatus().equalsIgnoreCase(status)).count();
    }

    private JPanel pagePanel() {
        JPanel page = new JPanel();
        page.setBackground(PAGE_BG);
        page.setBorder(new EmptyBorder(24, 28, 34, 28));
        page.setLayout(new BoxLayout(page, 1));
        return page;
    }

    private JPanel cardPanel() {
        JPanel panel = new JPanel();
        panel.setBackground(WHITE);
        panel.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(BORDER), new EmptyBorder(17, 17, 17, 17)));
        return panel;
    }

    private JPanel sectionPanel(String title, String subtitle) {
        JPanel panel = this.cardPanel();
        panel.setLayout(new BorderLayout(0, 15));
        panel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 1000));
        JPanel heading = new JPanel();
        heading.setOpaque(false);
        heading.setLayout(new BoxLayout(heading, 1));
        heading.add(this.label(title, 16, 1, ATENEO));
        heading.add(Box.createVerticalStrut(3));
        heading.add(this.label(subtitle, 11, 0, MUTED));
        panel.add((Component)heading, "North");
        return panel;
    }

    private JLabel label(String text, int size, int style, Color color) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("SansSerif", style, size));
        label.setForeground(color);
        return label;
    }

    private JButton primaryButton(String text) {
        return this.styledButton(text, ATENEO, WHITE);
    }

    private JButton secondaryButton(String text) {
        JButton button = this.styledButton(text, WHITE, ATENEO);
        button.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(SILVER_LAKE), new EmptyBorder(8, 13, 8, 13)));
        return button;
    }

    private JButton styledButton(String text, Color background, Color foreground) {
        JButton button = new JButton(text);
        button.setFont(FONT_MEDIUM);
        button.setBackground(background);
        button.setForeground(foreground);
        button.setFocusPainted(false);
        button.setBorder(new EmptyBorder(9, 14, 9, 14));
        button.setCursor(Cursor.getPredefinedCursor(12));
        return button;
    }

    private JTextField styledTextField() {
        JTextField field = new JTextField();
        field.setFont(FONT);
        field.setForeground(ATENEO);
        field.setBackground(WHITE);
        field.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(BORDER), new EmptyBorder(8, 10, 8, 10)));
        field.setPreferredSize(new Dimension(220, 37));
        return field;
    }

    private <T> JComboBox<T> styledCombo(T[] values) {
        JComboBox<T> combo = new JComboBox<T>(values);
        combo.setFont(FONT);
        combo.setForeground(ATENEO);
        combo.setBackground(WHITE);
        combo.setPreferredSize(new Dimension(220, 37));
        return combo;
    }

    private DefaultTableModel tableModel(String[] columns) {
        return new DefaultTableModel(columns, 0){

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
    }

    private JTable styledTable(DefaultTableModel model) {
        JTable table = new JTable(model);
        table.setFont(FONT);
        table.setForeground(ATENEO);
        table.setBackground(WHITE);
        table.setSelectionBackground(BABY_BLUE);
        table.setSelectionForeground(ATENEO);
        table.setRowHeight(42);
        table.setShowVerticalLines(false);
        table.setGridColor(BORDER);
        table.setIntercellSpacing(new Dimension(0, 1));
        table.setFillsViewportHeight(true);
        table.setAutoCreateRowSorter(true);
        JTableHeader header = table.getTableHeader();
        header.setFont(new Font("SansSerif", 1, 11));
        header.setForeground(ATENEO);
        header.setBackground(new Color(227, 242, 250));
        header.setPreferredSize(new Dimension(0, 38));
        return table;
    }

    private JPanel formPanel(String[] labels, JComponent[] fields) {
        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(WHITE);
        form.setBorder(new EmptyBorder(10, 8, 8, 8));
        GridBagConstraints constraints = new GridBagConstraints();
        constraints.fill = 2;
        constraints.insets = new Insets(5, 5, 5, 5);
        constraints.weightx = 0.0;
        for (int index = 0; index < labels.length; ++index) {
            constraints.gridx = 0;
            constraints.gridy = index;
            constraints.weightx = 0.0;
            form.add((Component)this.label(labels[index], 12, 1, ATENEO), constraints);
            constraints.gridx = 1;
            constraints.weightx = 1.0;
            fields[index].setPreferredSize(new Dimension(260, 37));
            form.add((Component)fields[index], constraints);
        }
        return form;
    }

    private int confirm(JPanel panel, String title, String confirmText) {
        Object[] options = new Object[]{confirmText, "Cancel"};
        return JOptionPane.showOptionDialog(this, panel, title, 2, -1, null, options, options[0]);
    }

    private int positiveInt(String value, String fieldName) {
        try {
            int result = Integer.parseInt(value.trim());
            if (result <= 0) {
                throw new NumberFormatException();
            }
            return result;
        }
        catch (NumberFormatException exception) {
            throw new IllegalArgumentException(fieldName + " must be a positive whole number.");
        }
    }

    private void requireText(String value, String fieldName) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(fieldName + " is required.");
        }
    }

    private void success(String message) {
        JOptionPane.showMessageDialog(this, message, "Success", 1);
    }

    private void info(String message, String title) {
        JOptionPane.showMessageDialog(this, message, title, 1);
    }

    private void error(String message) {
        JOptionPane.showMessageDialog(this, message, "Unable to continue", 0);
    }

    private class NavButton
    extends JButton {
        private boolean selected;

        private NavButton(String text) {
            super(text);
            this.setMaximumSize(new Dimension(Integer.MAX_VALUE, 43));
            this.setHorizontalAlignment(2);
            this.setFont(FONT_MEDIUM);
            this.setForeground(WHITE);
            this.setBackground(ATENEO);
            this.setBorder(new EmptyBorder(11, 13, 11, 13));
            this.setFocusPainted(false);
            this.setContentAreaFilled(true);
            this.setOpaque(true);
            this.setCursor(Cursor.getPredefinedCursor(12));
            this.addMouseListener(new MouseAdapter(){

                @Override
                public void mouseEntered(MouseEvent event) {
                    if (!NavButton.this.selected) {
                        NavButton.this.setBackground(SAPPHIRE);
                    }
                }

                @Override
                public void mouseExited(MouseEvent event) {
                    if (!NavButton.this.selected) {
                        NavButton.this.setBackground(ATENEO);
                    }
                }
            });
        }

        @Override
        public void setSelected(boolean selected) {
            this.selected = selected;
            super.setSelected(selected);
            this.setBackground(selected ? SAPPHIRE : ATENEO);
            this.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createMatteBorder(0, selected ? 3 : 0, 0, 0, BABY_BLUE), new EmptyBorder(11, selected ? 10 : 13, 11, 13)));
        }
    }

    private static class GradientPanel
    extends JPanel {
        @Override
        protected void paintComponent(Graphics graphics) {
            Graphics2D graphics2D = (Graphics2D)graphics.create();
            graphics2D.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
            GradientPaint gradient = new GradientPaint(0.0f, 0.0f, ATENEO, this.getWidth(), this.getHeight(), SAPPHIRE);
            graphics2D.setPaint(gradient);
            graphics2D.fillRect(0, 0, this.getWidth(), this.getHeight());
            graphics2D.dispose();
            super.paintComponent(graphics);
        }

        private GradientPanel() {
            this.setOpaque(false);
        }
    }

    private static class StatusRenderer
    extends DefaultTableCellRenderer {
        private StatusRenderer() {
        }

        @Override
        public Component getTableCellRendererComponent(JTable table, Object value, boolean selected, boolean focus, int row, int column) {
            JLabel label = (JLabel)super.getTableCellRendererComponent(table, value, selected, focus, row, column);
            label.setHorizontalAlignment(0);
            label.setFont(new Font("SansSerif", 1, 10));
            label.setOpaque(true);
            if (!selected) {
                String status = String.valueOf(value);
                if (status.equalsIgnoreCase("Upcoming")) {
                    label.setBackground(BABY_BLUE);
                    label.setForeground(ATENEO);
                } else if (status.equalsIgnoreCase("Completed")) {
                    label.setBackground(ICEBERG);
                    label.setForeground(ATENEO);
                } else {
                    label.setBackground(SILVER_LAKE);
                    label.setForeground(WHITE);
                }
            }
            return label;
        }
    }

    private static class PatientOption {
        private final Patient patient;

        private PatientOption(Patient patient) {
            this.patient = patient;
        }

        public String toString() {
            return this.patient.getName() + "  \u00b7  #" + this.patient.getPatientId();
        }
    }

    private static class ClinicianOption {
        private final Clinician clinician;

        private ClinicianOption(Clinician clinician) {
            this.clinician = clinician;
        }

        public String toString() {
            return "Dr. " + this.clinician.getName() + "  \u00b7  " + this.clinician.getSpecialty();
        }
    }
}
