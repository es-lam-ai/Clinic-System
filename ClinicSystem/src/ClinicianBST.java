 // Role 2: Clinician : Yassin Islam Ahmed - 24100666

import java.util.ArrayList;
import java.util.List;

public class ClinicianBST {
    private Node root = null;

    public boolean insert(Clinician clinician) {
        if (this.search(clinician.getClinicianId()) != null) {
            return false;
        }
        this.root = this.insertRec(this.root, clinician);
        return true;
    }

    private Node insertRec(Node current, Clinician clinician) {
        if (current == null) {
            return new Node(this, clinician);
        }
        if (clinician.getClinicianId() < current.data.getClinicianId()) {
            current.left = this.insertRec(current.left, clinician);
        } else if (clinician.getClinicianId() > current.data.getClinicianId()) {
            current.right = this.insertRec(current.right, clinician);
        }
        return current;
    }

    public Clinician search(int clinicianId) {
        return this.searchRec(this.root, clinicianId);
    }

    private Clinician searchRec(Node current, int clinicianId) {
        if (current == null) {
            return null;
        }
        if (clinicianId == current.data.getClinicianId()) {
            return current.data;
        }
        if (clinicianId < current.data.getClinicianId()) {
            return this.searchRec(current.left, clinicianId);
        }
        return this.searchRec(current.right, clinicianId);
    }

    public void displayAll() {
        if (this.root == null) {
            System.out.println("No doctors are registered in the clinic yet.");
            return;
        }
        System.out.println("\n--- Our Clinic Doctors ---");
        this.inOrderRec(this.root);
    }

    private void inOrderRec(Node current) {
        if (current != null) {
            this.inOrderRec(current.left);
            current.data.displayInfo();
            current.data.displaySchedule();
            System.out.println("----------------------------------------");
            this.inOrderRec(current.right);
        }
    }

    public boolean isEmpty() {
        return this.root == null;
    }

    public List<Clinician> toList() {
        ArrayList<Clinician> result = new ArrayList<Clinician>();
        this.addInOrder(this.root, result);
        return result;
    }

    private void addInOrder(Node current, List<Clinician> result) {
        if (current != null) {
            this.addInOrder(current.left, result);
            result.add(current.data);
            this.addInOrder(current.right, result);
        }
    }

    private class Node {
        Clinician data;
        Node left;
        Node right;

        Node(ClinicianBST clinicianBST, Clinician data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }
}
