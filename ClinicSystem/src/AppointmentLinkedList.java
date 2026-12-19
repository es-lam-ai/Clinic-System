// Role 3: Appointment : Abdelrahman Mohamed Ahmed - 25102377


import java.util.ArrayList;
import java.util.List;

public class AppointmentLinkedList {
    private Node head = null;
    private int size = 0;

    public void addAppointment(Appointment app) {
        Node newNode = new Node(this, app);
        if (this.head == null) {
            this.head = newNode;
        } else {
            Node current = this.head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
        }
        ++this.size;
    }

    public Appointment findById(int appointmentId) {
        Node current = this.head;
        while (current != null) {
            if (current.data.getAppointmentId() == appointmentId) {
                return current.data;
            }
            current = current.next;
        }
        return null;
    }

    public boolean isSlotBooked(int clinicianId, String date, String time) {
        Node current = this.head;
        while (current != null) {
            Appointment app = current.data;
            if (app.getClinicianId() == clinicianId && app.getDate().equalsIgnoreCase(date) && app.getTime().equalsIgnoreCase(time) && app.getStatus().equalsIgnoreCase("Upcoming")) {
                return true;
            }
            current = current.next;
        }
        return false;
    }

    public void sortByDate() {
        boolean swapped;
        if (this.head == null || this.head.next == null) {
            return;
        }
        do {
            swapped = false;
            Node current = this.head;
            while (current.next != null) {
                String nextKey;
                String currentKey = current.data.getDate() + " " + current.data.getTime();
                if (currentKey.compareTo(nextKey = current.next.data.getDate() + " " + current.next.data.getTime()) > 0) {
                    Appointment temp = current.data;
                    current.data = current.next.data;
                    current.next.data = temp;
                    swapped = true;
                }
                current = current.next;
            }
        } while (swapped);
    }

    public void displayAll() {
        if (this.head == null) {
            System.out.println("No appointments found yet.");
            return;
        }
        Node current = this.head;
        while (current != null) {
            current.data.displayInfo();
            current = current.next;
        }
    }

    public void displayByDate(String date) {
        boolean found = false;
        Node current = this.head;
        while (current != null) {
            if (current.data.getDate().equalsIgnoreCase(date)) {
                current.data.displayInfo();
                found = true;
            }
            current = current.next;
        }
        if (!found) {
            System.out.println("No appointments scheduled on " + date + ".");
        }
    }

    public void displayByClinician(int clinicianId) {
        boolean found = false;
        Node current = this.head;
        while (current != null) {
            if (current.data.getClinicianId() == clinicianId) {
                current.data.displayInfo();
                found = true;
            }
            current = current.next;
        }
        if (!found) {
            System.out.println("No appointments found for Doctor ID: " + clinicianId + ".");
        }
    }

    public void displayByStatus(String status) {
        boolean found = false;
        Node current = this.head;
        while (current != null) {
            if (current.data.getStatus().equalsIgnoreCase(status)) {
                current.data.displayInfo();
                found = true;
            }
            current = current.next;
        }
        if (!found) {
            System.out.println("No " + status + " appointments found.");
        }
    }

    public void displayStatusCounts() {
        int upcoming = 0;
        int completed = 0;
        int canceled = 0;
        Node current = this.head;
        while (current != null) {
            String status = current.data.getStatus();
            if (status.equalsIgnoreCase("Upcoming")) {
                ++upcoming;
            } else if (status.equalsIgnoreCase("Completed")) {
                ++completed;
            } else if (status.equalsIgnoreCase("Canceled")) {
                ++canceled;
            }
            current = current.next;
        }
        System.out.println("\n--- Appointment Summary ---");
        System.out.println("Upcoming  : " + upcoming);
        System.out.println("Completed : " + completed);
        System.out.println("Canceled  : " + canceled);
        System.out.println("Total     : " + this.size);
    }

    public boolean isEmpty() {
        return this.head == null;
    }

    public int getSize() {
        return this.size;
    }

    public List<Appointment> toList() {
        ArrayList<Appointment> result = new ArrayList<Appointment>();
        Node current = this.head;
        while (current != null) {
            result.add(current.data);
            current = current.next;
        }
        return result;
    }

    private class Node {
        Appointment data;
        Node next;

        Node(AppointmentLinkedList appointmentLinkedList, Appointment data) {
            this.data = data;
            this.next = null;
        }
    }
}
