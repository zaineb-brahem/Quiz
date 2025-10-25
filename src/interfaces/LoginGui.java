package interfaces;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import database.*;
import constants.Design;
import utils.StyledComponents;

public class LoginGui extends JFrame {
    private JTextField usernameField;
    private JPasswordField passwordField;

    public LoginGui() {
        super("Quiz Game - Connexion");
        setSize(450, 550); 
        setLayout(new BorderLayout());
        setLocationRelativeTo(null);
        setResizable(false);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        getContentPane().setBackground(Design.LIGHT_ACCENT);

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(40, 40, 40, 40));
        mainPanel.setBackground(Design.LIGHT_ACCENT);
        
        JPanel headerPanel = new JPanel();
        headerPanel.setLayout(new BoxLayout(headerPanel, BoxLayout.Y_AXIS));
        headerPanel.setBackground(Design.LIGHT_ACCENT);
        headerPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JLabel titleLabel = new JLabel("CONNEXION", SwingConstants.CENTER);
        titleLabel.setFont(Design.TITLE_FONT);
        titleLabel.setForeground(Design.PRIMARY_COLOR);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JLabel subtitleLabel = new JLabel("Accédez à votre compte", SwingConstants.CENTER);
        subtitleLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        subtitleLabel.setForeground(Design.SECONDARY_COLOR);
        subtitleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        subtitleLabel.setBorder(BorderFactory.createEmptyBorder(5, 0, 30, 0));
        
        headerPanel.add(titleLabel);
        headerPanel.add(subtitleLabel);
        
        JPanel formPanel = new JPanel();
        formPanel.setLayout(new GridLayout(0, 1, 10, 15)); 
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 0, 30, 0));
        formPanel.setBackground(Design.LIGHT_ACCENT);
        formPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JLabel usernameLabel = new JLabel("Nom d'utilisateur:");
        usernameLabel.setFont(Design.TEXT_FONT);
        usernameField = StyledComponents.createStyledTextField();
        
        JLabel passwordLabel = new JLabel("Mot de passe:");
        passwordLabel.setFont(Design.TEXT_FONT);
        passwordField = new JPasswordField();
        passwordField.setFont(Design.TEXT_FONT);
        passwordField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Design.SECONDARY_COLOR, 1),
            BorderFactory.createEmptyBorder(8, 10, 8, 10)
        ));
        
        formPanel.add(usernameLabel);
        formPanel.add(usernameField);
        formPanel.add(passwordLabel);
        formPanel.add(passwordField);
        
        JButton loginButton = StyledComponents.createStyledButton("Se connecter");
        loginButton.setBackground(Design.SUCCESS_COLOR);
        loginButton.setForeground(Color.WHITE);
        loginButton.setFont(new Font("Arial", Font.BOLD, 14));
        loginButton.setPreferredSize(new Dimension(0, 45)); 
        loginButton.addActionListener(e -> login());
        
        JPanel registerPanel = new JPanel();
        registerPanel.setBackground(Design.LIGHT_ACCENT);
        registerPanel.setBorder(BorderFactory.createEmptyBorder(15, 0, 0, 0));
        
        JLabel registerLabel = new JLabel("Pas encore de compte?");
        registerLabel.setFont(new Font("Arial", Font.PLAIN, 13));
        registerLabel.setForeground(Design.SECONDARY_COLOR);
        
        JButton registerButton = new JButton("S'inscrire");
        registerButton.setBorderPainted(false);
        registerButton.setContentAreaFilled(false);
        registerButton.setFocusPainted(false);
        registerButton.setForeground(Design.INFO_COLOR);
        registerButton.setFont(new Font("Arial", Font.BOLD, 13));
        registerButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        registerButton.addActionListener(e -> showRegisterScreen());
        
        registerPanel.add(registerLabel);
        registerPanel.add(registerButton);
        
        mainPanel.add(headerPanel);
        mainPanel.add(formPanel);
        mainPanel.add(loginButton);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        mainPanel.add(registerPanel);
        
        add(mainPanel, BorderLayout.CENTER);
    }
    
    private void login() {
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());
        
        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "Veuillez remplir tous les champs", 
                "Erreur", 
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        User user = Connexion.loginUser(username, password);
        if (user != null) {
            if (user.getRole().equals("admin")) {
                new TitleScreenGui(true).setVisible(true);
            } else {
                new TitleScreenGui(false).setVisible(true);
            }
            this.dispose();
        } else {
            JOptionPane.showMessageDialog(this, 
                "Nom d'utilisateur ou mot de passe incorrect", 
                "Erreur", 
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void showRegisterScreen() {
        RegisterGui registerScreen = new RegisterGui();
        registerScreen.setLocationRelativeTo(this);
        this.dispose();
        registerScreen.setVisible(true);
    }
}