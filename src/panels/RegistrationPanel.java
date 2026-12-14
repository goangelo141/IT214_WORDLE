package src.panels;

import java.awt.*;
import java.awt.event.*;
import java.util.Arrays;
import java.util.Objects;
import java.util.function.BiConsumer;
import javax.swing.*;
import javax.swing.plaf.basic.BasicButtonUI;
import javax.swing.plaf.basic.BasicPasswordFieldUI;
import javax.swing.plaf.basic.BasicTextFieldUI;

public final class RegistrationPanel extends JPanel {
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
    private final PlaceholderPasswordField confirmPasswordField;

    public RegistrationPanel(BiConsumer<String, char[]> onRegister, Runnable onBack) {
        Objects.requireNonNull(onRegister, "onRegister");
        Objects.requireNonNull(onBack, "onBack");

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
        form.add(Box.createVerticalStrut(18));

        confirmPasswordField = new PlaceholderPasswordField("Confirm Password");
        configureInputField(confirmPasswordField);
        form.add(confirmPasswordField);
        form.add(Box.createVerticalStrut(18));

        JButton registerButton = createActionButton("REGISTER", () -> submitRegistration(onRegister));
        form.add(registerButton);
        form.add(Box.createVerticalStrut(30));

        JButton backLink = createTextLink("Already have an account? Login", SwingConstants.CENTER, onBack);
        form.add(backLink);

        addCenteredForm(form);

        usernameField.addActionListener(event -> passwordField.requestFocusInWindow());
        passwordField.addActionListener(event -> confirmPasswordField.requestFocusInWindow());
        confirmPasswordField.addActionListener(event -> submitRegistration(onRegister));
    }

    public String getUsername() {
        return usernameField.getText().trim();
    }

    public char[] getPassword() {
        return passwordField.getPassword();
    }

    private void submitRegistration(BiConsumer<String, char[]> onRegister) {
        String username = getUsername();
        char[] password = getPassword();
        char[] confirmation = confirmPasswordField.getPassword();

        if (username.isEmpty()) {
            Arrays.fill(password, '\0');
            Arrays.fill(confirmation, '\0');
            passwordField.setText("");
            confirmPasswordField.setText("");
            JOptionPane.showMessageDialog(
                this,
                "Enter a username.",
                "Missing information",
                JOptionPane.INFORMATION_MESSAGE
            );
            return;
        }

        if (password.length == 0) {
            Arrays.fill(confirmation, '\0');
            JOptionPane.showMessageDialog(
                this,
                "Enter a password.",
                "Missing information",
                JOptionPane.INFORMATION_MESSAGE
            );
            return;
        }

        if (confirmation.length == 0) {
            Arrays.fill(password, '\0');
            JOptionPane.showMessageDialog(
                this,
                "Confirm your password.",
                "Missing information",
                JOptionPane.INFORMATION_MESSAGE
            );
            return;
        }

        if (!Arrays.equals(password, confirmation)) {
            Arrays.fill(password, '\0');
            Arrays.fill(confirmation, '\0');
            confirmPasswordField.setText("");
            JOptionPane.showMessageDialog(
                this,
                "Passwords do not match.",
                "Password mismatch",
                JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        try {
            onRegister.accept(username, password);
        } finally {
            Arrays.fill(password, '\0');
            Arrays.fill(confirmation, '\0');
            passwordField.setText("");
            confirmPasswordField.setText("");
        }
    }

    private void addCenteredForm(JPanel form) {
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

        field.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent event) {
                setFieldBorder(field, INPUT_FOCUS_BORDER);
            }

            @Override
            public void focusLost(FocusEvent event) {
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
        link.setAlignmentX(CENTER_ALIGNMENT);
        link.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        link.addActionListener(event -> action.run());
        link.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent event) {
                link.setForeground(LINK_HOVER_COLOR);
            }

            @Override
            public void mouseExited(MouseEvent event) {
                link.setForeground(Color.WHITE);
            }
        });
        return link;
    }

    private JButton createActionButton(String text, Runnable action) {
        JButton button = new JButton(text);
        button.setUI(new BasicButtonUI());
        Dimension size = new Dimension(150, 40);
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
        button.addActionListener(event -> action.run());
        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent event) {
                button.setBackground(BUTTON_HOVER_BG);
            }

            @Override
            public void mouseExited(MouseEvent event) {
                button.setBackground(Color.WHITE);
            }
        });
        return button;
    }

    private static void paintPlaceholder(Graphics graphics, JTextField field, String placeholder,
                                         boolean isEmpty) {
        if (!isEmpty) {
            return;
        }
        Graphics2D g2 = (Graphics2D) graphics.create();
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
        protected void paintComponent(Graphics graphics) {
            super.paintComponent(graphics);
            paintPlaceholder(graphics, this, placeholder, getText().isEmpty());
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
        protected void paintComponent(Graphics graphics) {
            super.paintComponent(graphics);
            paintPlaceholder(graphics, this, placeholder, getPassword().length == 0);
        }
    }
}
