import javax.swing.*;
import java.awt.*;

public class TrickComboTally {

    static int total = 0;
    static int multiplier = 1;
    static JLabel scoreLabel;
    static JLabel comboLabel;
    static JLabel multiplierLabel;

    public static void main(String[] args) {
        JFrame frame = new JFrame("🛹 Skate Trick Combo Tally");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(480, 380);
        frame.setLayout(new BorderLayout(10, 10));
        frame.getContentPane().setBackground(new Color(20, 20, 30));

        // ── Score Display ──────────────────────────────────────────────
        JPanel scorePanel = new JPanel(new GridLayout(2, 1, 4, 4));
        scorePanel.setBackground(new Color(20, 20, 30));
        scorePanel.setBorder(BorderFactory.createEmptyBorder(14, 18, 6, 18));

        scoreLabel = new JLabel("COMBO TOTAL: 0 pts", SwingConstants.CENTER);
        scoreLabel.setFont(new Font("Monospaced", Font.BOLD, 26));
        scoreLabel.setForeground(new Color(255, 220, 50));

        comboLabel = new JLabel("Add a trick to start your combo!", SwingConstants.CENTER);
        comboLabel.setFont(new Font("SansSerif", Font.PLAIN, 13));
        comboLabel.setForeground(new Color(160, 200, 255));

        scorePanel.add(scoreLabel);
        scorePanel.add(comboLabel);
        frame.add(scorePanel, BorderLayout.NORTH);

        // ── Trick Buttons ──────────────────────────────────────────────
        String[][] tricks = {
            {"Ollie",       "100"},
            {"Kickflip",    "250"},
            {"Heelflip",    "250"},
            {"Grind",       "400"},
            {"360 Flip",    "500"},
            {"Nollie",      "150"},
            {"Manual",      "200"},
            {"Varial Flip", "350"},
        };

        JPanel trickPanel = new JPanel(new GridLayout(2, 4, 8, 8));
        trickPanel.setBackground(new Color(20, 20, 30));
        trickPanel.setBorder(BorderFactory.createEmptyBorder(6, 18, 6, 18));

        for (String[] trick : tricks) {
            String name = trick[0];
            int pts = Integer.parseInt(trick[1]);
            JButton btn = styledButton(name + "\n+" + pts + " pts", new Color(40, 80, 160));
            btn.addActionListener(e -> addTrick(name, pts));
            trickPanel.add(btn);
        }
        frame.add(trickPanel, BorderLayout.CENTER);

        // ── Multiplier + Reset ─────────────────────────────────────────
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 8));
        bottomPanel.setBackground(new Color(20, 20, 30));

        multiplierLabel = new JLabel("Multiplier: 1x", SwingConstants.CENTER);
        multiplierLabel.setFont(new Font("Monospaced", Font.BOLD, 14));
        multiplierLabel.setForeground(new Color(120, 255, 160));

        JButton btn1x = multButton("1x", 1);
        JButton btn2x = multButton("2x", 2);
        JButton btn3x = multButton("3x", 3);

        JButton resetBtn = styledButton("RESET", new Color(180, 40, 40));
        resetBtn.addActionListener(e -> {
            total = 0;
            multiplier = 1;
            multiplierLabel.setText("Multiplier: 1x");
            scoreLabel.setText("COMBO TOTAL: 0 pts");
            comboLabel.setText("Add a trick to start your combo!");
        });

        bottomPanel.add(multiplierLabel);
        bottomPanel.add(btn1x);
        bottomPanel.add(btn2x);
        bottomPanel.add(btn3x);
        bottomPanel.add(Box.createHorizontalStrut(20));
        bottomPanel.add(resetBtn);
        frame.add(bottomPanel, BorderLayout.SOUTH);

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    static void addTrick(String name, int pts) {
        int earned = pts * multiplier;
        total += earned;
        scoreLabel.setText("COMBO TOTAL: " + total + " pts");
        comboLabel.setText("  " + name + "  +" + earned + " pts" +
                (multiplier > 1 ? "  (" + multiplier + "x combo!)" : ""));
    }

    static JButton styledButton(String text, Color bg) {
        JButton b = new JButton("<html><center>" + text.replace("\n", "<br>") + "</center></html>");
        b.setBackground(bg);
        b.setForeground(Color.WHITE);
        b.setFocusPainted(false);
        b.setBorderPainted(false);
        b.setFont(new Font("SansSerif", Font.BOLD, 12));
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return b;
    }

    static JButton multButton(String label, int mult) {
        JButton b = styledButton(label, new Color(60, 130, 80));
        b.setPreferredSize(new Dimension(52, 32));
        b.addActionListener(e -> {
            multiplier = mult;
            multiplierLabel.setText("Multiplier: " + mult + "x");
        });
        return b;
    }
}
