
package src;

import java.awt.*;
import javax.swing.*;

public class WordGuessApp {

    private JFrame frame;
    private JTextField usernameField;
    private JPasswordField passwordField;

    private final Color BACKGROUND = new Color(18, 18, 19);
    private final Color WHITE = Color.WHITE;

    public WordGuessApp() {
        createLoginScreen();
    }

    // LOGIN SCREEN
    private void createLoginScreen() {

        if (frame == null) {
            frame = new JFrame("WORD GUESS - Login");
            frame.setSize(400, 550);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLocationRelativeTo(null);
            frame.setResizable(false);
        }

        JPanel panel = new JPanel();
        panel.setBackground(BACKGROUND);
        panel.setLayout(null);

        JLabel title = new JLabel("WORD GUESS");
        title.setBounds(70, 90, 260, 50);
        title.setForeground(WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 30));
        title.setHorizontalAlignment(SwingConstants.CENTER);
        panel.add(title);

        JLabel usernameLabel = new JLabel("Username");
        usernameLabel.setBounds(65, 175, 270, 25);
        usernameLabel.setForeground(WHITE);
        panel.add(usernameLabel);

        usernameField = new JTextField();
        usernameField.setBounds(65, 200, 270, 35);
        panel.add(usernameField);

        JLabel passwordLabel = new JLabel("Password");
        passwordLabel.setBounds(65, 250, 270, 25);
        passwordLabel.setForeground(WHITE);
        panel.add(passwordLabel);

        passwordField = new JPasswordField();
        passwordField.setBounds(65, 275, 270, 35);
        panel.add(passwordField);

        JButton loginButton = new JButton("ENTER");
        loginButton.setBounds(145, 335, 110, 35);
        panel.add(loginButton);

        JButton registerButton = new JButton("Register");
        registerButton.setBounds(65, 400, 120, 30);
        panel.add(registerButton);

        JButton forgotButton = new JButton("Forgot Password?");
        forgotButton.setBounds(195, 400, 140, 30);
        panel.add(forgotButton);

        loginButton.addActionListener(e -> createMenuScreen());

        registerButton.addActionListener(e -> createRegisterScreen());

        forgotButton.addActionListener(e -> createForgotPasswordScreen());

