class Node {
    int data;
    Node next;
    Node(int data) {
        this.data = data;
        this.next = null;
    }
}
public class SingleLinkedlist {
    Node head = null;
    void insertBegin(int data) {
        Node newNode = new Node(data);
        newNode.next = head;
        head = newNode;
    }
    void insertEnd(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
            return;
        }
        Node temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = newNode;
    }
    void search(int key) {
    Node temp = head;
    while (temp != null) {
        if (temp.data == key) {
            System.out.println("Found");
            return;
        }
        temp = temp.next;
    }
    System.out.println("Not Found");
}
    void delete(int key) {
    Node temp = head;
    if (head.data == key) {
        head = head.next;
        return;
    }
    while (temp.next != null) {
        if (temp.next.data == key) {
            temp.next = temp.next.next;
            return;
        }
        temp = temp.next;
    }
}
    void display() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }
    public static void main(String[] args) {
        SingleLinkedlist list = new SingleLinkedlist();
        list.insertBegin(10);
        list.insertBegin(20);
        list.insertEnd(30);
        list.insertEnd(40);
        list.search(10);
        list.search(50);
        list.delete(30);
        list.display();
    }
}