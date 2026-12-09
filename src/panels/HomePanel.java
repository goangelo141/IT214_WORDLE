package src.panels;

import java.awt.*;
import java.awt.event.*;
import java.util.Objects;
import javax.swing.*;
import javax.swing.plaf.basic.BasicButtonUI;

public final class HomePanel extends JPanel {
    private static final long serialVersionUID = 1L;
    private static final Color BACKGROUND = new Color(18, 18, 19);
    private static final Color LINK_HOVER_COLOR = new Color(200, 200, 204);
    private static final Color BUTTON_HOVER_BG = new Color(230, 230, 230);

    public HomePanel(Runnable onPlay, Runnable onGuide, Runnable onExit, Runnable onLogout) {
        Objects.requireNonNull(onPlay, "onPlay");
        Objects.requireNonNull(onGuide, "onGuide");
        Objects.requireNonNull(onExit, "onExit");
        Objects.requireNonNull(onLogout, "onLogout");

        setBackground(BACKGROUND);
        setLayout(new BorderLayout());
        add(createHeader(onLogout), BorderLayout.NORTH);
        add(createMenu(onPlay, onGuide, onExit), BorderLayout.CENTER);
    }

    private JPanel createHeader(Runnable onLogout) {
        JPanel header = new JPanel(new FlowLayout(FlowLayout.RIGHT, 14, 14));
        header.setBackground(BACKGROUND);
        header.add(createTextLink("Log Out", onLogout));
        return header;
    }

    private JPanel createMenu(Runnable onPlay, Runnable onGuide, Runnable onExit) {
        JPanel menu = new JPanel();
        menu.setBackground(BACKGROUND);
        menu.setLayout(new BoxLayout(menu, BoxLayout.Y_AXIS));

        JLabel title = new JLabel("WORD GUESS", SwingConstants.CENTER);
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 42));
        title.setAlignmentX(CENTER_ALIGNMENT);
        menu.add(title);
        menu.add(Box.createVerticalStrut(48));

        menu.add(createActionButton("PLAY", onPlay));
        menu.add(Box.createVerticalStrut(14));
        menu.add(createActionButton("GUIDE", onGuide));
        menu.add(Box.createVerticalStrut(14));
        menu.add(createActionButton("EXIT", onExit));

        JPanel centeredMenu = new JPanel(new GridBagLayout());
        centeredMenu.setBackground(BACKGROUND);
        GridBagConstraints constraints = new GridBagConstraints();
        constraints.insets = new Insets(0, 0, 56, 0);
        centeredMenu.add(menu, constraints);
        return centeredMenu;
    }

    private JButton createActionButton(String text, Runnable action) {
        JButton button = new JButton(text);
        button.setUI(new BasicButtonUI());
        Dimension size = new Dimension(150, 52);
        button.setPreferredSize(size);
        button.setMaximumSize(size);
        button.setMinimumSize(size);
        button.setAlignmentX(CENTER_ALIGNMENT);
        button.setBackground(Color.WHITE);
        button.setForeground(BACKGROUND);
        button.setFont(new Font("Arial", Font.PLAIN, 22));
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

    private JButton createTextLink(String text, Runnable action) {
        JButton link = new JButton(text);
        link.setUI(new BasicButtonUI());
        link.setFont(new Font("Arial", Font.PLAIN, 15));
        link.setForeground(Color.WHITE);
        link.setBackground(BACKGROUND);
        link.setOpaque(false);
        link.setContentAreaFilled(false);
        link.setBorderPainted(false);
        link.setFocusPainted(false);
        link.setBorder(BorderFactory.createEmptyBorder(6, 8, 6, 8));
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
}
