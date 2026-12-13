
public class BinarySearchTree {

    TreeNode root;

    // Insert a patient into the Binary Search Tree
    public void insert(int patientId, String patientName) {
        root = insertNode(root, patientId, patientName);
    }

    private TreeNode insertNode(
            TreeNode current, int patientId, String patientName) {

        if (current == null) {
            return new TreeNode(patientId, patientName);
        }

        if (patientId < current.patientId) {
            current.left = insertNode(
                current.left, patientId, patientName);
        } else if (patientId > current.patientId) {
            current.right = insertNode(
                current.right, patientId, patientName);
        } else {
            System.out.println("Patient ID already exists.");
        }

        return current;
    }

    // Inorder: Left, Root, Right
    public void inorder() {
        inorderTraversal(root);
    }

    private void inorderTraversal(TreeNode node) {
        if (node != null) {
            inorderTraversal(node.left);
            System.out.println(
                node.patientId + " - " + node.patientName);
            inorderTraversal(node.right);
        }
    }

    // Preorder: Root, Left, Right
    public void preorder() {
        preorderTraversal(root);
    }

    private void preorderTraversal(TreeNode node) {
        if (node != null) {
            System.out.println(
                node.patientId + " - " + node.patientName);
            preorderTraversal(node.left);
            preorderTraversal(node.right);
        }
    }

    // Postorder: Left, Right, Root
    public void postorder() {
        postorderTraversal(root);
    }

    private void postorderTraversal(TreeNode node) {
        if (node != null) {
            postorderTraversal(node.left);
            postorderTraversal(node.right);
            System.out.println(
                node.patientId + " - " + node.patientName);
        }
    }

    // Search for a patient by ID
    public TreeNode search(int patientId) {
        TreeNode current = root;

        while (current != null) {
            if (patientId == current.patientId) {
                return current;
            }

            if (patientId < current.patientId) {
                current = current.left;
            } else {
                current = current.right;
            }
        }

        return null;
    }
}
