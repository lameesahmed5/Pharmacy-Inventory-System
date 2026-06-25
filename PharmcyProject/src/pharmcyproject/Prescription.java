/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pharmcyproject;

/**
 *
 * @author lamees
 */
public class Prescription {
    private int prescriptionID;
    private String patientName;
    private SinglyLinkedList<Medicine> Medicines;
    private static int count;

    Prescription(String patientName, SinglyLinkedList<Medicine> Medicines) {
        this.prescriptionID = ++count;
        this.patientName = patientName;
        this.Medicines = Medicines;

    }

    void addMedicine(Medicine medicine) {
        Medicines.addLast(medicine);
    }

    public double calculateTotal() {
        return Medicines.calculateTotal();
    }

    public static int getCount() {
        return count;
    }

    public static void setCount(int count) {
        Prescription.count = count;
    }

    void displayPrescription() {
        System.out.println("Prescription ID: " + prescriptionID + ", Patient Name: " + patientName +"\nMedicines:");

        Medicines.printMedicine();
        printBill();
    }

    public int getPrescriptionID() {
        return prescriptionID;
    }

    public void setPrescriptionID(int prescriptionID) {
        this.prescriptionID = prescriptionID;
    }

    public String getPatientName() {
        return patientName;
    }

    public void setPatientName(String patientName) {
        this.patientName = patientName;
    }

    public SinglyLinkedList<Medicine> getMedicines() {
        return Medicines;
    }

    public void setMedicine(SinglyLinkedList<Medicine> Medicines) {
        this.Medicines = Medicines;
    }

    public String Medicines() {

        return Medicines.returnList();
    }

    @Override
    public String toString() {

        return String.format("Prescription ID: %d\nPatient name: %s\nMedicines: \n", prescriptionID, patientName, Medicines);
    }

    public void printBill() {
        System.out.println("Total cost is: " + calculateTotal());
    }

}
