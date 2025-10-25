package interfaces;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.util.ArrayList;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.text.DefaultCaret;

import constants.Design;
import database.Answer;
import database.Category;
import database.Connexion;
import database.Question;

public class QuizScreenGui extends JFrame implements ActionListener {
    private JLabel scoreLabel;
    private JTextArea questionTextArea;
    private JButton[] answerButtons;
    private JButton nextButton;
    private JProgressBar progressBar;

    private Category category;
    private ArrayList<Question> questions;
    private Question currentQuestion;
    private int currentQuestionNumber = 0;
    private int numOfQuestions;
    private int score = 0;
    private boolean firstChoiceMade = false;

    private final Color PRIMARY_BG = new Color(245, 248, 250);     
    private final Color ACCENT_COLOR = new Color(79, 129, 189);    
    private final Color TEXT_COLOR = new Color(50, 60, 70);       
    private final Color SUCCESS_COLOR = new Color(76, 175, 80);  
    private final Color ERROR_COLOR = new Color(211, 47, 47);  
    private final Color BUTTON_BG = new Color(255, 255, 255); 
    private final Color HOVER_COLOR = new Color(235, 242, 248);  

    public QuizScreenGui(Category category, int numOfQuestions) {
        super("Quiz - " + category.getCategoryName());
        setSize(720, 680);
        setLayout(new BorderLayout(0, 0));
        setLocationRelativeTo(null);
        setResizable(false);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        getContentPane().setBackground(PRIMARY_BG);

        answerButtons = new JButton[4];
        this.category = category;
        this.questions = Connexion.getQuestions(category);
        this.numOfQuestions = Math.min(numOfQuestions, questions.size());

        for (Question question : questions) {
            ArrayList<Answer> answers = Connexion.getAnswers(question);
            question.setAnswers(answers);
        }

        currentQuestion = questions.get(currentQuestionNumber);
        addGuiComponents();
    }

    private void addGuiComponents() {
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout(0, 0));
        mainPanel.setBackground(PRIMARY_BG);
        
        JPanel headerPanel = new JPanel();
        headerPanel.setLayout(new BorderLayout());
        headerPanel.setBackground(ACCENT_COLOR);
        headerPanel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        
        JLabel categoryLabel = new JLabel(category.getCategoryName());
        categoryLabel.setFont(new Font("Segoe UI", Font.BOLD, 22));
        categoryLabel.setForeground(Color.WHITE);
        
        scoreLabel = new JLabel("Score: " + score + "/" + numOfQuestions);
        scoreLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        scoreLabel.setForeground(Color.WHITE);
        scoreLabel.setHorizontalAlignment(SwingConstants.RIGHT);
        
        headerPanel.add(categoryLabel, BorderLayout.WEST);
        headerPanel.add(scoreLabel, BorderLayout.EAST);
        
        JPanel progressPanel = new JPanel();
        progressPanel.setLayout(new BorderLayout());
        progressPanel.setBackground(PRIMARY_BG);
        progressPanel.setBorder(BorderFactory.createEmptyBorder(15, 25, 5, 25));
        
        JLabel progressLabel = new JLabel("Question " + (currentQuestionNumber + 1) + " sur " + numOfQuestions);
        progressLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        progressLabel.setForeground(TEXT_COLOR);
        
        progressBar = new JProgressBar(0, numOfQuestions);
        progressBar.setValue(currentQuestionNumber + 1);
        progressBar.setForeground(ACCENT_COLOR);
        progressBar.setBackground(new Color(220, 225, 230));
        progressBar.setBorderPainted(false);
        progressBar.setPreferredSize(new Dimension(getWidth(), 8));
        
        progressPanel.add(progressLabel, BorderLayout.NORTH);
        progressPanel.add(progressBar, BorderLayout.SOUTH);
        
