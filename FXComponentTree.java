//Mihir Naik
//115348123
//R04
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Arrays;
import java.util.Scanner;

/**
 * Represents a component tree used in a JavaFX application.
 */

public class FXComponentTree {
    
    private FXTreeNode root;
    private FXTreeNode cursor;
/**
     * Constructs an empty FXComponentTree with no root node and cursor.
     */

    public FXComponentTree(){
        this.root = null;
        this.cursor = null;
    }
    /**
     * Moves the cursor to the root node of the tree.
     */


    public void cursorToRoot(){
        if(root == null){
            return;
        }
        cursor = root;
        return ;
    }

    public boolean isEmpty(){
        return (root == null);
    }


    public FXTreeNode getRoot(){
        return root;
    }

    /**
     * Deletes a child node at the specified index from the cursor node.
     *
     * @param index The index of the child node to be deleted.
     * @throws IndexOutOfBoundsException if the index is out of bounds.
     */


    public void deleteChild(int index) throws IndexOutOfBoundsException{
        if(index < 1 || index > cursor.getChildren().length){
            throw new IndexOutOfBoundsException("IndexOutOfBounds");
        }
        FXTreeNode[] tempChild = cursor.getChildren();
        if(cursor.getChildren()[index-1] == null){
            return;
        }
        FXTreeNode deletedChild = tempChild[index-1];
        if(cursor.getChildren()[index-1+1] == null){
            cursor.getChildren()[index-1] = null;
            return;
        }
        for (int i = index - 1; i < tempChild.length - 1; i++) {
            tempChild[i] = tempChild[i + 1];
        }
        tempChild[tempChild.length - 1] = null;
        System.out.println(deletedChild.getType()+" removed");
        return ;
    }   

    /**
     * Sets the text of the cursor node.
     *
     * @param text The text to be set.
     */


    public void setTextAtCursor(String text){
        if(cursor == null){
            System.out.println("Cannot edit text");
            return;
        }
        if(cursor.getText() == null){
            System.out.println("Cannot edit text");
            return; 
        }
        cursor.setText(text);
    }

     /**
     * Moves the cursor to the child node at the specified index.
     *
     * @param index The index of the child node.
     */


    public void cursorToChild(int index){
        if(cursor.getChildren() == null){
            return;
        }
        cursor = cursor.getChildren()[index-1];
        System.out.println("Cursor Moved to " + cursor.getType()+": "+cursor.getText());
        return;
    }

    /**
     * Moves the cursor to the parent node of the current cursor node.
     */


    public void cursorToParent(){
        if(cursor == root){
            return; 
        }
        FXTreeNode temp = cursor;
        FXTreeNode parent = root;
        searchParentNode(temp,parent);
    }
    public void searchParentNode(FXTreeNode temp, FXTreeNode parent){
        FXTreeNode[] children = parent.getChildren();
        for (int i = 0; i < children.length; i++){
            FXTreeNode child = children[i];
            if (child == temp) {
                cursor = parent;
                System.out.println("Cursor Moved to " + parent.getType());
                return;
            } else if (child != null) {
                searchParentNode(child, child);
            }
        }
    }

    /**
     * Adds a new child node at the specified index with the given node.
     *
     * @param index The index where the new node will be added.
     * @param node The node to be added as a child.
     * @throws IndexOutOfBoundsException if the index is out of bounds.
     */


    public void addChild(int index, FXTreeNode node) throws IndexOutOfBoundsException{
    
        if(index < 1 || index > cursor.getChildren().length){
            throw new IndexOutOfBoundsException("IndexOutOfBounds");
        }
        //FXTreeNode[] tempChild = cursor.getChildren();
        if (cursor.getChildren()[index - 1] == null) {
            cursor.getChildren()[index - 1] = node;
            System.out.println("Added");
            return;
        }
        if (index < cursor.getChildren().length-1 && cursor.getChildren()[index] == null) {
            cursor.getChildren()[index] = cursor.getChildren()[index - 1];
            cursor.getChildren()[index - 1] = node;
            return;
        }
        for (int i = cursor.getChildren().length - 1; i > index - 1; i--) {
            cursor.getChildren()[i] = cursor.getChildren()[i - 1];
        }
        cursor.getChildren()[index - 1] = node;
        //System.out.println(cursor.getChildren()[index -1].getText());
        System.out.println("Added");
        return;
    }

