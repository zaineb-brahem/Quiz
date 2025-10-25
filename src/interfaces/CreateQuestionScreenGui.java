package interfaces;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.*;
import constants.Design;
import database.Connexion;

public class CreateQuestionScreenGui extends JFrame {
    private JTextArea questionTextArea;
    private JTextField categoryTextField;
    private JTextField[] answerTextFields;
    private ButtonGroup buttonGroup;
    private JRadioButton[] answerRadioButtons;
    
    private final Color PRIMARY_BG = new Color(245, 248, 250);    
    private final Color ACCENT_COLOR = new Color(79, 129, 189);    
    private final Color TEXT_COLOR = new Color(50, 60, 70);       
    private final Color SUCCESS_COLOR = new Color(76, 175, 80);   
    private final Color ERROR_COLOR = new Color(211, 47, 47);    
    private final Color FIELD_BG = new Color(255, 255, 255);      
    private final Color CARD_BG = new Color(255, 255, 255);       
    private final Color SHADOW_COLOR = new Color(0, 0, 0, 20);  

    public CreateQuestionScreenGui() {
        super("Créer une Question");
        setSize(850, 750);
        setLayout(new BorderLayout());
        setLocationRelativeTo(null);
        setResizable(true); 
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        getContentPane().setBackground(PRIMARY_BG);

        answerRadioButtons = new JRadioButton[4];
        answerTextFields = new JTextField[4];
        buttonGroup = new ButtonGroup();

        initComponents();
    }

    private void initComponents() {
        JPanel mainPanel = new JPanel(new BorderLayout(0, 20));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(25, 30, 25, 30));
        mainPanel.setBackground(PRIMARY_BG);

        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(ACCENT_COLOR);
        headerPanel.setBorder(BorderFactory.createEmptyBorder(18, 25, 18, 25));
        headerPanel.setPreferredSize(new Dimension(getWidth(), 70));
        
        JLabel titleLabel = new JLabel("Créer une Nouvelle Question");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        titleLabel.setForeground(Color.WHITE);
        
        headerPanel.add(titleLabel, BorderLayout.CENTER);
        
        JPanel formPanel = new JPanel();
        formPanel.setLayout(new BoxLayout(formPanel, BoxLayout.Y_AXIS));
        formPanel.setBackground(PRIMARY_BG);
        formPanel.setBorder(BorderFactory.createEmptyBorder(15, 0, 15, 0));
        
        JPanel questionPanel = new JPanel(new BorderLayout(0, 10));
        questionPanel.setOpaque(false);
        
        JLabel questionLabel = new JLabel("Question");
        questionLabel.setFont(new Font("Segoe UI", Font.BOLD, 17));
        questionLabel.setForeground(TEXT_COLOR);
        
        questionTextArea = new JTextArea();
        questionTextArea.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        questionTextArea.setLineWrap(true);
        questionTextArea.setWrapStyleWord(true);
        questionTextArea.setBorder(BorderFactory.createCompoundBorder(
                new RoundedBorder(10, new Color(210, 215, 220), 1),
                BorderFactory.createEmptyBorder(12, 15, 12, 15)
        ));
        questionTextArea.setRows(3);
        questionTextArea.setBackground(FIELD_BG);
        
        JScrollPane questionScroll = new JScrollPane(questionTextArea);
        questionScroll.setBorder(BorderFactory.createEmptyBorder());
        questionScroll.setOpaque(false);
        questionScroll.getViewport().setOpaque(false);
        
        questionPanel.add(questionLabel, BorderLayout.NORTH);
        questionPanel.add(questionScroll, BorderLayout.CENTER);
        
        JPanel categoryPanel = new JPanel(new BorderLayout(0, 10));
        categoryPanel.setOpaque(false);
        categoryPanel.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        
        JLabel categoryLabel = new JLabel("Catégorie");
        categoryLabel.setFont(new Font("Segoe UI", Font.BOLD, 17));
        categoryLabel.setForeground(TEXT_COLOR);
        
