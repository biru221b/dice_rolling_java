import javax.swing.*;
import java.awt.*;
import java.util.Random;

public class DiceRollingGame extends JFrame {
    private JLabel diceLabel = new JLabel("Click 'Roll' to play!", SwingConstants.CENTER);
    private static final Random random = new Random();

    public DiceRollingGame() {
        setTitle("Dice Game");
        setSize(300, 200);
        setLayout(new BorderLayout());
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JLabel logoLabel = new JLabel(new DiceIcon(), SwingConstants.CENTER);
        add(logoLabel, BorderLayout.NORTH);

        diceLabel.setFont(new Font("Arial", Font.BOLD, 18));
        add(diceLabel, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel();
        JButton rollButton = new JButton("Roll"), exitButton = new JButton("Exit");
        buttonPanel.add(rollButton);
        buttonPanel.add(exitButton);
        add(buttonPanel, BorderLayout.SOUTH);

        rollButton.addActionListener(e -> rollDice());
        exitButton.addActionListener(e -> System.exit(0));
        setLocationRelativeTo(null);
    }

    private void rollDice() {
        int roll = random.nextInt(6) + 1;
        diceLabel.setText(roll == 6 ? "You rolled a 6! Lucky!" : "You rolled a " + roll + "!");
    }

    public static void main(String[] args) {
        new DiceRollingGame().setVisible(true);
    }

    class DiceIcon implements Icon {
        private final int size = 50;

        @Override
        public void paintIcon(Component c, Graphics g, int x, int y) {
            g.setColor(Color.WHITE);
            g.fillRoundRect(x, y, size, size, 10, 10);
            g.setColor(Color.BLACK);
            g.drawRoundRect(x, y, size, size, 10, 10);
            g.fillOval(x + size / 3, y + size / 3, size / 5, size / 5);
        }

        @Override
        public int getIconWidth() {
            return size;
        }

        @Override
        public int getIconHeight() {
            return size;
        }
    }
}
