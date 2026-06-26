/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pharmcyproject;

/**
 *
 * @author lamees
 */
public class LLstack<E> {
   //-------------------------------- Node Class --------------------------------------- 
    static class Node<E> {

        private E element; // reference to the element stored at this node
        private Node<E> next; // reference to the subsequent node in the list

        public Node(E e, Node<E> n) {
            element = e;
            next = n;
        }
        public E getElement() {
            return element;
        }
        public Node<E> getNext() {
            return next;
        }

        public void setNext(Node<E> n) {
            next = n;
        }

        public void setelement(E element) {
            this.element = element;
        }
    }
    //-------------------------------- End Node Class ---------------------------------------
    
    private Node<E> top;   // reference to the head node 
    private int size;   // number of elements in the LLstack 

    public LLstack() {   // constructs an empty LLstack
        top = null;
        size = 0;    }

    public int size() {    return size;    }
    public boolean isEmpty() {        return size == 0;    }

    public E top() {
        if (isEmpty()) {
            return null;
        }
        return top.getElement();
    }

    public void push(E elem) {
        Node<E> v = new Node<E>(elem, top);   // create and link-in a new node 
        top = v;
        size++;
    }

    public E pop() {
        if (isEmpty())   return null;
        E temp = top.getElement();
        top = top.getNext();   // link-out the former top node 
        size--;
        return temp;
    }
    
    public Medicine searchById(int key) {
        if (isEmpty()) {
            System.out.println("No Medicines");
            return null;
        }
        LLstack<E> temp = new LLstack<>();
        Medicine M = null;
        boolean found = false;
        while (!isEmpty()) {
            Medicine ele = (Medicine) pop();
            if (ele.getID() == key) {
                M = ele;
                found = true;
            }
            temp.push(((E) ele));
        }
        while (!temp.isEmpty()) {
            push(temp.pop());

        }
        if (!found) {
            System.out.println("There is no Medicine with this ID : " + key);
            return null;
        }
        return M;
    }

    public Medicine highestMedicine() {
        if (isEmpty()) {
            System.out.println("No Medicines");
            return null;
        }
        LLstack<E> temp = new LLstack<>();
        Medicine Max = (Medicine) top();
        while (!isEmpty()) {
            Medicine ele = (Medicine) pop();
            if (ele.getPrice() > Max.getPrice()) {
                Max = ele;
            }
            temp.push((E) ele);

        }
        while (!temp.isEmpty()) {
            push(temp.pop());

        }

        return Max;

    }

    public void addMedicine(Medicine Mid) {
        push((E) Mid);
    }

    public void Display() {
        if(isEmpty()){
            System.out.println("The stack is Empty");
        }
        LLstack<E> temp = new LLstack<>();

        while (!isEmpty()) {
            Medicine ele =(Medicine)  pop();
            System.out.println(ele);
            temp.push( (E)ele);
        }
        while (!temp.isEmpty()) {
            push(temp.pop());

        }

    }
}