    /**
     * Reads component tree data from a file and constructs the tree.
     *
     * @param filename The name of the file to read from.
     * @return The constructed component tree.
     * @throws FileNotFoundException if the file is not found.
     */
    
    
    public FXComponentTree readFromFile(String filename) throws FileNotFoundException {

        Scanner enter;
        FXComponentTree tree = new FXComponentTree();
        try
        {
            File file = new File(filename);
            enter = new Scanner(file);
        

         while (enter.hasNextLine()) {
           String lines = enter.nextLine();
           String [] seperatedText;
           seperatedText = lines.split(" ");

           if(lines.length() == 0)
           {
                continue;
           }

           String text,position;
           ComponentType type;
           
           if(seperatedText.length<=2){
            position = seperatedText[0];
            type = ComponentType.valueOf(seperatedText[1]);
            text = "";
           }

           String[] subArray = Arrays.copyOfRange(seperatedText, 2, seperatedText.length);
            text = String.join(" ", subArray);
            type = ComponentType.valueOf(seperatedText[1]);
            position = seperatedText[0];

           if(root == null){
            FXTreeNode newNode = new FXTreeNode(text,type,null);
            root = newNode;
            cursor = root;
           }else{
            cursor = root;
            String[] nodePosition = position.split("-");
            int i = 1;
            while(i<nodePosition.length){
                int childIndex = Integer.parseInt(nodePosition[i]);
                if (cursor.getChildren() == null) {
                    cursor.setChildren(new FXTreeNode[cursor.getMaxChildren()]);
                }
                
                if (cursor.getChildren()[childIndex] == null || cursor.getChildren().length < childIndex + 1) {
                    cursor.getChildren()[childIndex] = new FXTreeNode(text, type, cursor);
                }
                
                cursor = cursor.getChildren()[childIndex];
                
                i++;
            }
            cursor.setText(text);
            cursor.setType(type);
           }
        } 
        cursor = root;
        }catch(FileNotFoundException f){
         System.out.println(filename+"not loaded");
         throw f;
        }
        enter.close();
        return tree;

    }


    public void writeToFile(FXComponentTree tree, String filename, String num) throws IOException{
        File saveFile = new File(filename);
        PrintWriter printTxt = new PrintWriter(saveFile);
        FXTreeNode currNode = tree.root;
        String nodePosition = num;
        printNode(printTxt, currNode, nodePosition);


    }
    
    public static void printNode(PrintWriter pw, FXTreeNode currNode, String nodePosition){
        if(currNode.getText()!=null){
            pw.println(nodePosition+ " "+currNode.getType()+" "+currNode.getText());
        }else{
            pw.println(nodePosition+ " "+currNode.getType());
        }
        int i =0;
        while(i<currNode.getChildren().length){
            if(currNode.getChildren()[i] != null){
                printNode(pw, currNode.getChildren()[i], nodePosition + "-" + i );
            }
            i++;
        }
    }


    public void printTree(FXTreeNode node, String indent, int depth){
        if(node == null){
            return;
        }
        String indentation = "";
        for (int i = 0; i < depth; i++) {
         indentation += "\t";
        }
        if(cursor == node){
            indent = "==>";
            if(node.getText().equals("")){
                System.out.println(indentation+indent+node.getType());

            }else{
            System.out.println(indentation+indent+node.getType()+": " +node.getText());
            }
        }
        else{
            indent ="+--";
            if(node == root){
                indent ="";
            }
            if(node.getText().equals("")){
                System.out.println(indentation+indent+node.getType());
            }else{
            System.out.println(indentation+indent+node.getType()+": " +node.getText());
            }
        }
        if(node.getChildren() != null){
            for (FXTreeNode child : node.getChildren()) {
                printTree(child, indentation, depth + 1);
            }

        }

        }
}