        JPanel questionPanel = new JPanel();
        questionPanel.setLayout(new BorderLayout());
        questionPanel.setBackground(PRIMARY_BG);
        questionPanel.setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));
        
        questionTextArea = new JTextArea(currentQuestion.getQuestionText());
        questionTextArea.setFont(new Font("Segoe UI", Font.BOLD, 18));
        questionTextArea.setLineWrap(true);
        questionTextArea.setWrapStyleWord(true);
        questionTextArea.setEditable(false);
        questionTextArea.setBackground(PRIMARY_BG);
        questionTextArea.setForeground(TEXT_COLOR);
        questionTextArea.setBorder(BorderFactory.createEmptyBorder(10, 5, 10, 5));
        
        JScrollPane questionScroll = new JScrollPane(questionTextArea);
        questionScroll.setBorder(BorderFactory.createEmptyBorder());
        questionScroll.setBackground(PRIMARY_BG);
        questionScroll.getViewport().setBackground(PRIMARY_BG);
        
        questionPanel.add(questionScroll, BorderLayout.CENTER);
        
        JPanel answersPanel = new JPanel();
        answersPanel.setLayout(new GridLayout(4, 1, 0, 12));
        answersPanel.setBackground(PRIMARY_BG);
        answersPanel.setBorder(BorderFactory.createEmptyBorder(5, 25, 20, 25));
        
        for (int i = 0; i < currentQuestion.getAnswers().size(); i++) {
            Answer answer = currentQuestion.getAnswers().get(i);
            answerButtons[i] = createAnswerButton(answer.getAnswerText());
            answersPanel.add(answerButtons[i]);
        }
        
        JPanel navPanel = new JPanel();
        navPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 15));
        navPanel.setBackground(new Color(235, 240, 245));
        navPanel.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, new Color(220, 225, 230)));
        
        JButton returnButton = new JButton("Quitter");
        styleNavigationButton(returnButton, new Color(200, 210, 220), TEXT_COLOR);
        returnButton.addActionListener(e -> returnToTitle());
        
        nextButton = new JButton("Suivant");
        styleNavigationButton(nextButton, ACCENT_COLOR, Color.WHITE);
        nextButton.addActionListener(e -> nextQuestion());
        nextButton.setVisible(false);
        
        navPanel.add(returnButton);
        navPanel.add(nextButton);
        
        mainPanel.add(headerPanel, BorderLayout.NORTH);
        
        JPanel centerPanel = new JPanel(new BorderLayout());
        centerPanel.setBackground(PRIMARY_BG);
        centerPanel.add(progressPanel, BorderLayout.NORTH);
        centerPanel.add(questionPanel, BorderLayout.CENTER);
        centerPanel.add(answersPanel, BorderLayout.SOUTH);
        
        mainPanel.add(centerPanel, BorderLayout.CENTER);
        mainPanel.add(navPanel, BorderLayout.SOUTH);
        
        add(mainPanel);
    }

    private JButton createAnswerButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setBackground(BUTTON_BG);
        button.setForeground(TEXT_COLOR);
        button.setHorizontalAlignment(SwingConstants.LEFT);
        button.setBorder(BorderFactory.createCompoundBorder(
                new RoundedBorder(8, new Color(210, 215, 220), 1),
                BorderFactory.createEmptyBorder(12, 20, 12, 20)
        ));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.addActionListener(this);
        
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                if (button.isEnabled()) {
                    button.setBackground(HOVER_COLOR);
                }
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                if (button.isEnabled()) {
                    button.setBackground(BUTTON_BG);
                }
            }
        });
        
        return button;
    }
    
    private void styleNavigationButton(JButton button, Color bgColor, Color textColor) {
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setFocusPainted(false);
        button.setBackground(bgColor);
        button.setForeground(textColor);
        button.setBorder(BorderFactory.createCompoundBorder(
                new RoundedBorder(6, bgColor.darker(), 0),
                BorderFactory.createEmptyBorder(8, 20, 8, 20)
        ));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(bgColor.darker());
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(bgColor);
            }
        });
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        JButton clickedButton = (JButton) e.getSource();
        
        for (JButton button : answerButtons) {
            button.setEnabled(false);
            button.setBackground(new Color(240, 240, 240));
        }

        Answer correctAnswer = getCorrectAnswer();

        if (clickedButton.getText().equals(correctAnswer.getAnswerText())) {
            clickedButton.setBackground(SUCCESS_COLOR);
            clickedButton.setForeground(Color.WHITE);
            playSound("sounds/success.wav");
            
            if (!firstChoiceMade) {
                score++;
                updateScore();
            }
        } else {
            clickedButton.setBackground(ERROR_COLOR);
            clickedButton.setForeground(Color.WHITE);
            highlightCorrectAnswer(correctAnswer);
            playSound("sounds/error.wav");
        }

        nextButton.setVisible(true);
        firstChoiceMade = true;
    }

    private void nextQuestion() {
        for (JButton button : answerButtons) {
            button.setEnabled(true);
            button.setBackground(BUTTON_BG);
            button.setForeground(TEXT_COLOR);
        }

        currentQuestionNumber++;
        if (currentQuestionNumber < numOfQuestions) {
            currentQuestion = questions.get(currentQuestionNumber);
            questionTextArea.setText(currentQuestion.getQuestionText());
            
            for (int i = 0; i < currentQuestion.getAnswers().size(); i++) {
                answerButtons[i].setText(currentQuestion.getAnswers().get(i).getAnswerText());
            }
            
            progressBar.setValue(currentQuestionNumber + 1);
            ((JLabel)((JPanel)progressBar.getParent()).getComponent(0)).setText(
                    "Question " + (currentQuestionNumber + 1) + " sur " + numOfQuestions);
            
            nextButton.setVisible(false);
            firstChoiceMade = false;
        } else {
            showFinalResults();
        }
    }

    private Answer getCorrectAnswer() {
        for (Answer a : currentQuestion.getAnswers()) {
            if (a.isCorrect()) return a;
        }
        return null;
    }

    private void highlightCorrectAnswer(Answer correctAnswer) {
        for (JButton button : answerButtons) {
            if (button.getText().equals(correctAnswer.getAnswerText())) {
                button.setBackground(SUCCESS_COLOR);
                button.setForeground(Color.WHITE);
                break;
            }
        }
    }

    private void updateScore() {
        scoreLabel.setText("Score: " + score + "/" + numOfQuestions);
    }

    private void showFinalResults() {
        JDialog resultDialog = new JDialog(this, "Résultats du Quiz", true);
        resultDialog.setSize(450, 300);
        resultDialog.setLocationRelativeTo(this);
        resultDialog.setLayout(new BorderLayout());
        
        JPanel contentPanel = new JPanel(new BorderLayout());
        contentPanel.setBackground(Color.WHITE);
        contentPanel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));
        
        JPanel resultPanel = new JPanel();
        resultPanel.setLayout(new BoxLayout(resultPanel, BoxLayout.Y_AXIS));
        resultPanel.setBackground(Color.WHITE);
        
        JLabel titleLabel = new JLabel("Quiz terminé !");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        titleLabel.setForeground(TEXT_COLOR);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JSeparator separator = new JSeparator();
        separator.setForeground(new Color(220, 225, 230));
        separator.setBackground(new Color(220, 225, 230));
        separator.setMaximumSize(new Dimension(300, 1));
        separator.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JLabel scoreResultLabel = new JLabel("Votre score final: " + score + "/" + numOfQuestions);
        scoreResultLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        scoreResultLabel.setForeground(ACCENT_COLOR);
        scoreResultLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JLabel messageLabel = new JLabel();
        messageLabel.setFont(new Font("Segoe UI", Font.ITALIC, 16));
        messageLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        if (score == numOfQuestions) {
            messageLabel.setText("Félicitations ! Score parfait !");
            messageLabel.setForeground(SUCCESS_COLOR);
        } else if (score >= numOfQuestions * 0.7) {
            messageLabel.setText("Bon travail !");
            messageLabel.setForeground(ACCENT_COLOR);
        } else if (score >= numOfQuestions * 0.5) {
            messageLabel.setText("Pas mal, continuez !");
            messageLabel.setForeground(ACCENT_COLOR);
        } else {
            messageLabel.setText("Essayez encore, vous pouvez faire mieux !");
            messageLabel.setForeground(TEXT_COLOR);
        }
        
        JButton closeButton = new JButton("Retour à l'accueil");
        closeButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        closeButton.setBackground(ACCENT_COLOR);
        closeButton.setForeground(Color.WHITE);
        closeButton.setBorder(BorderFactory.createCompoundBorder(
                new RoundedBorder(6, ACCENT_COLOR.darker(), 0),
                BorderFactory.createEmptyBorder(10, 20, 10, 20)
        ));
        closeButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        closeButton.setMaximumSize(new Dimension(200, 40));
        closeButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        closeButton.addActionListener(e -> {
            resultDialog.dispose();
            returnToTitle();
        });
        
        resultPanel.add(Box.createVerticalGlue());
        resultPanel.add(titleLabel);
        resultPanel.add(Box.createRigidArea(new Dimension(0, 15)));
        resultPanel.add(separator);
        resultPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        resultPanel.add(scoreResultLabel);
        resultPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        resultPanel.add(messageLabel);
        resultPanel.add(Box.createRigidArea(new Dimension(0, 30)));
        resultPanel.add(closeButton);
        resultPanel.add(Box.createVerticalGlue());
        
        contentPanel.add(resultPanel, BorderLayout.CENTER);
        resultDialog.add(contentPanel);
        resultDialog.setVisible(true);
    }

    private void returnToTitle() {
        TitleScreenGui title = new TitleScreenGui(false);
        title.setLocationRelativeTo(this);
        dispose();
        title.setVisible(true);
    }

    private void playSound(String filepath) {
        try {
            AudioInputStream input = AudioSystem.getAudioInputStream(new File(filepath));
            Clip clip = AudioSystem.getClip();
            clip.open(input);
            clip.start();
        } catch (Exception ex) {
            System.out.println("Erreur audio: " + ex.getMessage());
        }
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