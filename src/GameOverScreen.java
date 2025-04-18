import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.Objects;

public class GameOverScreen extends JPanel {
    private String ketqua = "";
    private String boardSize;
    private App app;

    public GameOverScreen(int scorePlayer1, int scorePlayer2, String boardSize, App app) {
        this.boardSize = boardSize;
        this.app = app;

        setLayout(null); // Tự do định vị
        setBackground(Color.BLACK);

        // Panel nội dung chính với GridBagLayout
        JPanel contentPanel = new JPanel(new GridBagLayout());
        contentPanel.setOpaque(false);
        contentPanel.setBounds(0, 0, app.screen_width, app.screen_height);
        this.add(contentPanel);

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
        contentPanel.add(gameOverLabel, gbc);

        // Result Label
        JLabel resultLabel = new JLabel(ketqua);
        resultLabel.setFont(new Font("Arial", Font.BOLD, 28));
        resultLabel.setForeground(Color.WHITE);
        gbc.gridy = 1;
        gbc.insets = new Insets(0, 0, 50, 0);
        contentPanel.add(resultLabel, gbc);

        if (scorePlayer1 > scorePlayer2) {
            addPlayerPanel(contentPanel, gbc, 2, true, scorePlayer1, true);
            addPlayerPanel(contentPanel, gbc, 3, false, scorePlayer2, false);
        } else if (scorePlayer1 < scorePlayer2) {
            addPlayerPanel(contentPanel, gbc, 2, false, scorePlayer2, true);
            addPlayerPanel(contentPanel, gbc, 3, true, scorePlayer1, false);
        } else {
            addTiePlayerPanel(contentPanel, gbc, 2, scorePlayer1, scorePlayer2);
        }

        // Nút "Chơi lại"
        JPanel buttonPane = new JPanel(new FlowLayout(FlowLayout.CENTER, 50, 0));
        buttonPane.setOpaque(false);

        JButton playAgainIcon = new JButton();
        createButton(playAgainIcon, "res/images/play_again_button.png", 320, 70);
        buttonPane.add(playAgainIcon);

        gbc.gridy = 4;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(20, 0, 0, 0);
        contentPanel.add(buttonPane, gbc);

        // Nút "Menu chính"
        JPanel buttonPanel1 = new JPanel(new FlowLayout(FlowLayout.CENTER, 50, 0));
        buttonPanel1.setOpaque(false);

        JButton mainMenuIcon = new JButton();
        createButton(mainMenuIcon, "res/images/main_menu_button.png", 320, 70);
        buttonPanel1.add(mainMenuIcon);

        gbc.gridy = 5;
        contentPanel.add(buttonPanel1, gbc);

        // Nút cài đặt (góc trên bên phải)
        JButton settingButton = new JButton();
        createButton(settingButton, "res/images/setting_button.png", 56, 56);
        settingButton.setBounds(app.screen_width - 76, 20, 56, 56); // 20 là khoảng cách mép phải
        this.add(settingButton);

        // Sự kiện "Chơi lại"
        playAgainIcon.addActionListener(e -> {
            Panel newGamePanel = new Panel(app.screen_width, app.screen_height, app);
            app.mainPanel.add(newGamePanel, "Game");
            app.showScreen("Game");
        });

        // Sự kiện "Menu chính"
        mainMenuIcon.addActionListener(e -> app.showScreen("MainMenu"));

        // Sự kiện "Cài đặt"
        settingButton.addActionListener(e -> {
            JDialog settingsDialog = new JDialog(SwingUtilities.getWindowAncestor(this), "Settings", Dialog.ModalityType.MODELESS);
            SettingsPanel settingsPanel = new SettingsPanel();
            settingsDialog.setUndecorated(true);
            settingsDialog.setContentPane(settingsPanel);
            settingsDialog.pack();
            settingsDialog.setSize(settingsPanel.getPreferredSize().width, app.screen_height);
            settingsDialog.setLocation(getLocationOnScreen().x + app.screen_width - settingsPanel.getPreferredSize().width, getLocationOnScreen().y);
            settingsDialog.setVisible(true);
        });
    }

    private void addPlayerPanel(JPanel container, GridBagConstraints gbc, int row, boolean isPlayer1, int score, boolean isWinner) {
        JPanel player = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 0));
        player.setOpaque(false);
        int iconSize = isWinner ? 80 : 60;
        int fontSize = isWinner ? 36 : 28;
        String iconPath = isPlayer1 ? "res/images/person_icon.png" : "res/images/computer_icon.png";

        ImageIcon playerIcon = new ImageIcon(Objects.requireNonNull(getClass().getResource(iconPath)));
        Image resizedPlayerImage = playerIcon.getImage().getScaledInstance(iconSize, iconSize, Image.SCALE_SMOOTH);
        JLabel playerIconLabel = new JLabel(new ImageIcon(resizedPlayerImage));
        player.add(playerIconLabel);

        JLabel playerScore = new JLabel(String.valueOf(score));
        playerScore.setFont(new Font("Arial", Font.BOLD, fontSize));
        playerScore.setForeground(Color.WHITE);
        player.add(playerScore);

        gbc.gridy = row;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(20, 0, 20, 0);
        container.add(player, gbc);
    }

    private void addTiePlayerPanel(JPanel container, GridBagConstraints gbc, int row, int scorePlayer1, int scorePlayer2) {
        JPanel player = new JPanel(new FlowLayout(FlowLayout.CENTER, 40, 0));
        player.setOpaque(false);
        int iconSize = 60;
        int fontSize = 28;

        ImageIcon player1Icon = new ImageIcon(Objects.requireNonNull(getClass().getResource("res/images/person_icon.png")));
        Image resizedPlayer1Image = player1Icon.getImage().getScaledInstance(iconSize, iconSize, Image.SCALE_SMOOTH);
        JLabel player1IconLabel = new JLabel(new ImageIcon(resizedPlayer1Image));
        player.add(player1IconLabel);

        JLabel player1Score = new JLabel(String.valueOf(scorePlayer1));
        player1Score.setFont(new Font("Arial", Font.BOLD, fontSize));
        player1Score.setForeground(Color.WHITE);
        player.add(player1Score);

        ImageIcon player2Icon = new ImageIcon(Objects.requireNonNull(getClass().getResource("res/images/computer_icon.png")));
        Image resizedPlayer2Image = player2Icon.getImage().getScaledInstance(iconSize, iconSize, Image.SCALE_SMOOTH);
        JLabel player2IconLabel = new JLabel(new ImageIcon(resizedPlayer2Image));
        player.add(player2IconLabel);

        JLabel player2Score = new JLabel(String.valueOf(scorePlayer2));
        player2Score.setFont(new Font("Arial", Font.BOLD, fontSize));
        player2Score.setForeground(Color.WHITE);
        player.add(player2Score);

        gbc.gridy = row;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(20, 0, 20, 0);
        container.add(player, gbc);
    }

    private void createButton(JButton button, String imageUrl, int width, int height) {
        ImageIcon buttonImageIcon = new ImageIcon(Objects.requireNonNull(getClass().getResource(imageUrl)));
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