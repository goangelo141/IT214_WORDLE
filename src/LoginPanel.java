package src;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.RenderingHints;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.Objects;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.plaf.basic.BasicButtonUI;
import javax.swing.plaf.basic.BasicPasswordFieldUI;
import javax.swing.plaf.basic.BasicTextFieldUI;

/**
 * Dark-themed login screen matching the Word Guess UI mockup.
 */
public final class LoginPanel extends JPanel {
    private static final long serialVersionUID = 1L;
    private static final Color BACKGROUND = new Color(18, 18, 19);
    private static final Color INPUT_BORDER = new Color(68, 68, 70);
    private static final Color INPUT_FOCUS_BORDER = new Color(130, 130, 134);
    private static final Color PLACEHOLDER_COLOR = new Color(135, 135, 138);
    private static final Color LINK_HOVER_COLOR = new Color(200, 200, 204);
    private static final Color BUTTON_HOVER_BG = new Color(230, 230, 230);

    private static final int FIELD_WIDTH = 310;
    private static final int FIELD_HEIGHT = 40;

    private final PlaceholderTextField usernameField;
    private final PlaceholderPasswordField passwordField;

    public LoginPanel(Runnable onLogin, Runnable onRegister, Runnable onForgotPassword) {
        Objects.requireNonNull(onLogin, "onLogin");
        Objects.requireNonNull(onRegister, "onRegister");
        Objects.requireNonNull(onForgotPassword, "onForgotPassword");

        setBackground(BACKGROUND);
        setLayout(new GridBagLayout());

        JPanel form = new JPanel();
        form.setBackground(BACKGROUND);
        form.setLayout(new BoxLayout(form, BoxLayout.Y_AXIS));

        JLabel titleLabel = new JLabel("WORD GUESS", SwingConstants.CENTER);
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 34));
        titleLabel.setAlignmentX(CENTER_ALIGNMENT);
        form.add(titleLabel);
        form.add(Box.createVerticalStrut(36));

        usernameField = new PlaceholderTextField("Username");
        configureInputField(usernameField);
        form.add(usernameField);
        form.add(Box.createVerticalStrut(18));

        passwordField = new PlaceholderPasswordField("Password");
        configureInputField(passwordField);
        form.add(passwordField);
        form.add(Box.createVerticalStrut(8));

        JPanel linksRow = new JPanel(new BorderLayout());
        linksRow.setBackground(BACKGROUND);
        linksRow.setPreferredSize(new Dimension(FIELD_WIDTH, 22));
        linksRow.setMaximumSize(new Dimension(FIELD_WIDTH, 22));
        linksRow.setAlignmentX(CENTER_ALIGNMENT);

        JButton registerLink = createTextLink("Register Now", SwingConstants.LEFT, onRegister);
        JButton forgotLink = createTextLink("Forgot Password?", SwingConstants.RIGHT, onForgotPassword);
        linksRow.add(registerLink, BorderLayout.WEST);
        linksRow.add(forgotLink, BorderLayout.EAST);
        form.add(linksRow);
        form.add(Box.createVerticalStrut(38));

        JButton enterButton = createEnterButton(onLogin);
        form.add(enterButton);

        usernameField.addActionListener(e -> passwordField.requestFocusInWindow());
        passwordField.addActionListener(e -> onLogin.run());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 1.0;
        gbc.weighty = 0.42;
        add(Box.createVerticalGlue(), gbc);

        gbc.gridy = 1;
        gbc.weighty = 0.0;
        add(form, gbc);

        gbc.gridy = 2;
        gbc.weighty = 0.58;
        add(Box.createVerticalGlue(), gbc);
    }

    public String getUsername() {
        return usernameField.getText().trim();
    }

    public char[] getPassword() {
        return passwordField.getPassword();
    }

    private void configureInputField(JTextField field) {
        Dimension size = new Dimension(FIELD_WIDTH, FIELD_HEIGHT);
        field.setPreferredSize(size);
        field.setMaximumSize(size);
        field.setMinimumSize(size);
        field.setAlignmentX(CENTER_ALIGNMENT);
        field.setBackground(BACKGROUND);
        field.setForeground(Color.WHITE);
        field.setCaretColor(Color.WHITE);
        field.setFont(new Font("Arial", Font.PLAIN, 15));
        field.setOpaque(true);
        setFieldBorder(field, INPUT_BORDER);

        field.addFocusListener(new java.awt.event.FocusAdapter() {
            @Override
            public void focusGained(java.awt.event.FocusEvent e) {
                setFieldBorder(field, INPUT_FOCUS_BORDER);
            }

            @Override
            public void focusLost(java.awt.event.FocusEvent e) {
                setFieldBorder(field, INPUT_BORDER);
            }
        });
    }

    private void setFieldBorder(JTextField field, Color borderColor) {
        field.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(borderColor, 1),
            BorderFactory.createEmptyBorder(0, 12, 0, 12)
        ));
    }

    private JButton createTextLink(String text, int horizontalAlignment, Runnable action) {
        JButton link = new JButton(text);
        link.setUI(new BasicButtonUI());
        link.setFont(new Font("Arial", Font.PLAIN, 12));
        link.setForeground(Color.WHITE);
        link.setBackground(BACKGROUND);
        link.setOpaque(false);
        link.setContentAreaFilled(false);
        link.setBorderPainted(false);
        link.setFocusPainted(false);
        link.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        link.setHorizontalAlignment(horizontalAlignment);
        link.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        link.addActionListener(e -> action.run());
        link.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                link.setForeground(LINK_HOVER_COLOR);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                link.setForeground(Color.WHITE);
            }
        });
        return link;
    }

    private JButton createEnterButton(Runnable onLogin) {
        JButton button = new JButton("ENTER");
        button.setUI(new BasicButtonUI());
        Dimension size = new Dimension(112, 40);
        button.setPreferredSize(size);
        button.setMaximumSize(size);
        button.setMinimumSize(size);
        button.setAlignmentX(CENTER_ALIGNMENT);
        button.setBackground(Color.WHITE);
        button.setForeground(BACKGROUND);
        button.setFont(new Font("Arial", Font.PLAIN, 19));
        button.setOpaque(true);
        button.setBorderPainted(false);
        button.setFocusPainted(false);
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        button.addActionListener(e -> onLogin.run());
        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                button.setBackground(BUTTON_HOVER_BG);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                button.setBackground(Color.WHITE);
            }
        });
        return button;
    }

    private static void paintPlaceholder(Graphics g, JTextField field, String placeholder, boolean isEmpty) {
        if (!isEmpty) {
            return;
        }
        Graphics2D g2 = (Graphics2D) g.create();
        try {
            g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
            g2.setColor(PLACEHOLDER_COLOR);
            g2.setFont(field.getFont());
            int x = field.getInsets().left;
            int y = (field.getHeight() - g2.getFontMetrics().getHeight()) / 2
                + g2.getFontMetrics().getAscent();
            g2.drawString(placeholder, x, y);
        } finally {
            g2.dispose();
        }
    }

    private static final class PlaceholderTextField extends JTextField {
        private static final long serialVersionUID = 1L;
        private final String placeholder;

        private PlaceholderTextField(String placeholder) {
            this.placeholder = placeholder;
            setUI(new BasicTextFieldUI());
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            paintPlaceholder(g, this, placeholder, getText().isEmpty());
        }
    }

    private static final class PlaceholderPasswordField extends JPasswordField {
        private static final long serialVersionUID = 1L;
        private final String placeholder;

        private PlaceholderPasswordField(String placeholder) {
            this.placeholder = placeholder;
            setUI(new BasicPasswordFieldUI());
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            paintPlaceholder(g, this, placeholder, getPassword().length == 0);
        }
    }
}
