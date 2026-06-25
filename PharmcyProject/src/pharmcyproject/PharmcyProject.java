/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pharmcyproject;

import java.util.InputMismatchException;
import java.util.Scanner;

/**
 *
 * @author lamees
 */
public class PharmcyProject {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        InventoryandSales New = new InventoryandSales(" Pharmacy Inventory And Sales System ");
        System.out.println("*** Welcome To " + New.getName() + " ***");
        int option = 0;
        do {
            try {

                System.out.println(
                        "1.  Add Medicine\n"
                        + "2.  Search Medicine\n"
                        + "3.  Display all  Medicine in stock\n"
                        + "4.  highest priced Medicine\n"
                        + "5.  add Prescription\n"
                        + "6.  Find Prescription \n"
                        + "7.  Display all Prescriptions\n"
                        + "8.  Next Prescription \n"
                        + "9.  Exit ");
                System.out.println("Your Choice: ");

                option = input.nextInt();
                switch (option) {

                    case 1:
                        New.addMedicine();
                        System.out.println("");
                        break;

                    case 2:
                        New.searchMedicine();
                        System.out.println("");
                        break;

                    case 3:
                        New.displayAllMedicines();
                        System.out.println("");
                        break;

                    case 4:
                        New.highestMedicine();
                        System.out.println("");
                        break;

                    case 5:
                        New.addPrescription();
                        System.out.println("");
                        break;

                    case 6:
                        New.showPrescriptionInfo();
                        System.out.println("");
                        break;

                    case 7:
                        New.DisplayPrescription();
                        System.out.println("");
                        break;

                    case 8:
                        New.NextPrescription();
                        System.out.println("");
                        break;

                    case 9:
                        System.out.println("*************See you next time*************");
                        break;

                    default:
                        System.out.println("Invalid Choice ,Try Again");
                }
            } catch (InputMismatchException e) {
                System.err.println("Invalid input");
                input.next();
            }
        } while (option
                != 9);

    }
}
