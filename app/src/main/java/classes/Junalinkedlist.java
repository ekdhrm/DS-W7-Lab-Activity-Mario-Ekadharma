package classes;

public class Junalinkedlist {
    Junanode head;

    public Junalinkedlist(){
        this.head = null;
    }

    public void tambahDepan(int data){
        Junanode newNode = new Junanode(data);
        newNode.next = head;
        head = newNode;
    }

    public void kasihLiat() {
        Junanode current = head;

        while (current != null) {
            System.out.print(current.data + " -> ");
            current = current.next;
        }
        System.out.println("null");
    }

    public void tambahBelakang(int data) {
        Junanode newNode = new Junanode(data);

        if (head == null) {
            head = newNode;
            return;
        }

        Junanode current = head;
        while (current.next != null) {
            current = current.next;
        }
        current.next = newNode;
    }

    public boolean cari(int key) {
        Junanode current = head;

        while (current != null) {
            if (current.data == key) {
                return true;
            }
            current = current.next;
        }
        return false;
    }

    public void kasihHilang(int key) {
        if (head == null) {
            System.out.println("List is empty.");
            return;
        }

        if (head.data == key) {
            head = head.next;
            return;
        }

        Junanode current = head;

        while (current.next != null && current.next.data != key) {
            current = current.next;
        }

        if (current.next == null) {
            System.out.println("Value not found.");
        } else {
            current.next = current.next.next;
        }
    }
}
