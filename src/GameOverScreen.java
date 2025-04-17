import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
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
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.anchor = GridBagConstraints.CENTER;

        if (scorePlayer1 > scorePlayer2) {
            ketqua = "Người chơi 1 thắng!";
        } else if (scorePlayer1 < scorePlayer2) {
            ketqua = "Người chơi 2 thắng!";
        } else {
            ketqua = "Hoà!";
        }

        // Game Over Label
        JLabel gameOverLabel = new JLabel("KẾT THÚC");
        gameOverLabel.setFont(new Font("Arial", Font.BOLD, 48));
        gameOverLabel.setForeground(Color.WHITE);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(50, 0, 30, 0);
        this.add(gameOverLabel, gbc);

        // Result Label
        JLabel resultLabel = new JLabel(ketqua);
        resultLabel.setFont(new Font("Arial", Font.BOLD, 28));
        resultLabel.setForeground(Color.WHITE);
        gbc.gridy = 1;
        gbc.insets = new Insets(0, 0, 50, 0);
        this.add(resultLabel, gbc);
        // Button Panel
        JPanel player = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 0));
        player.setOpaque(false);
        
        ImageIcon playerIcon = new ImageIcon(getClass().getResource("res/images/person_icon.png"));
        Image resizedPlayerImage = playerIcon.getImage().getScaledInstance(60, 60, Image.SCALE_SMOOTH);
        JLabel playerIconLabel = new JLabel(new ImageIcon(resizedPlayerImage));
        player.add(playerIconLabel);

        JLabel player1Score = new JLabel(String.valueOf(scorePlayer1));
        player1Score.setFont(new Font("Arial", Font.BOLD, 28));
        player1Score.setForeground(Color.WHITE);
        player.add(player1Score);

        // Player 2 Row
        ImageIcon smallComputerIcon = new ImageIcon(getClass().getResource("res/images/computer_icon.png"));
        Image resizedSmallComputerImage = smallComputerIcon.getImage().getScaledInstance(60, 60, Image.SCALE_SMOOTH);
        JLabel smallComputerIconLabel = new JLabel(new ImageIcon(resizedSmallComputerImage));
        player.add(smallComputerIconLabel);

        JLabel player2Score = new JLabel(String.valueOf(scorePlayer2));
        player2Score.setFont(new Font("Arial", Font.BOLD, 28));
        player2Score.setForeground(Color.WHITE);
        player.add(player2Score);

        gbc.gridy = 3;
        this.add(player, gbc);

        // Button Panel
        JPanel buttonPane = new JPanel(new FlowLayout(FlowLayout.CENTER, 50, 0));
        buttonPane.setOpaque(false);
        
        JButton playAgainIcon = new JButton();
        createButton(playAgainIcon, "res/images/play_again_button.png", 220, 80);
        buttonPane.add(playAgainIcon);

        gbc.gridy = 4;
        gbc.insets = new Insets(20, 0, 0, 0);
        this.add(buttonPane, gbc);

        JPanel buttonPanel1 = new JPanel(new FlowLayout(FlowLayout.CENTER, 50, 0));
        buttonPanel1.setOpaque(false);

        JButton mainMenuIcon = new JButton();
        createButton(mainMenuIcon, "res/images/main_menu_button.png", 220, 80);
        buttonPanel1.add(mainMenuIcon);

        gbc.gridy = 5;
        gbc.insets = new Insets(20, 0, 0, 0);
        this.add(buttonPanel1, gbc);

        // Setting Button (top right corner)
        JButton settingButton = new JButton();
        createButton(settingButton, "res/images/setting_button.png", 56, 56);
        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.NORTHEAST;
        gbc.insets = new Insets(-120, 0, 0, -320);
        gbc.gridwidth = 1;
        this.add(settingButton, gbc);

        settingButton.addActionListener(e -> {
            JDialog settingsDialog = new JDialog(SwingUtilities.getWindowAncestor(this), "Settings", Dialog.ModalityType.MODELESS);
            SettingsPanel panel = new SettingsPanel();
            settingsDialog.setUndecorated(true); // Không viền
            settingsDialog.setContentPane(panel);
            settingsDialog.pack();  // Đảm bảo các component bên trong JDialog được đóng gói lại đúng
            settingsDialog.setSize(panel.getPreferredSize().width, getHeight());  // Đặt kích thước của JDialog
            settingsDialog.setLocation(getLocationOnScreen().x + getWidth() - panel.getPreferredSize().width, getLocationOnScreen().y);
            settingsDialog.setVisible(true);
        });
        
        
    }

    private void createButton(JButton button, String imageUrl, int width, int height) {
        ImageIcon buttonImageIcon = new ImageIcon(getClass().getResource(imageUrl));
        Image buttonBackImage = buttonImageIcon.getImage().getScaledInstance(width, height, Image.SCALE_SMOOTH);
        button.setIcon(new ImageIcon(buttonBackImage));
        button.setBackground(Color.WHITE);
        button.setBorder(BorderFactory.createEmptyBorder());
        button.setContentAreaFilled(false);

        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                button.setLocation(button.getX(), button.getY() - 2);
                button.repaint();
            }

            @Override
            public void mouseExited(MouseEvent e) {
                button.setLocation(button.getX(), button.getY() + 2);
                button.repaint();
            }

            @Override
            public void mousePressed(MouseEvent e) {
                button.setLocation(button.getX(), button.getY() + 5);
                button.repaint();
                playSound("res/sounds/coin.wav");
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                button.setLocation(button.getX(), button.getY() - 5);
                button.repaint();
            }
        });
    }
    private void playSound(String soundPath) {
        try {
            AudioInputStream audioInputStream = AudioSystem.getAudioInputStream(getClass().getResource(soundPath));
            Clip clip = AudioSystem.getClip();
            clip.open(audioInputStream);
            clip.start();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            GameOverScreen frame = new GameOverScreen(5, 1);
            frame.setVisible(true);
        });
    }
}