package interfaces;

import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import javax.swing.*;
import constants.Design;
import database.*;
import utils.StyledComponents;

public class TitleScreenGui extends JFrame {
    private JComboBox<String> categoriesMenu;
    private JTextField numOfQuestionsTextField;
    private JButton createQuestionButton;

    public TitleScreenGui(boolean isAdmin) {
        super("Jeu Quiz - Accueil");
        setSize(500, 700);
        setLayout(new BorderLayout());
        setLocationRelativeTo(null);
        setResizable(false);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        getContentPane().setBackground(Design.LIGHT_ACCENT);

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));
        mainPanel.setBackground(Design.LIGHT_ACCENT);
        
        JLabel titleLabel = new JLabel("QUIZ GAME", SwingConstants.CENTER);
        titleLabel.setFont(Design.TITLE_FONT);
        titleLabel.setForeground(Design.PRIMARY_COLOR);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JLabel subtitleLabel = new JLabel("Testez vos connaissances", SwingConstants.CENTER);
        subtitleLabel.setFont(Design.SUBTITLE_FONT);
        subtitleLabel.setForeground(Design.SECONDARY_COLOR);
        subtitleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JPanel formPanel = new JPanel();
        formPanel.setLayout(new GridLayout(0, 1, 10, 10));
        formPanel.setBorder(BorderFactory.createEmptyBorder(40, 0, 40, 0));
        formPanel.setBackground(Design.LIGHT_ACCENT);
        formPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JLabel categoryLabel = new JLabel("Choisissez une catégorie:");
        categoryLabel.setFont(Design.TEXT_FONT);
        
        ArrayList<String> categoryList = Connexion.getCategories();
        categoriesMenu = new JComboBox<>(categoryList.toArray(new String[0]));
        categoriesMenu.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                setFont(Design.TEXT_FONT);
                return this;
            }
        });
        
        JLabel numQuestionsLabel = new JLabel("Nombre de questions:");
        numQuestionsLabel.setFont(Design.TEXT_FONT);
        
        numOfQuestionsTextField = StyledComponents.createStyledTextField();
        numOfQuestionsTextField.setText("10");
        
        formPanel.add(categoryLabel);
        formPanel.add(categoriesMenu);
        formPanel.add(numQuestionsLabel);
        formPanel.add(numOfQuestionsTextField);
        
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(0, 1, 15, 15));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        buttonPanel.setBackground(Design.LIGHT_ACCENT);
        buttonPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JButton startButton = StyledComponents.createStyledButton("Commencer le quiz");
        createQuestionButton = StyledComponents.createStyledButton("Créer une question");
        JButton exitButton = StyledComponents.createStyledButton("Quitter");
        
        startButton.setBackground(Design.SUCCESS_COLOR);
        createQuestionButton.setBackground(Design.WARNING_COLOR);
        exitButton.setBackground(Design.ERROR_COLOR);
        
        startButton.addActionListener(e -> startQuiz());
        createQuestionButton.addActionListener(e -> createQuestion());
        exitButton.addActionListener(e -> System.exit(0));
        
        buttonPanel.add(startButton);
        if (isAdmin) {
            buttonPanel.add(createQuestionButton);
        }
        buttonPanel.add(exitButton);
        
        mainPanel.add(titleLabel);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        mainPanel.add(subtitleLabel);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 30)));
        mainPanel.add(formPanel);
        mainPanel.add(buttonPanel);
        
        add(mainPanel, BorderLayout.CENTER);
    }
    
    private void startQuiz() {
        if(validateInput()) {
            Category category = Connexion.getCategory(categoriesMenu.getSelectedItem().toString());
            if(category == null) return;
            
            int numOfQuestions = Integer.parseInt(numOfQuestionsTextField.getText());
            QuizScreenGui quizScreen = new QuizScreenGui(category, numOfQuestions);
            quizScreen.setLocationRelativeTo(this);
            this.dispose();
            quizScreen.setVisible(true);
        } else {
            JOptionPane.showMessageDialog(this, 
                "Veuillez remplir tous les champs correctement", 
                "Erreur", 
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void createQuestion() {
        CreateQuestionScreenGui createScreen = new CreateQuestionScreenGui();
        createScreen.setLocationRelativeTo(this);
        this.dispose();
        createScreen.setVisible(true);
    }
    
    private boolean validateInput() {
        return !numOfQuestionsTextField.getText().trim().isEmpty() 
            && categoriesMenu.getSelectedItem() != null;
    }
}