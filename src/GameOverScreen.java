import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class GameOverScreen extends JFrame {
    private String ketqua = "";

    public GameOverScreen(int scorePlayer1, int scorePlayer2) {
        setTitle("Game Over");
        setUndecorated(true);
        setSize(1000, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridBagLayout());

        setBackground(new Color(0, 0, 0, 150));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(20, 10, 20, 10);

        if (scorePlayer1 > scorePlayer2) {
            ketqua = "Người chơi 1 thắng!";
        } else if (scorePlayer1 < scorePlayer2) {
            ketqua = "Người chơi 2 thắng!";
        } else {
            ketqua = "Hoà!";
        }

        JLabel gameOverLabel = new JLabel("GAME OVER");
        gameOverLabel.setFont(new Font("Arial", Font.BOLD, 48));
        gameOverLabel.setForeground(Color.WHITE);

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        add(gameOverLabel, gbc);

        ImageIcon computerIcon = new ImageIcon("res/images/computer_icon.png");
        Image resizedComputerImage = computerIcon.getImage().getScaledInstance(100, 100, Image.SCALE_SMOOTH);
        JLabel computerIconLabel = new JLabel(new ImageIcon(resizedComputerImage));

        gbc.gridy = 1;
        add(computerIconLabel, gbc);

        JLabel resultLabel = new JLabel(ketqua);
        resultLabel.setFont(new Font("Arial", Font.BOLD, 28));
        resultLabel.setForeground(Color.WHITE);

        gbc.gridy = 2;
        add(resultLabel, gbc);

        JPanel scorePanel = new JPanel(new GridBagLayout());
        scorePanel.setOpaque(false);
        GridBagConstraints scoreGbc = new GridBagConstraints();
        scoreGbc.insets = new Insets(10, 10, 10, 10);

        ImageIcon playerIcon = new ImageIcon("res/images/person_icon.png");
        Image resizedPlayerImage = playerIcon.getImage().getScaledInstance(60, 60, Image.SCALE_SMOOTH);
        JLabel playerIconLabel = new JLabel(new ImageIcon(resizedPlayerImage));
        scoreGbc.gridx = 0;
        scoreGbc.gridy = 0;
        scorePanel.add(playerIconLabel, scoreGbc);

        JLabel player1Score = new JLabel(String.valueOf(scorePlayer1));
        player1Score.setFont(new Font("Arial", Font.BOLD, 28));
        player1Score.setForeground(Color.WHITE);
        scoreGbc.gridx = 1;
        scoreGbc.insets = new Insets(10, 5, 10, 10);
        scorePanel.add(player1Score, scoreGbc);

        ImageIcon smallComputerIcon = new ImageIcon("res/images/computer_icon.png");
        Image resizedSmallComputerImage = smallComputerIcon.getImage().getScaledInstance(60, 60, Image.SCALE_SMOOTH);
        JLabel smallComputerIconLabel = new JLabel(new ImageIcon(resizedSmallComputerImage));
        scoreGbc.gridx = 2;
        scorePanel.add(smallComputerIconLabel, scoreGbc);

        JLabel player2Score = new JLabel(String.valueOf(scorePlayer2));
        player2Score.setFont(new Font("Arial", Font.BOLD, 28));
        player2Score.setForeground(Color.WHITE);
        scoreGbc.gridx = 3;
        scoreGbc.insets = new Insets(10, 5, 10, 10);
        scorePanel.add(player2Score, scoreGbc);

        gbc.gridy = 3;
        add(scorePanel, gbc);

        ImageIcon playAgainIcon = new ImageIcon("res/images/play_again_button.png");
        JLabel playAgainButton = new JLabel(new ImageIcon(playAgainIcon.getImage().getScaledInstance(220, 80, Image.SCALE_SMOOTH)));
        addHoverEffect(playAgainButton);

        gbc.gridy = 4;
        gbc.insets = new Insets(20, 0, 10, 0);
        add(playAgainButton, gbc);

        ImageIcon mainMenuIcon = new ImageIcon("res/images/main_menu_button.png");
        JLabel mainMenuButton = new JLabel(new ImageIcon(mainMenuIcon.getImage().getScaledInstance(220, 80, Image.SCALE_SMOOTH)));
        addHoverEffect(mainMenuButton);

        gbc.gridy = 5;
        add(mainMenuButton, gbc);
    }

    private void addHoverEffect(JLabel button) {
        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                button.setLocation(button.getX(), button.getY() - 5);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                button.setLocation(button.getX(), button.getY() + 5);
            }
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            GameOverScreen frame = new GameOverScreen(5, 1);
            frame.setVisible(true);
        });
    }
}