        frame.setContentPane(panel);
        frame.setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new WordGuessApp());
    }

    // REGISTER SCREEN
    private void createRegisterScreen() {

        JPanel panel = new JPanel();
        panel.setBackground(BACKGROUND);
        panel.setLayout(null);

        JLabel title = new JLabel("WORD GUESS");
        title.setBounds(70, 80, 260, 50);
        title.setForeground(WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 30));
        title.setHorizontalAlignment(SwingConstants.CENTER);
        panel.add(title);

        JLabel usernameLabel = new JLabel("Username");
        usernameLabel.setBounds(65, 170, 270, 25);
        usernameLabel.setForeground(WHITE);
        panel.add(usernameLabel);

        JTextField newUsername = new JTextField();
        newUsername.setBounds(65, 195, 270, 35);
        panel.add(newUsername);

        JLabel passwordLabel = new JLabel("Password");
        passwordLabel.setBounds(65, 245, 270, 25);
        passwordLabel.setForeground(WHITE);
        panel.add(passwordLabel);

        JPasswordField newPassword = new JPasswordField();
        newPassword.setBounds(65, 270, 270, 35);
        panel.add(newPassword);

        JButton register = new JButton("REGISTER");
        register.setBounds(140, 335, 120, 35);
        panel.add(register);

        JButton back = new JButton("Back to Login");
        back.setBounds(125, 400, 150, 30);
        panel.add(back);

        register.addActionListener(e ->
            JOptionPane.showMessageDialog(frame,
                "Registration database connection will be added next.")
        );

        back.addActionListener(e -> createLoginScreen());

        frame.setContentPane(panel);
        frame.revalidate();
        frame.repaint();
    }

    // FORGOT PASSWORD SCREEN
    private void createForgotPasswordScreen() {

        JPanel panel = new JPanel();
        panel.setBackground(BACKGROUND);
        panel.setLayout(null);

        JLabel title = new JLabel("WORD GUESS");
        title.setBounds(70, 80, 260, 50);
        title.setForeground(WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 30));
        title.setHorizontalAlignment(SwingConstants.CENTER);
        panel.add(title);

        JLabel usernameLabel = new JLabel("Username");
        usernameLabel.setBounds(65, 170, 270, 25);
        usernameLabel.setForeground(WHITE);
        panel.add(usernameLabel);

        JTextField username = new JTextField();
        username.setBounds(65, 195, 270, 35);
        panel.add(username);

        JLabel question = new JLabel(
            "What is your current winstreak?"
        );
        question.setBounds(65, 250, 300, 25);
        question.setForeground(WHITE);
        panel.add(question);

        JTextField answer = new JTextField();
        answer.setBounds(65, 280, 270, 35);
        panel.add(answer);

        JButton enter = new JButton("ENTER");
        enter.setBounds(140, 345, 120, 35);
        panel.add(enter);

        JButton back = new JButton("Back to Login");
        back.setBounds(125, 410, 150, 30);
        panel.add(back);

        enter.addActionListener(e ->
            JOptionPane.showMessageDialog(frame,
                "Password recovery will be connected later.")
        );

        back.addActionListener(e -> createLoginScreen());

        frame.setContentPane(panel);
        frame.revalidate();
        frame.repaint();
    }

    // MENU SCREEN
    private void createMenuScreen() {

        JPanel panel = new JPanel();
        panel.setBackground(BACKGROUND);
        panel.setLayout(null);

        JLabel title = new JLabel("WORD GUESS");
        title.setBounds(70, 100, 260, 50);
        title.setForeground(WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 30));
        title.setHorizontalAlignment(SwingConstants.CENTER);
        panel.add(title);

        JButton playButton = new JButton("PLAY");
        playButton.setBounds(125, 220, 150, 40);
        panel.add(playButton);

        JButton guideButton = new JButton("GUIDE");
        guideButton.setBounds(125, 280, 150, 40);
        panel.add(guideButton);

        JButton exitButton = new JButton("EXIT");
        exitButton.setBounds(125, 340, 150, 40);
        panel.add(exitButton);

        playButton.addActionListener(e ->
            JOptionPane.showMessageDialog(frame,
                "Game screen will be created next.")
        );

        guideButton.addActionListener(e -> createGuideScreen());

        exitButton.addActionListener(e -> {
            int choice = JOptionPane.showConfirmDialog(
                frame,
                "Are you sure you want to exit?",
                "Exit Game",
                JOptionPane.YES_NO_OPTION
            );

            if (choice == JOptionPane.YES_OPTION) {
                System.exit(0);
            }
        });

        frame.setContentPane(panel);
        frame.revalidate();
        frame.repaint();
    }

    // GUIDE SCREEN
    private void createGuideScreen() {

        JPanel panel = new JPanel();
        panel.setBackground(BACKGROUND);
        panel.setLayout(null);

        JLabel title = new JLabel("HOW TO PLAY");
        title.setBounds(50, 45, 300, 50);
        title.setForeground(WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 28));
        title.setHorizontalAlignment(SwingConstants.CENTER);
        panel.add(title);

        JLabel rules = new JLabel(
            "<html><div style='text-align:center;'>"
            + "1. Guess the hidden 5-letter word.<br><br>"
            + "2. You have 6 attempts.<br><br>"
            + "3. Green means the letter is in the correct position.<br><br>"
            + "4. Yellow means the letter is in the word but in the wrong position.<br><br>"
            + "5. Gray means the letter is not in the word."
            + "</div></html>"
        );

        rules.setBounds(35, 125, 330, 250);
        rules.setForeground(WHITE);
        rules.setFont(new Font("Arial", Font.PLAIN, 15));
        panel.add(rules);

        JButton backButton = new JButton("BACK TO MENU");
        backButton.setBounds(115, 420, 170, 35);
        panel.add(backButton);

        backButton.addActionListener(e -> createMenuScreen());

        frame.setContentPane(panel);
        frame.revalidate();
        frame.repaint();
    }
}
