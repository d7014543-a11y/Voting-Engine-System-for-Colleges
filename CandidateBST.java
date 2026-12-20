public class CandidateBST {

    private static class Node {
        Candidate data;
        Node left;
        Node right;

        Node(Candidate data) {
            this.data = data;
        }
    }

    private Node root;

    public void insert(Candidate candidate) {
        root = insert(root, candidate);
    }

    private Node insert(Node node, Candidate candidate) {

        if (node == null) {
            return new Node(candidate);
        }

        if (candidate.getId() < node.data.getId()) {
            node.left = insert(node.left, candidate);
        }
        else if (candidate.getId() > node.data.getId()) {
            node.right = insert(node.right, candidate);
        }

        return node;
    }

    public void displayInOrder() {

        if (root == null) {
            System.out.println("No candidates available.");
            return;
        }

        displayInOrder(root);
    }

    private void displayInOrder(Node node) {

        if (node != null) {

            displayInOrder(node.left);

            System.out.println(node.data);

            displayInOrder(node.right);
        }
    }
}