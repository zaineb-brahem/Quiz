package utils;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import constants.Design;

public class StyledComponents {
    
    public static JButton createStyledButton(String text) {
        JButton button = new JButton(text);
        button.setFont(Design.BUTTON_FONT);
        button.setBackground(Design.ACCENT_COLOR);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Design.SECONDARY_COLOR, 2),
            new EmptyBorder(10, 25, 10, 25)
        ));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(Design.SECONDARY_COLOR);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(Design.ACCENT_COLOR);
            }
        });
        
        return button;
    }
    
    public static JTextField createStyledTextField() {
        JTextField textField = new JTextField();
        textField.setFont(Design.TEXT_FONT);
        textField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Design.SECONDARY_COLOR, 1),
            new EmptyBorder(10, 15, 10, 15)
        ));
        textField.setBackground(Color.WHITE);
        return textField;
    }
    
    public static JTextArea createStyledTextArea() {
        JTextArea textArea = new JTextArea();
        textArea.setFont(Design.TEXT_FONT);
        textArea.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Design.SECONDARY_COLOR, 1),
            new EmptyBorder(10, 15, 10, 15)
        ));
        textArea.setBackground(Color.WHITE);
        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);
        return textArea;
    }
    
    public static JLabel createStyledLabel(String text, int alignment) {
        JLabel label = new JLabel(text, alignment);
        label.setFont(Design.TEXT_FONT);
        label.setForeground(Design.PRIMARY_COLOR);
        return label;
    }
    
    public static JLabel createStyledTitleLabel(String text) {
        JLabel label = new JLabel(text, SwingConstants.CENTER);
        label.setFont(Design.TITLE_FONT);
        label.setForeground(Design.PRIMARY_COLOR);
        label.setBorder(new EmptyBorder(10, 0, 20, 0));
        return label;
    }
    
    public static JComboBox<String> createStyledComboBox(String[] items) {
        JComboBox<String> comboBox = new JComboBox<>(items);
        comboBox.setFont(Design.TEXT_FONT);
        comboBox.setBackground(Color.WHITE);
        comboBox.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Design.SECONDARY_COLOR, 1),
            new EmptyBorder(5, 10, 5, 10)
        ));
        comboBox.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, 
                    int index, boolean isSelected, boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                setFont(Design.TEXT_FONT);
                if (isSelected) {
                    setBackground(Design.ACCENT_COLOR);
                    setForeground(Color.WHITE);
                } else {
                    setBackground(Color.WHITE);
                    setForeground(Design.PRIMARY_COLOR);
                }
                return this;
            }
        });
        return comboBox;
    }
    
    public static JRadioButton createStyledRadioButton(String text) {
        JRadioButton radioButton = new JRadioButton(text);
        radioButton.setFont(Design.TEXT_FONT);
        radioButton.setForeground(Design.PRIMARY_COLOR);
        radioButton.setBackground(null);
        radioButton.setFocusPainted(false);
        radioButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return radioButton;
    }
    
    public static JPanel createShadowPanel() {
        JPanel panel = new JPanel();
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Design.SECONDARY_COLOR, 1),
            new EmptyBorder(15, 15, 15, 15)
        ));
        panel.setBackground(Color.WHITE);
        return panel;
    }
    
    public static JPanel createCardPanel() {
        JPanel panel = new JPanel();
        panel.setBorder(BorderFactory.createCompoundBorder(
            new MatteBorder(0, 0, 0, 0, Color.WHITE),
            new EmptyBorder(15, 15, 15, 15)
        ));
        panel.setBackground(Color.WHITE);
        return panel;
    }
    
    public static JSeparator createStyledSeparator() {
        JSeparator separator = new JSeparator();
        separator.setForeground(Design.SECONDARY_COLOR);
        separator.setBackground(Design.SECONDARY_COLOR);
        return separator;
    }
    
    public static JButton createIconButton(ImageIcon icon, String tooltip) {
        JButton button = new JButton(icon);
        button.setToolTipText(tooltip);
        button.setContentAreaFilled(false);
        button.setBorderPainted(false);
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setBorder(new EmptyBorder(5, 5, 5, 5));
        
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(new Color(240, 240, 240));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(null);
            }
        });
        
        return button;
    }
    
    public static JTextField createSearchField() {
        JTextField searchField = new JTextField();
        searchField.setFont(Design.TEXT_FONT);
        searchField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Design.SECONDARY_COLOR, 1),
            new EmptyBorder(8, 35, 8, 10)
        ));
        searchField.setBackground(Color.WHITE);
        return searchField;
    }
    
    public static JScrollPane createStyledScrollPane(Component view) {
        JScrollPane scrollPane = new JScrollPane(view);
        scrollPane.setBorder(BorderFactory.createLineBorder(Design.SECONDARY_COLOR, 1));
        scrollPane.getViewport().setBackground(Color.WHITE);
        
        JScrollBar verticalScrollBar = scrollPane.getVerticalScrollBar();
        verticalScrollBar.setUI(new StyledScrollBarUI());
        
        JScrollBar horizontalScrollBar = scrollPane.getHorizontalScrollBar();
        horizontalScrollBar.setUI(new StyledScrollBarUI());
        
        return scrollPane;
    }
    
    private static class StyledScrollBarUI extends javax.swing.plaf.basic.BasicScrollBarUI {
        @Override
        protected void configureScrollBarColors() {
            this.thumbColor = Design.ACCENT_COLOR;
            this.trackColor = Design.LIGHT_ACCENT;
        }
        
        @Override
        protected JButton createDecreaseButton(int orientation) {
            return createZeroButton();
        }
        
        @Override
        protected JButton createIncreaseButton(int orientation) {
            return createZeroButton();
        }
        
        private JButton createZeroButton() {
            JButton button = new JButton();
            button.setPreferredSize(new Dimension(0, 0));
            button.setMinimumSize(new Dimension(0, 0));
            button.setMaximumSize(new Dimension(0, 0));
            return button;
        }
    }
}