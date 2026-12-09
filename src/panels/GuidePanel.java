package src.panels;

import java.awt.*;
import java.awt.event.*;
import java.util.Objects;
import javax.swing.*;
import javax.swing.plaf.basic.BasicButtonUI;

public final class GuidePanel extends JPanel {
    private static final long serialVersionUID = 1L;
    private static final Color BACKGROUND = new Color(18, 18, 19);
    private static final Color TILE_BORDER = new Color(58, 58, 60);
    private static final Color CORRECT = new Color(83, 141, 78);
    private static final Color PRESENT = new Color(181, 159, 59);
    private static final Color ABSENT = new Color(58, 58, 60);
    private static final Color BUTTON_HOVER = new Color(230, 230, 230);

    private static final int CONTENT_WIDTH = 410;
    private static final int TILE_SIZE = 58;
    private static final int TILE_GAP = 12;

    public GuidePanel(Runnable onBack) {
        Objects.requireNonNull(onBack, "onBack");
        setBackground(BACKGROUND);
        setLayout(new BorderLayout());
        add(createHeader(onBack), BorderLayout.NORTH);
        add(createInstructions(), BorderLayout.CENTER);
    }

    private JPanel createHeader(Runnable onBack) {
        JPanel header = new JPanel(new FlowLayout(FlowLayout.RIGHT, 14, 14));
        header.setBackground(BACKGROUND);

        JButton back = new JButton("BACK");
        back.setUI(new BasicButtonUI());
        back.setPreferredSize(new Dimension(124, 48));
        back.setBackground(Color.WHITE);
        back.setForeground(Color.BLACK);
        back.setFont(new Font("Arial", Font.PLAIN, 24));
        back.setOpaque(true);
        back.setBorderPainted(false);
        back.setFocusPainted(false);
        back.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        back.addActionListener(event -> onBack.run());
        back.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent event) {
                back.setBackground(BUTTON_HOVER);
            }

            @Override
            public void mouseExited(MouseEvent event) {
                back.setBackground(Color.WHITE);
            }
        });
        header.add(back);
        return header;
    }

    private JPanel createInstructions() {
        JPanel content = new JPanel();
        content.setBackground(BACKGROUND);
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.setBorder(BorderFactory.createEmptyBorder(22, 24, 20, 24));

        addParagraph(content, "Each guess must be a valid 5-letter word. Hit the enter button to submit.");
        content.add(Box.createVerticalStrut(18));
        addParagraph(content, "After each guess, the color of the tiles will change to show how close your guess was to the word.");
        content.add(Box.createVerticalStrut(28));

        JLabel examplesTitle = new JLabel("Examples");
        examplesTitle.setForeground(Color.WHITE);
        examplesTitle.setFont(new Font("Arial", Font.BOLD, 16));
        examplesTitle.setAlignmentX(LEFT_ALIGNMENT);
        content.add(examplesTitle);
        content.add(Box.createVerticalStrut(20));

        addExample(content, "READY", 2, CORRECT,
            "The letter A is in the word and in the correct spot.");
        content.add(Box.createVerticalStrut(30));
        addExample(content, "LIGHT", 1, PRESENT,
            "The letter I is in the word but in the wrong spot.");
        content.add(Box.createVerticalStrut(30));
        addExample(content, "FOCUS", 3, ABSENT,
            "The letter U is not in the word in any spot.");

        return content;
    }

    private void addParagraph(JPanel panel, String text) {
        JLabel label = new JLabel(
            "<html><div style='width:" + CONTENT_WIDTH + "px'>" + text + "</div></html>"
        );
        label.setForeground(Color.WHITE);
        label.setFont(new Font("Arial", Font.PLAIN, 16));
        label.setAlignmentX(LEFT_ALIGNMENT);
        panel.add(label);
    }

    private void addExample(JPanel panel, String word, int coloredIndex,
                            Color tileColor, String explanation) {
        JPanel row = new JPanel();
        row.setBackground(BACKGROUND);
        row.setLayout(new BoxLayout(row, BoxLayout.X_AXIS));
        row.setAlignmentX(LEFT_ALIGNMENT);

        for (int i = 0; i < word.length(); i++) {
            JLabel tile = new JLabel(String.valueOf(word.charAt(i)), SwingConstants.CENTER);
            tile.setOpaque(true);
            tile.setPreferredSize(new Dimension(TILE_SIZE, TILE_SIZE));
            tile.setMinimumSize(new Dimension(TILE_SIZE, TILE_SIZE));
            tile.setMaximumSize(new Dimension(TILE_SIZE, TILE_SIZE));
            tile.setForeground(Color.WHITE);
            tile.setFont(new Font("Arial", Font.BOLD, 38));
            tile.setBackground(i == coloredIndex ? tileColor : BACKGROUND);
            tile.setBorder(BorderFactory.createLineBorder(TILE_BORDER, 3));
            row.add(tile);
            if (i < word.length() - 1) {
                row.add(Box.createHorizontalStrut(TILE_GAP));
            }
        }

        panel.add(row);
        panel.add(Box.createVerticalStrut(12));

        JLabel caption = new JLabel(
            "<html><div style='width:" + CONTENT_WIDTH + "px'>" + explanation + "</div></html>"
        );
        caption.setForeground(Color.WHITE);
        caption.setFont(new Font("Arial", Font.PLAIN, 15));
        caption.setAlignmentX(LEFT_ALIGNMENT);
        panel.add(caption);
    }
}