        categoryTextField = new JTextField();
        categoryTextField.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        categoryTextField.setBorder(BorderFactory.createCompoundBorder(
                new RoundedBorder(10, new Color(210, 215, 220), 1),
                BorderFactory.createEmptyBorder(12, 15, 12, 15)
        ));
        categoryTextField.setBackground(FIELD_BG);
        
        categoryPanel.add(categoryLabel, BorderLayout.NORTH);
        categoryPanel.add(categoryTextField, BorderLayout.CENTER);
        
        JPanel answersHeaderPanel = new JPanel(new BorderLayout());
        answersHeaderPanel.setOpaque(false);
        answersHeaderPanel.setBorder(BorderFactory.createEmptyBorder(10, 0, 15, 0));
        
        JLabel answersLabel = new JLabel("Réponses (cliquez sur le cercle pour la bonne réponse)");
        answersLabel.setFont(new Font("Segoe UI", Font.BOLD, 17));
        answersLabel.setForeground(TEXT_COLOR);
        
        answersHeaderPanel.add(answersLabel, BorderLayout.WEST);
        
        JPanel answersPanel = new JPanel();
        answersPanel.setLayout(new GridLayout(4, 1, 0, 15));
        answersPanel.setOpaque(false);
        answersPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 20, 10));
        
        for (int i = 0; i < 4; i++) {
            JPanel answerRow = createAnswerRow(i);
            answersPanel.add(answerRow);
        }
        answerRadioButtons[0].setSelected(true);
        
        JScrollPane answersScrollPane = new JScrollPane(answersPanel);
        answersScrollPane.setBorder(BorderFactory.createEmptyBorder());
        answersScrollPane.setOpaque(false);
        answersScrollPane.getViewport().setOpaque(false);
        answersScrollPane.setPreferredSize(new Dimension(0, 250));
        
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 25, 0));
        buttonPanel.setOpaque(false);
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(20, 0, 10, 0));
        
        JButton cancelButton = new JButton("Annuler");
        styleButton(cancelButton, new Color(200, 210, 220), TEXT_COLOR);
        cancelButton.addActionListener(e -> returnToTitle());
        
        JButton confirmButton = new JButton("Enregistrer");
        styleButton(confirmButton, ACCENT_COLOR, Color.WHITE);
        confirmButton.addActionListener(e -> submitQuestion());
        
        buttonPanel.add(cancelButton);
        buttonPanel.add(confirmButton);
        
        formPanel.add(questionPanel);
        formPanel.add(categoryPanel);
        formPanel.add(answersHeaderPanel);
        formPanel.add(answersScrollPane);
        
        JPanel cardPanel = new JPanel(new BorderLayout());
        cardPanel.setBackground(CARD_BG);
        cardPanel.setBorder(BorderFactory.createCompoundBorder(
                new RoundedBorder(12, SHADOW_COLOR, 1),
                BorderFactory.createEmptyBorder(25, 30, 25, 30)
        ));
        cardPanel.add(formPanel, BorderLayout.CENTER);
        
        mainPanel.add(headerPanel, BorderLayout.NORTH);
        mainPanel.add(cardPanel, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        add(mainPanel);
        
        setMinimumSize(new Dimension(850, 750));
    }
    
    private JPanel createAnswerRow(int index) {
        JPanel row = new JPanel(new BorderLayout(15, 0));
        row.setOpaque(false);
        row.setBorder(BorderFactory.createEmptyBorder(8, 0, 8, 0));
        
        JLabel answerLabel = new JLabel("Réponse " + (index + 1) + " :");
        answerLabel.setFont(new Font("Segoe UI", Font.BOLD, 15));
        answerLabel.setForeground(TEXT_COLOR);
        answerLabel.setPreferredSize(new Dimension(100, 40));
        
        answerTextFields[index] = new JTextField();
        answerTextFields[index].setFont(new Font("Segoe UI", Font.PLAIN, 14));
        answerTextFields[index].setBorder(BorderFactory.createCompoundBorder(
                new RoundedBorder(8, new Color(210, 215, 220), 1),
                BorderFactory.createEmptyBorder(10, 15, 10, 15)
        ));
        answerTextFields[index].setBackground(FIELD_BG);
        
        answerRadioButtons[index] = new JRadioButton();
        answerRadioButtons[index].setOpaque(false);
        answerRadioButtons[index].setCursor(new Cursor(Cursor.HAND_CURSOR));
        answerRadioButtons[index].setIcon(createRadioButtonIcon(false));
        answerRadioButtons[index].setSelectedIcon(createRadioButtonIcon(true));
        answerRadioButtons[index].setBorder(BorderFactory.createEmptyBorder(0, 15, 0, 5));
        buttonGroup.add(answerRadioButtons[index]);
        
        JPanel leftPanel = new JPanel(new BorderLayout(10, 0));
        leftPanel.setOpaque(false);
        leftPanel.add(answerLabel, BorderLayout.WEST);
        leftPanel.add(answerTextFields[index], BorderLayout.CENTER);
        
        row.add(leftPanel, BorderLayout.CENTER);
        row.add(answerRadioButtons[index], BorderLayout.EAST);
        
        row.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                row.setBackground(new Color(240, 243, 245));
                answerTextFields[index].setBorder(BorderFactory.createCompoundBorder(
                    new RoundedBorder(8, ACCENT_COLOR, 1),
                    BorderFactory.createEmptyBorder(10, 15, 10, 15)
                ));
            }
            
            @Override
            public void mouseExited(MouseEvent e) {
                row.setBackground(null);
                answerTextFields[index].setBorder(BorderFactory.createCompoundBorder(
                    new RoundedBorder(8, new Color(210, 215, 220), 1),
                    BorderFactory.createEmptyBorder(10, 15, 10, 15)
                ));
            }
        });
        
        return row;
    }
    
    private Icon createRadioButtonIcon(boolean selected) {
        return new Icon() {
            @Override
            public void paintIcon(Component c, Graphics g, int x, int y) {
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                if (selected) {
                    GradientPaint gradient = new GradientPaint(
                        x, y, ACCENT_COLOR.brighter(),
                        x+24, y+24, ACCENT_COLOR.darker()
                    );
                    g2d.setPaint(gradient);
                    g2d.fillOval(x, y, 24, 24);
                    
                    g2d.setColor(Color.WHITE);
                    g2d.setStroke(new BasicStroke(2.5f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
                    g2d.drawLine(x+6, y+12, x+10, y+16);
                    g2d.drawLine(x+10, y+16, x+18, y+6);
                } else {
                    g2d.setColor(new Color(180, 185, 190));
                    g2d.setStroke(new BasicStroke(1.5f));
                    g2d.drawOval(x+1, y+1, 22, 22);
                }
                
                g2d.dispose();
            }
            
            @Override
            public int getIconWidth() {
                return 24;
            }
            
            @Override
            public int getIconHeight() {
                return 24;
            }
        };
    }
    
    private void styleButton(JButton button, Color bgColor, Color textColor) {
        button.setFont(new Font("Segoe UI", Font.BOLD, 15));
        button.setFocusPainted(false);
        button.setBackground(bgColor);
        button.setForeground(textColor);
        button.setBorder(BorderFactory.createCompoundBorder(
                new RoundedBorder(8, bgColor.darker(), 0),
                BorderFactory.createEmptyBorder(10, 25, 10, 25)
        ));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setPreferredSize(new Dimension(140, 40));
        
        button.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent evt) {
                button.setBackground(bgColor.darker());
            }
            public void mouseExited(MouseEvent evt) {
                button.setBackground(bgColor);
            }
        });
    }

    private void submitQuestion() {
        if (validateInput()) {
            String question = questionTextArea.getText();
            String category = categoryTextField.getText();
            String[] answers = new String[4];
            int correctIndex = 0;

            for (int i = 0; i < 4; i++) {
                answers[i] = answerTextFields[i].getText();
                if (answerRadioButtons[i].isSelected()) {
                    correctIndex = i;
                }
            }

            if (Connexion.saveQuestionCategoryAndAnswersToDatabase(question, category, answers, correctIndex)) {
                showSuccessMessage("Question enregistrée avec succès!");
                resetFields();
            } else {
                showErrorMessage("Erreur lors de l'enregistrement", "Une erreur s'est produite pendant l'enregistrement de la question.");
            }
        } else {
            showWarningMessage("Champs incomplets", "Veuillez remplir tous les champs et fournir 4 réponses.");
        }
    }
    
    private void showSuccessMessage(String message) {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        panel.setBackground(Color.WHITE);
        
        JLabel iconLabel = new JLabel();
        iconLabel.setIcon(createSuccessIcon());
        
        JLabel messageLabel = new JLabel(message);
        messageLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        messageLabel.setForeground(SUCCESS_COLOR.darker());
        
        panel.add(iconLabel, BorderLayout.WEST);
        panel.add(messageLabel, BorderLayout.CENTER);
        
        JOptionPane.showMessageDialog(this, panel, "Succès", JOptionPane.PLAIN_MESSAGE);
    }
    
    private void showWarningMessage(String title, String message) {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        panel.setBackground(Color.WHITE);
        
        JLabel messageLabel = new JLabel("<html>" + message + "</html>");
        messageLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        messageLabel.setForeground(TEXT_COLOR);
        
        panel.add(messageLabel, BorderLayout.CENTER);
        
        JOptionPane.showMessageDialog(this, panel, title, JOptionPane.WARNING_MESSAGE);
    }
    
    private void showErrorMessage(String title, String message) {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        panel.setBackground(Color.WHITE);
        
        JLabel messageLabel = new JLabel("<html>" + message + "</html>");
        messageLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        messageLabel.setForeground(ERROR_COLOR);
        
        panel.add(messageLabel, BorderLayout.CENTER);
        
        JOptionPane.showMessageDialog(this, panel, title, JOptionPane.ERROR_MESSAGE);
    }

    private Icon createSuccessIcon() {
        return new Icon() {
            @Override
            public void paintIcon(Component c, Graphics g, int x, int y) {
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                GradientPaint gradient = new GradientPaint(
                    x, y, SUCCESS_COLOR.brighter(),
                    x+24, y+24, SUCCESS_COLOR.darker()
                );
                g2d.setPaint(gradient);
                g2d.fillOval(x, y, 24, 24);
                
                g2d.setColor(Color.WHITE);
                g2d.setStroke(new BasicStroke(2.5f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
                g2d.drawLine(x+5, y+12, x+10, y+17);
                g2d.drawLine(x+10, y+17, x+18, y+7);
                
                g2d.dispose();
            }
            
            @Override
            public int getIconWidth() {
                return 24;
            }
            
            @Override
            public int getIconHeight() {
                return 24;
            }
        };
    }
    
    private boolean validateInput() {
        if (questionTextArea.getText().trim().isEmpty()) return false;
        if (categoryTextField.getText().trim().isEmpty()) return false;

        for (JTextField field : answerTextFields) {
            if (field.getText().trim().isEmpty()) return false;
        }

        return true;
    }

    private void resetFields() {
        questionTextArea.setText("");
        categoryTextField.setText("");
        for (JTextField field : answerTextFields) {
            field.setText("");
        }
        answerRadioButtons[0].setSelected(true);
    }

    private void returnToTitle() {
        TitleScreenGui titleScreen = new TitleScreenGui(true);
        titleScreen.setLocationRelativeTo(this);
        this.dispose();
        titleScreen.setVisible(true);
    }
    
    class RoundedBorder extends AbstractBorder {
        private int radius;
        private Color color;
        private int thickness;
        
        public RoundedBorder(int radius, Color color, int thickness) {
            this.radius = radius;
            this.color = color;
            this.thickness = thickness;
        }
        
        @Override
        public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(color);
            g2.setStroke(new BasicStroke(thickness));
            g2.drawRoundRect(x, y, width-1, height-1, radius, radius);
            g2.dispose();
        }
        
        @Override
        public Insets getBorderInsets(Component c) {
            return new Insets(radius/2, radius/2, radius/2, radius/2);
        }
        
        @Override
        public Insets getBorderInsets(Component c, Insets insets) {
            insets.left = insets.right = radius/2;
            insets.top = insets.bottom = radius/2;
            return insets;
        }
    }
}