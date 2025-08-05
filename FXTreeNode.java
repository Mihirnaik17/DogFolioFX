//Mihir Naik
//115348123
//R04
/**
 * Represents a node in a tree structure used in a JavaFX component tree.
 */
public class FXTreeNode {

    private String text;
    private ComponentType type;
    private FXTreeNode parent;
    private FXTreeNode children [];
    private final int maxChildren = 10;
    private FXTreeNode left, right;

    /**
     * Constructs an FXTreeNode with the specified text, type, and parent.
     *
     * @param text The text associated with this node.
     * @param type The type of component represented by this node.
     * @param parent The parent node of this node.
     */
    public FXTreeNode(String text, ComponentType type, FXTreeNode parent){
        this.text = text;
        this.type = type;
        this.parent = parent;
        this.children = new FXTreeNode[maxChildren];
        left = null;
        right = null;
    }

    /**
     * Constructs an FXTreeNode with the specified text and type.
     *
     * @param text The text associated with this node.
     * @param type The type of component represented by this node.
     */
    public FXTreeNode(String text, ComponentType type){
        this.text = text;
        this.type = type;
        this.parent = null;
        this.children = new FXTreeNode[maxChildren];
        left = null;
        right = null;
    }

    /**
     * Gets the text associated with this node.
     *
     * @return The text associated with this node.
     */
    public String getText() {
        return text;
    }

    /**
     * Sets the text associated with this node.
     *
     * @param text The text to be set for this node.
     */
    public void setText(String text) {
        this.text = text;
    }

    /**
     * Gets the left child node of this node.
     *
     * @return The left child node of this node.
     */
    public FXTreeNode getLeft(){
        return left;
    }

    /**
     * Gets the right child node of this node.
     *
     * @return The right child node of this node.
     */
    public FXTreeNode getRight(){
        return right;
    }

    /**
     * Sets the left child node of this node.
     *
     * @param left The left child node to be set for this node.
     */
    public void setLeft(FXTreeNode left){
        this.left = left;
    }

    /**
     * Sets the right child node of this node.
     *
     * @param right The right child node to be set for this node.
     */
    public void setRight(FXTreeNode right){
        this.right = right;
    }

    /**
     * Gets the type of component represented by this node.
     *
     * @return The type of component represented by this node.
     */
    public ComponentType getType() {
        return type;
    }

    /**
     * Sets the type of component represented by this node.
     *
     * @param type The type of component to be set for this node.
     */
    public void setType(ComponentType type) {
        this.type = type;
    }

    /**
     * Gets the parent node of this node.
     *
     * @return The parent node of this node.
     */
    public FXTreeNode getParent() {
        return parent;
    }

    /**
     * Sets the parent node of this node.
     *
     * @param parent The parent node to be set for this node.
     */
    public void setParent(FXTreeNode parent) {
        this.parent = parent;
    }

    /**
     * Gets the children nodes of this node.
     *
     * @return The children nodes of this node.
     */
    public FXTreeNode[] getChildren() {
        return children;
    }

    /**
     * Sets the children nodes of this node.
     *
     * @param children The children nodes to be set for this node.
     */
    public void setChildren(FXTreeNode[] children) {
        this.children = children;
    }

    /**
     * Gets the maximum number of children allowed for this node.
     *
     * @return The maximum number of children allowed for this node.
     */
    public int getMaxChildren() {
        return maxChildren;
    }
}
