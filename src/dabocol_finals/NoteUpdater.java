/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dabocol_finals;
import ui.LogIn;
import java.util.Scanner;

/**
 *
 * @author Admin
 */
class NoteUpdater {
        public static void main(String[] args) {
        // private attributes
    }
    private String username;
    private String password;
    private String note;

    private Scanner sc = new Scanner(System.in);

    // constructor
    public Dabocol_Finals(String name, String pass, String note) {
        this.username = name;
        this.password = pass;
        this.note = note;
    }

    // check notes
    public void checkNote() {
        System.out.print("Enter username: ");
        String name = sc.nextLine().trim();
        System.out.print("Enter password: ");
        String pass = sc.nextLine().trim();

        if (name.equals(username) && pass.equals(password)) {
            System.out.println("Current Note: " + note);
        } else {
            System.out.println("Invalid username or password.");
        }
    }
        
        // update note
    public void updateNote() {
        System.out.print("Enter deposit amount: ");
        String text = sc.nextLine().trim();

        note += text;
        System.out.println("Update successful. New Note: " + note);
        }
    
        // delete note
    public void deleteNote() {
        System.out.print("Enter username: ");
        String name = sc.nextLine().trim();
        System.out.print("Enter password: ");
        String pass = sc.nextLine().trim();
        
        if (name.equals(username) && pass.equals(password)) {
            note = null;
            System.out.println("Note sucessfully deleted.");
        } else {
            System.out.println("Invalid username or password.");
        }
    }
}
