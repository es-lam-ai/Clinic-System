
// Role 1: Patient : Amr Hany Ahmed - 25102306

import java.util.ArrayList;
import java.util.List;

public class PatientBST {
    private Node root = null;

    public boolean insert(Patient patient) {
        if (this.search(patient.getPatientId()) != null) {
            return false;
        }
        this.root = this.insertRec(this.root, patient);
        return true;
    }

    private Node insertRec(Node current, Patient patient) {
        if (current == null) {
            return new Node(this, patient);
        }
        if (patient.getPatientId() < current.data.getPatientId()) {
            current.left = this.insertRec(current.left, patient);
        } else if (patient.getPatientId() > current.data.getPatientId()) {
            current.right = this.insertRec(current.right, patient);
        }
        return current;
    }

    public Patient search(int patientId) {
        return this.searchRec(this.root, patientId);
    }

    private Patient searchRec(Node current, int patientId) {
        if (current == null) {
            return null;
        }
        if (patientId == current.data.getPatientId()) {
            return current.data;
        }
        if (patientId < current.data.getPatientId()) {
            return this.searchRec(current.left, patientId);
        }
        return this.searchRec(current.right, patientId);
    }

    public void displayAll() {
        if (this.root == null) {
            System.out.println("No patients are registered in the clinic yet.");
            return;
        }
        System.out.println("\n--- Registered Patients ---");
        this.inOrderRec(this.root);
    }

    private void inOrderRec(Node current) {
        if (current != null) {
            this.inOrderRec(current.left);
            current.data.displayInfo();
            this.inOrderRec(current.right);
        }
    }

    public boolean isEmpty() {
        return this.root == null;
    }

    public List<Patient> toList() {
        ArrayList<Patient> result = new ArrayList<Patient>();
        this.addInOrder(this.root, result);
        return result;
    }

    private void addInOrder(Node current, List<Patient> result) {
        if (current != null) {
            this.addInOrder(current.left, result);
            result.add(current.data);
            this.addInOrder(current.right, result);
        }
    }

    private class Node {
        Patient data;
        Node left;
        Node right;

        Node(PatientBST patientBST, Patient data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }
}
