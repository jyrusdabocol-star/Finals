/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dabocol_finals;

import javax.swing.JFrame;

/**
 *
 * @author jyrus
 */
public class TextEditor {
    public static void main(String[] args) {
        textEditorGui obj = new textEditorGui();
        obj.setBounds(0, 0, 700, 700);
        obj.setTitle("Notepad");
        obj.setVisible(true);
        obj.setResizable(false);
        obj.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
    
}
