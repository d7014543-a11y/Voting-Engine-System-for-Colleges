public class ActivityStack {

    private String[] items;
    private int top = -1;

    public ActivityStack(int capacity) {
        items = new String[capacity];
    }

    public void push(String item) {

        if (top == items.length - 1) {
            System.out.println("Activity history is full.");
            return;
        }

        items[++top] = item;
    }

    public void display() {

        if (top == -1) {
            System.out.println("No activities recorded.");
            return;
        }

        System.out.println("Recent activities (latest first):");

        for (int i = top; i >= 0; i--) {
            System.out.println(items[i]);
        }
    }
}