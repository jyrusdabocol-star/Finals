/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dabocol_finals;

import ui.LogIn;

/**
 *
 * @author Jyrus
 */
public class Dabocol_Finals {
    public class Main {
    // Menu options (numbers and words)
    private static final String CHECK_NUM = "1";
    private static final String CHECK_WORD = "CHECK NOTE";

    private static final String UPDATE_NUM = "2";
    private static final String UPDATE_WORD = "UPDATE NOTE";

    private static final String DELETE_NUM = "3";
    private static final String DELETE_WORD = "DELETE NOTE";

    private static final String EXIT_NUM = "4";
    private static final String EXIT_WORD = "EXIT";

    public static void main(String[] args) {
        try (Scanner scan = new Scanner(System.in)) {
            System.out.print("Create account name: ");
            String name = scan.nextLine().trim();

            System.out.print("Create password: ");
            String pass = scan.nextLine().trim();

            System.out.print("Write a note: ");
            String note = scan.nextLine().trim();

            Dabocol_Finals user = new Dabocol_Finals(name, pass, note);
            
            String choice;
            do {
                printMenu();
                choice = scan.nextLine().trim().toUpperCase(); // normalize input

                switch (choice) {
                    case CHECK_NUM:
                    case CHECK_WORD:
                        user.checkNote();
                        break;
                    case UPDATE_NUM:
                    case UPDATE_WORD:
                        user.updateNote();
                        break;
                    case DELETE_NUM:
                    case DELETE_WORD:
                        user.deleteNote();
                        break;
                    case EXIT_NUM:
                    case EXIT_WORD:
                        System.out.println("Thank you for using the note system!");
                        break;
                    default:
                        System.out.println("Invalid choice. Please try again.");
                }
            } while (!choice.equals(EXIT_NUM) && !choice.equals(EXIT_WORD));
        }
    }

    private static void printMenu() {
        System.out.println("\n--< MENU >--");
        System.out.println("1. Check Note");
        System.out.println("2. Update Note");
        System.out.println("3. Delete Note");
        System.out.println("5. Exit");
    }
}
    /**
     * @param args the command line arguments
     */



}
