// Role 2: Clinician : Yassin Islam Ahmed - 24100666

import java.util.ArrayList;
import java.util.List;

public class WaitingQueue {
    private Node front = null;
    private Node rear = null;
    private int size = 0;

    public void enqueue(Patient patient) {
        if (this.contains(patient.getPatientId())) {
            System.out.println(patient.getName() + " is already on this waiting list.");
            return;
        }
        Node newNode = new Node(this, patient);
        if (this.rear == null) {
            this.front = this.rear = newNode;
        } else {
            this.rear.next = newNode;
            this.rear = newNode;
        }
        ++this.size;
    }

    public Patient dequeue() {
        if (this.isEmpty()) {
            return null;
        }
        Patient nextPatient = this.front.data;
        this.front = this.front.next;
        if (this.front == null) {
            this.rear = null;
        }
        --this.size;
        return nextPatient;
    }

    public Patient peek() {
        if (this.isEmpty()) {
            return null;
        }
        return this.front.data;
    }

    public boolean contains(int patientId) {
        Node current = this.front;
        while (current != null) {
            if (current.data.getPatientId() == patientId) {
                return true;
            }
            current = current.next;
        }
        return false;
    }

    public boolean isEmpty() {
        return this.front == null;
    }

    public int getSize() {
        return this.size;
    }

    public void displayQueue() {
        if (this.isEmpty()) {
            System.out.println("No patients are currently waiting.");
            return;
        }
        Node current = this.front;
        int position = 1;
        while (current != null) {
            System.out.println(position + ". " + current.data.getName() + " (ID: " + current.data.getPatientId() + " | Contact: " + current.data.getContactInfo() + ")");
            current = current.next;
            ++position;
        }
    }

    public List<Patient> toList() {
        ArrayList<Patient> result = new ArrayList<Patient>();
        Node current = this.front;
        while (current != null) {
            result.add(current.data);
            current = current.next;
        }
        return result;
    }

    private class Node {
        Patient data;
        Node next;

        Node(WaitingQueue waitingQueue, Patient data) {
            this.data = data;
            this.next = null;
        }
    }
}
