package src.panels;

import java.awt.*;
import java.awt.event.*;
import java.util.Arrays;
import java.util.Objects;
import javax.swing.*;
import javax.swing.plaf.basic.BasicButtonUI;
import javax.swing.plaf.basic.BasicPasswordFieldUI;
import javax.swing.plaf.basic.BasicTextFieldUI;

public final class ForgotPasswordPanel extends JPanel {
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
    private final PlaceholderTextField streakField;
    private final PlaceholderPasswordField passwordField;
    private final PlaceholderPasswordField confirmPasswordField;
    private final CardLayout stepLayout;
    private final JPanel steps;
    private final PasswordResetHandler onReset;

    public ForgotPasswordPanel(PasswordResetHandler onReset, Runnable onBack) {
        this.onReset = Objects.requireNonNull(onReset, "onReset");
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

        streakField = new PlaceholderTextField("Current Win Streak");
        configureInputField(streakField);

        passwordField = new PlaceholderPasswordField("New Password");
        configureInputField(passwordField);

        confirmPasswordField = new PlaceholderPasswordField("Confirm New Password");
        configureInputField(confirmPasswordField);

        stepLayout = new CardLayout();
        steps = new JPanel(stepLayout);
        steps.setBackground(BACKGROUND);
        steps.add(createVerificationStep(), "verify");
        steps.add(createNewPasswordStep(), "new-password");
        form.add(steps);
        form.add(Box.createVerticalStrut(24));

        JButton backLink = createTextLink("Back to Login", onBack);
        form.add(backLink);

        addCenteredForm(form);

        usernameField.addActionListener(event -> streakField.requestFocusInWindow());
        streakField.addActionListener(event -> showNewPasswordStep());
        passwordField.addActionListener(event -> confirmPasswordField.requestFocusInWindow());
        confirmPasswordField.addActionListener(event -> finishReset());
    }

    private JPanel createVerificationStep() {
        JPanel step = new JPanel();
        step.setBackground(BACKGROUND);
        step.setLayout(new BoxLayout(step, BoxLayout.Y_AXIS));
        step.add(createStepDescription("Enter your username and current win streak."));
        step.add(Box.createVerticalStrut(18));
        step.add(usernameField);
        step.add(Box.createVerticalStrut(18));
        step.add(streakField);
        step.add(Box.createVerticalStrut(38));
        step.add(createActionButton("CONTINUE", 150, this::showNewPasswordStep));
        return step;
    }

    private JPanel createNewPasswordStep() {
        JPanel step = new JPanel();
        step.setBackground(BACKGROUND);
        step.setLayout(new BoxLayout(step, BoxLayout.Y_AXIS));
        step.add(createStepDescription("Choose a new password for your account."));
        step.add(Box.createVerticalStrut(18));
        step.add(passwordField);
        step.add(Box.createVerticalStrut(18));
        step.add(confirmPasswordField);
        step.add(Box.createVerticalStrut(38));
        step.add(createActionButton("RESET PASSWORD", 220, this::finishReset));
        step.add(Box.createVerticalStrut(18));
        step.add(createTextLink(
            "Return to Username & Win Streak",
            () -> stepLayout.show(steps, "verify")
        ));
        return step;
    }

    private JLabel createStepDescription(String text) {
        JLabel description = new JLabel(
            "<html><div style='text-align: center; width: 290px;'>" + text + "</div></html>",
            SwingConstants.CENTER
        );
        description.setForeground(new Color(190, 190, 190));
        description.setFont(new Font("Arial", Font.PLAIN, 13));
        description.setAlignmentX(CENTER_ALIGNMENT);
        return description;
    }

    private void showNewPasswordStep() {
        String username = usernameField.getText().trim();
        String streakText = streakField.getText().trim();
        if (username.isEmpty() || streakText.isEmpty()) {
            JOptionPane.showMessageDialog(
                this,
                "Enter your username and current win streak.",
                "Missing information",
                JOptionPane.INFORMATION_MESSAGE
            );
            return;
        }
        try {
            if (Integer.parseInt(streakText) < 0) {
                throw new NumberFormatException();
            }
        } catch (NumberFormatException exception) {
            JOptionPane.showMessageDialog(
                this,
                "Enter a valid current win streak.",
                "Invalid information",
                JOptionPane.INFORMATION_MESSAGE
            );
            return;
        }
        stepLayout.show(steps, "new-password");
        passwordField.requestFocusInWindow();
    }

    private void finishReset() {
        char[] password = passwordField.getPassword();
        char[] confirmation = confirmPasswordField.getPassword();
        if (password.length == 0) {
            Arrays.fill(confirmation, '\0');
            JOptionPane.showMessageDialog(
                this,
                "Enter a new password.",
                "Missing information",
                JOptionPane.INFORMATION_MESSAGE
            );
            return;
        }
        if (confirmation.length == 0) {
            Arrays.fill(password, '\0');
            JOptionPane.showMessageDialog(
                this,
                "Confirm your new password.",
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
            onReset.reset(
                usernameField.getText().trim(),
                Integer.parseInt(streakField.getText().trim()),
                password
            );
        } finally {
            Arrays.fill(password, '\0');
            Arrays.fill(confirmation, '\0');
            passwordField.setText("");
            confirmPasswordField.setText("");
        }
    }

    @FunctionalInterface
    public interface PasswordResetHandler {
        void reset(String username, int currentStreak, char[] newPassword);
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

    private JButton createTextLink(String text, Runnable action) {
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

    private JButton createActionButton(String text, int width, Runnable action) {
        JButton button = new JButton(text);
        button.setUI(new BasicButtonUI());
        Dimension size = new Dimension(width, 40);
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
