//Mihir Naik
//115348123
//R04
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;
/**
 * This class represents a simple GUI maker with various functionalities.
 */

public class FXGuiMaker {
    /**
     * The main method of the program.
     *
     * @param args command line arguments (not used in this program)
     * @throws FileNotFoundException if the specified file is not found
     */


    public static void main(String[] args) throws FileNotFoundException {
		FXComponentTree tree = new FXComponentTree();
        
		Scanner enter = new Scanner(System.in);
		boolean control = true;
        //File textFile = new File("/Users/mihir/Desktop/214hw5.txt");


        System.out.println("Welcome to counterfeit SceneBuilder.");
    while(control){
    System.out.println("Menu:");
    System.out.println("L) Load from file");
    System.out.println("P) Print tree");
    System.out.println("C) Move cursor to a child node");
    System.out.println("R) Move cursor to root");
    System.out.println("A) Add a child");
    System.out.println("U) Cursor up (to parent)");
    System.out.println("E) Edit text of cursor");
    System.out.println("D) Delete child");
    System.out.println("S) Save to file");
    System.out.println("X) Export FXML //Works the same as save, extra credit");
    System.out.println("Q) Quit");

    String input = enter.nextLine();
    if(input.isEmpty()){
        continue;
    }
    char UpperOption = Character.toUpperCase(input.charAt(0));

    switch(UpperOption){

        case 'L':
            System.out.println("Please enter filename: ");
            String input1 = enter.nextLine();
            try{
            tree.readFromFile(input1);
            System.out.println(input1+" loaded");
            }catch (FileNotFoundException e){
                System.out.println(input1+"not found");
            }
            break;

        case 'P':
            int depth = 0;
            String indent = "";
            tree.printTree(tree.getRoot(),indent , depth);
            break;

        case 'C':
            int input3 = enter.nextInt();
            enter.nextLine();
            tree.cursorToChild(input3);
            break;

        case 'R':
            tree.cursorToRoot();
            System.out.println("Cursor is at root");
            break;

        case 'A':
            System.out.print("Select component type (H - HBox, V - VBox, T - TextArea, B - Button, L - Label): ");
            String char1 = enter.nextLine();
            char UpperOption1 = Character.toUpperCase(char1.charAt(0));
            ComponentType type = null;
            switch(UpperOption1){
                case'H':
                type = ComponentType.HBox;
                break;
                case'V':
                type = ComponentType.VBox;
                break;
                case'T':
                type = ComponentType.TextArea;
                break;
                case'B':
                type = ComponentType.Button;
                break;
                case'L':
                type = ComponentType.Label;
                break;
                default:
                System.out.println("Invalid option.");
                break;
            }
            System.out.println("Please enter text: ");
            String text = enter.nextLine(); 
            System.out.println("Please enter an index: ");
            int index = enter.nextInt();
            enter.nextLine();
            try{
                FXTreeNode node = new FXTreeNode(text, type);
                tree.addChild(index, node);
                //System.out.println("Added`");
            }catch (IndexOutOfBoundsException e){
                System.out.println("Invalid");
            }


            break;

        case 'U':
            tree.cursorToParent();
            //System.out.println("Cursor Moved to " + cursor.getType());     
            break;

        case 'E':
            //enter.nextLine();
            System.out.print("Please enter new text: ");
            String input4 = enter.nextLine();
            tree.setTextAtCursor(input4);
            break;

        case 'D':
            System.out.println("Please enter number of child (starting with 1): ");
            int input2 = enter.nextInt();
            try{
             tree.deleteChild(input2);
            }catch (IndexOutOfBoundsException e){
                System.out.println(e.getMessage());
            }
            break;

        case 'S':
            System.err.println("Please enter a filename: ");
            String txtFile = enter.nextLine();
            String num = "0";
            try {
                tree.writeToFile(tree, txtFile, num);
                System.out.println(txtFile+" saved to computer");
            } catch (IOException e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
            break;

        case 'X':
            break;

        case 'Q':
            control = false;
            System.out.println("Make like a tree and leave!");
            break;
    }
}
    }
}
    
