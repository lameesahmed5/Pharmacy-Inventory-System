/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pharmcyproject;

/**
 *
 * @author lamees
 */
public class Medicine {

    private int ID;
    private String name;
    private int quantity;
    private double price;

    // Constructor
    public Medicine(int ID, String name, int quantity, double price) {
        this.ID = ID;
        this.name = name;
        this.quantity = quantity;
        this.price = price;
    }

    public int getID() {
        return ID;
    }

    public void setID(int ID) {
        this.ID = ID;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {

        if (this.quantity < 0) {
            System.out.println("Invalid quantity of Medicine ");
        }
        this.quantity = quantity;
    }


    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void displayMedicine() {
        System.out.println("ID: " + ID + ", Name: " + name + ", Quantity: " + quantity + ", Price: " + price);
    }

    @Override
    public String toString() {
        return "ID: " + ID + ", Name: " + name + ", Quantity: " + quantity + ", Price: " + price + " ";
    }
}
