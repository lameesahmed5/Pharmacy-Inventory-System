/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pharmcyproject;

import java.util.Scanner;

/**
 *
 * @author lamees
 */
public class InventoryandSales {private LLstack<Medicine> stock = new LLstack<Medicine>();
    private LLQueue<Prescription> prescriptions = new LLQueue<>();

    private String name;
    Scanner input = new Scanner(System.in);

    public InventoryandSales(String name) {
        this.name = name;
        fillDate();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void addMedicine() {

        System.out.print("Enter Medicine ID: ");
        int ID = input.nextInt();
        input.nextLine();

        System.out.print("Enter Medicine Name: ");
        String name = input.nextLine();
        System.out.print("Enter Quantity: ");
        int quantity = input.nextInt();
        System.out.print("Enter Price: ");
        double price = input.nextDouble();


            
            Medicine Mi = new Medicine( ID, name, quantity, price);
        
        stock.addMedicine(Mi);

        System.out.println("Medicine added successfully");
    }

    public void searchMedicine() {

        System.out.println("Enter Medicine id: ");
        int id = input.nextInt();

        Medicine medicine = stock.searchById(id);

        if (medicine == null) {
            System.out.println("Invalid id");
            return;
        }
        System.out.println("Medicine Info: ");
        medicine.displayMedicine();

    }

    public void fillDate() {

        Medicine p1 = new Medicine(4, "Aspirin", 200, 10);
        Medicine p2 = new Medicine(5, "Panadol", 300, 15);
        Medicine p3 = new Medicine(6, "Fifadol", 150, 12);
        stock.addMedicine(p1);
        stock.addMedicine(p2);
        stock.addMedicine(p3);

        p1.setQuantity(p1.getQuantity() - 1);
        p2.setQuantity(p2.getQuantity() - 1);
        p3.setQuantity(p3.getQuantity() - 1);

        Medicine m1 = new Medicine(4, "Aspirin", 1, 10);
        Medicine m2 = new Medicine(5, "Panadol", 1, 15);
        Medicine m3 = new Medicine(6, "Fifadol", 1, 12);

        SinglyLinkedList<Medicine> MedicineList = new SinglyLinkedList<>();

        MedicineList.addLast(m1);
        MedicineList.addLast(m2);
        MedicineList.addLast(m3);

        Prescription pre1 = new Prescription("Lama", MedicineList);

        prescriptions.enqueue(pre1);

    }

    public void addPrescription() {
        System.out.println("How many Medicines you want added: ");
        int size = input.nextInt();

        SinglyLinkedList<Medicine> MedicineList = new SinglyLinkedList<>();
        for (int i = 0; i < size;) {

            System.out.println("Enter Medicine id: ");
            int id = input.nextInt();

            Medicine M = stock.searchById(id);

            if (M != null) {

                System.out.println("Enter quantity: ");
                int quantity = input.nextInt();

                if (M.getQuantity()<quantity) {
                    System.out.println("The quantity available: " + M.getQuantity());
                    System.out.println("Try again");
                    continue;
                }
                i++;
                M.setQuantity(M.getQuantity() - quantity);
                Medicine Mid=new Medicine(M.getID(),M.getName(),quantity,M.getPrice());
                    MedicineList.addLast(Mid);
                }
                else {
                System.out.println("Invalid id ..");
            }
        }

        System.out.println("Enter patient name: ");
        String name = input.next();
        Prescription pre = new Prescription(name, MedicineList);

        prescriptions.enqueue(pre);

        System.out.println("The prescription added.");

        pre.displayPrescription();

    }

    public void showPrescriptionInfo() {

        System.out.println("Enter id prescription: ");
        int id = input.nextInt();

        if (prescriptions.prescriptionInfo(id) != null) {
            prescriptions.prescriptionInfo(id).displayPrescription();
        } else {
            System.out.println("Invalid id prescription");
        }
    }

    public void DisplayPrescription() {
        prescriptions.DisplayPrescription();
    }

    public void NextPrescription() {
        prescriptions.NextPrescription();
    }

    public void displayAllMedicines() {
        stock.Display();
    }

    public void highestMedicine() {
        System.out.println("The highest Medicine price is: \n" + stock.highestMedicine());
    }

}
