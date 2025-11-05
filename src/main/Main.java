package main;

import javax.swing.*;

public class Main {

    static ImageIcon logo = new ImageIcon("res/chess.png");


    public static void main(String[] args) {

        String[] options = {"New", "Returning"};
        String typeWhite = (String) JOptionPane.showInputDialog(
        null,
        "Is the White player new or returning?",
        "White Player",
        JOptionPane.QUESTION_MESSAGE,
        null,
        options,
        options[0]
        );
        if (typeWhite == null) System.exit(0);

        String whitePlayer = JOptionPane.showInputDialog(
        null,
        "Enter username for White player:",
        "White Player Login",
        JOptionPane.PLAIN_MESSAGE
        );
        if (whitePlayer == null || whitePlayer.trim().isEmpty()) {
        JOptionPane.showMessageDialog(null, "Username cannot be empty!");
        System.exit(0);
        }
        PlayerDatabase.registerPlayer(whitePlayer.trim());

        // Ask for Black player info
        String typeBlack = (String) JOptionPane.showInputDialog(
        null,
        "Is the Black player new or returning?",
        "Black Player",
        JOptionPane.QUESTION_MESSAGE,
        null,
        options,
        options[0]
        );
        if (typeBlack == null) System.exit(0);

        String blackPlayer = JOptionPane.showInputDialog(
        null,
        "Enter username for Black player:",
        "Black Player Login",
        JOptionPane.PLAIN_MESSAGE
        );
        if (blackPlayer == null || blackPlayer.trim().isEmpty()) {
        JOptionPane.showMessageDialog(null, "Username cannot be empty!");
        System.exit(0);
        }
        PlayerDatabase.registerPlayer(blackPlayer.trim());

        JFrame window = new JFrame("Chess Game");
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setResizable(false);
        window.setIconImage(logo.getImage());

        //Add Main.Main.GamePanel to the window
        GamePanel gp = new GamePanel(whitePlayer, blackPlayer);
        window.add(gp);
        window.pack();

        window.setLocationRelativeTo(null);
        window.setVisible(true);

        gp.launchGame();
    }
}