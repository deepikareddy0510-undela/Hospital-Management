
public class TreeNode {

    int patientId;
    String patientName;
    TreeNode left;
    TreeNode right;

    public TreeNode(int patientId, String patientName) {
        this.patientId = patientId;
        this.patientName = patientName;
        this.left = null;
        this.right = null;
    }
}
