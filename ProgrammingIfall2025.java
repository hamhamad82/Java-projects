import java.io.*; //for file & IOException classes
import java.nio.file.*; //for files and paths classes
import java.util.Arrays; //for Arrays.asList Usage
import java.util.Scanner;
import javax.swing.*; //for GUI implementations

public class ProgrammingIfall2025 {
    public static void main(String[] args) {
        
        String filePath = "D:/Books.txt";
        String[] Books = new String[0];

        try {
            // Count lines and cast to int in one step
            int count = (int) Files.lines(Paths.get(filePath)).count();

            // Allocate array exactly the right size
            Books = new String[count];

            // Read lines into array with Scanner + while loop
            Scanner scanner = new Scanner(new File(filePath));
            int i = 0;
            while (scanner.hasNextLine()) {
                Books[i] = scanner.nextLine();
                i++;
            } scanner.close();
        } catch (IOException e) {JOptionPane.showMessageDialog(null, "Error loading file!:"+ e.getMessage());}

        // options array for GUI button choice dialog
            String[] options = {"Display all books","Add a new book","Search for a book","Remove a book","Count total books","Save and Exit"};
            int choice;
        // Do While loop to let user use the program as many times as he wants
        do {
                //button choice dialog
                choice = JOptionPane.showOptionDialog(
                null,
                "Choose an option (1-6):",
                "=== Library Menu ====",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.INFORMATION_MESSAGE,
                null,
                options,
                options[0]
                          );

            //Backend of GUI button choices              
            switch(choice){
                case 0:
                JTextArea textArea = new JTextArea(String.join("\n\n", Books)); //arrange elements into separate lines
                textArea.setEditable(false);
                textArea.setLineWrap(true);
                textArea.setWrapStyleWord(true);
                textArea.setFont(new java.awt.Font("Arial", java.awt.Font.PLAIN, 18)); //Increase Font size for readability
                JScrollPane scrollPane = new JScrollPane(textArea);  //add scrollbar
                scrollPane.setPreferredSize(new java.awt.Dimension(400, 300)); 

                JOptionPane.showMessageDialog(null, scrollPane, "Book List", JOptionPane.INFORMATION_MESSAGE);
                break;        
                
                case 1:
                String addedbook = JOptionPane.showInputDialog("The name of the Book: ");
                if (addedbook == null || addedbook.trim().isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Book name cannot be empty!");
                    break; 
                }
                String[] newBooks = new String[Books.length+1]; //update array size
                
                for (int i = 0; i < Books.length; i++) {
                    newBooks[i] = Books[i];} //fill temporary array
                    
                newBooks[Books.length] = addedbook; Books = newBooks; //add new element then assign it back to original array

                JOptionPane.showMessageDialog(null, "Book added successfully"); break;
        
                case 2: 
                String searched_title = JOptionPane.showInputDialog("Which book are you looking for?:");
                
                if (searched_title == null || searched_title.trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Invalid input.");
                break;
                } else if(Arrays.asList(Books).contains(searched_title)){ //temporary arraylist to use .contain()

                JOptionPane.showMessageDialog(null, "Book "+ searched_title +" found!");
                }else{JOptionPane.showMessageDialog(null, "Book was not found, Try again.");
                } break;
        
                case 3: 
                int delete_choice = Integer.parseInt(JOptionPane.showInputDialog("Book to remove (1-"+Books.length+"):"));
                delete_choice--; // Convert user choice into Array aligned
                
                if(delete_choice >= 0 && delete_choice < Books.length){  //Handle wrong choices
                
                    for(int i = delete_choice; i< Books.length-1; i++){ //Shift array elements at the deleted element
                    Books[i] = Books[i+1];}
                    
                    String[] newBooks2 = new String[Books.length-1];

                    for (int i = 0; i < newBooks2.length ; i++) {  //fill new array then assign it to original one
                        newBooks2[i] = Books[i];
                    } Books = newBooks2;

                 JOptionPane.showMessageDialog(null, "Book removed successfully");
                
                } else{JOptionPane.showMessageDialog(null, "This book index doesn't exist.");} break;

                case 4: 
                JOptionPane.showMessageDialog(null, "Total book count: "+ Books.length); break;

                case 5: 
                try {
                Files.write(Paths.get(filePath), Arrays.asList(Books)); //write changes back to file
                JOptionPane.showMessageDialog(null, "Changes saved successfully. Exiting...");
                } catch (IOException e) {
                 
                JOptionPane.showMessageDialog(null, "Error saving file!:"+ e.getMessage());
                }
                break;
            }
        } while(choice!=5);  //The condition that ends the program

    }
}