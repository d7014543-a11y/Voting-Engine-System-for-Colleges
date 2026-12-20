public class StudentLinkedList {

    private static class Node {
        Student data;
        Node next;

        Node(Student data) {
            this.data = data;
        }
    }

    private Node head;

    public boolean add(Student student) {

        if (find(student.getId()) != null) {
            return false;
        }

        Node node = new Node(student);

        if (head == null) {
            head = node;
            return true;
        }

        Node current = head;

        while (current.next != null) {
            current = current.next;
        }

        current.next = node;
        return true;
    }

    public Student find(int id) {

        Node current = head;

        while (current != null) {

            if (current.data.getId() == id) {
                return current.data;
            }

            current = current.next;
        }

        return null;
    }

    public void display() {

        if (head == null) {
            System.out.println("No students registered.");
            return;
        }

        Node current = head;

        while (current != null) {
            System.out.println(
                    current.data.getId() + " - "
                            + current.data.getName()
            );

            current = current.next;
        }
    }
}