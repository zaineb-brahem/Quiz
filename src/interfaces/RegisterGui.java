package interfaces;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import database.*;
import constants.Design;
import utils.StyledComponents;

public class RegisterGui extends JFrame {
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JPasswordField confirmPasswordField;

    public RegisterGui() {
        super("Quiz Game - Inscription");
        setSize(450, 500);
        setLayout(new BorderLayout());
        setLocationRelativeTo(null);
        setResizable(false);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        getContentPane().setBackground(Design.LIGHT_ACCENT);

        initComponents();
    }

    private void initComponents() {
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBackground(Design.LIGHT_ACCENT);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 30, 30, 30));

        JLabel titleLabel = new JLabel("INSCRIPTION", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        titleLabel.setForeground(Design.PRIMARY_COLOR);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(10, 0, 20, 0));
        
        mainPanel.add(titleLabel);

        JPanel formPanel = new JPanel();
        formPanel.setLayout(new GridLayout(6, 1, 5, 10));
        formPanel.setBackground(Design.LIGHT_ACCENT);

        formPanel.add(createLabel("Nom d'utilisateur:"));
        usernameField = createTextField();
        formPanel.add(usernameField);

        formPanel.add(createLabel("Mot de passe:"));
        passwordField = createPasswordField();
        formPanel.add(passwordField);

        formPanel.add(createLabel("Confirmer le mot de passe:"));
        confirmPasswordField = createPasswordField();
        formPanel.add(confirmPasswordField);

        mainPanel.add(formPanel);
        mainPanel.add(Box.createVerticalGlue());

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 0));
        buttonPanel.setBackground(Design.LIGHT_ACCENT);
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(20, 0, 0, 0));

        JButton backButton = createButton("Retour", Design.INFO_COLOR, e -> backToLogin());
        JButton registerButton = createButton("S'inscrire", Design.SUCCESS_COLOR, e -> register());

        buttonPanel.add(backButton);
        buttonPanel.add(registerButton);

        mainPanel.add(buttonPanel);

        add(mainPanel, BorderLayout.CENTER);
    }

    private JLabel createLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        return label;
    }

    private JTextField createTextField() {
        JTextField field = new JTextField();
        field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        field.setMaximumSize(new Dimension(Integer.MAX_VALUE, 35));
        field.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Design.SECONDARY_COLOR, 1),
            BorderFactory.createEmptyBorder(8, 10, 8, 10)
        ));
        return field;
    }

    private JPasswordField createPasswordField() {
        JPasswordField field = new JPasswordField();
        field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        field.setMaximumSize(new Dimension(Integer.MAX_VALUE, 35));
        field.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Design.SECONDARY_COLOR, 1),
            BorderFactory.createEmptyBorder(8, 10, 8, 10)
        ));
        return field;
    }

    private JButton createButton(String text, Color color, ActionListener action) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(10, 25, 10, 25));
        button.addActionListener(action);
        return button;
    }
    
    private void register() {
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());
        String confirmPassword = new String(confirmPasswordField.getPassword());
        
        if (!validateInput(username, password, confirmPassword)) {
            return;
        }
        
        boolean success = Connexion.registerUser(username, password, "user");
        
        if (success) {
            JOptionPane.showMessageDialog(this, 
                "Inscription réussie! Vous pouvez maintenant vous connecter.", 
                "Succès", 
                JOptionPane.INFORMATION_MESSAGE);
            backToLogin();
        } else {
            JOptionPane.showMessageDialog(this, 
                "Ce nom d'utilisateur est déjà pris", 
                "Erreur", 
                JOptionPane.ERROR_MESSAGE);
        }
    }

    private boolean validateInput(String username, String password, String confirmPassword) {
        if (username.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "Veuillez remplir tous les champs", 
                "Erreur", 
                JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        if (!password.equals(confirmPassword)) {
            JOptionPane.showMessageDialog(this, 
                "Les mots de passe ne correspondent pas", 
                "Erreur", 
                JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        if (password.length() < 6) {
            JOptionPane.showMessageDialog(this, 
                "Le mot de passe doit contenir au moins 6 caractères", 
                "Erreur", 
                JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        return true;
    }
    
    private void backToLogin() {
        LoginGui loginScreen = new LoginGui();
        loginScreen.setLocationRelativeTo(this);
        this.dispose();
        loginScreen.setVisible(true);
    }
}