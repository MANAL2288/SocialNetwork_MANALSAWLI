package project;

/**
 * project.Tree represents a binary search tree (BST) used to store messages
 * on a profile's wall in a sorted order based on Comparable values.
 *
 * Each node stores a value (usually a Message) and references to left and right children.
 *
 * Manal Sawli
 */
public class Tree {

    /**
     * Inner class TreeNode represents a node in the tree.
     * Each node stores a value and references to left and right children.
     */
    public class TreeNode {
        private Comparable value; // Value stored in the node (a Message)
        private TreeNode left;    // Left child node
        private TreeNode right;   // Right child node

        /**
         * Constructor for TreeNode
         * @param value value to store in the node
         */
        public TreeNode(Comparable value) {
            this.value = value;
        }

        /**
         * Getter for the node's value
         * @return value stored in the node
         */
        public Comparable getValue() {
            return value;
        }
    }

    protected TreeNode root; // Root of the tree

    /**
     * Constructor for Tree
     * Initializes an empty tree
     */
    public Tree() {
        root = null;
    }

    /**
     * Insert a new element into the tree
     * @param element element to insert (must be Comparable)
     */
    public void insert(Comparable element) {
        root = insertRec(root, element);
    }

    /**
     * Recursive helper method to insert an element into the tree
     * @param current current node being checked
     * @param element element to insert
     * @return the updated node
     */
    private TreeNode insertRec(TreeNode current, Comparable element) {
        if (current == null) {
            return new TreeNode(element);
        }

        // Go left if element is smaller
        if (element.compareTo(current.value) < 0) {
            current.left = insertRec(current.left, element);
        }
        // Go right if element is larger
        else if (element.compareTo(current.value) > 0) {
            current.right = insertRec(current.right, element);
        }

        // Return current node if equal (no duplicates)
        return current;
    }

    /**
     * Traverse the tree in-order and perform a given action on each node
     * @param action an implementation of TreeAction
     */
    public void traverseInOrder(TreeAction action) {
        traverseRec(root, action);
    }

    /**
     * Recursive helper for in-order traversal
     * @param node current node
     * @param action action to run on each node
     */
    private void traverseRec(TreeNode node, TreeAction action) {
        if (node != null) {
            traverseRec(node.left, action);   // Visit left subtree
            action.run(node);                 // Run action on current node
            traverseRec(node.right, action);  // Visit right subtree
        }
    }

    /**
     * Abstract class for actions to perform on tree nodes during traversal
     */
    public static abstract class TreeAction {
        public abstract void run(TreeNode n);
    }
}
