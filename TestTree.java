
public class TestTree {

    public static void main(String[] args) {

        BinarySearchTree tree = new BinarySearchTree();

        // Insert sample patients
        tree.insert(103, "Ravi");
        tree.insert(101, "Priya");
        tree.insert(105, "Arun");
        tree.insert(102, "Meena");

        System.out.println("=== INORDER TRAVERSAL ===");
        tree.inorder();

        System.out.println("\n=== PREORDER TRAVERSAL ===");
        tree.preorder();

        System.out.println("\n=== POSTORDER TRAVERSAL ===");
        tree.postorder();

        System.out.println("\n=== SEARCH PATIENT ===");
        TreeNode result = tree.search(102);

        if (result != null) {
            System.out.println("Patient found: " + result.patientName);
        } else {
            System.out.println("Patient not found.");
        }
    }
}
