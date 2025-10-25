public class Tree<T> {
    public TreeNode<T> root;

    public Tree(TreeNode<T> root) {
        this.root = root;
    }

    public void printTree() {
        printTreeRecursive(root, 0);
    }

    private void printTreeRecursive(TreeNode<T> node, int level) {

        if (node == null) {
            return;
        }

        for (int i = 0; i < level; i++) {
            System.out.print("  ");
        }
        System.out.println("- " + node.data);

        for (TreeNode<T> child : node.children) {
            printTreeRecursive(child, level + 1);
        }
    }
}