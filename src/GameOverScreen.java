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
    private boolean onePlayerMode;
    private String difficulty;
    public boolean isFirstHuman;

    public GameOverScreen(int scorePlayer1, int scorePlayer2, String boardSize, App app, boolean onePlayerMode, String difficulty, boolean isFirstHuman) {
        this.boardSize = boardSize;
        this.app = app;
        this.onePlayerMode = onePlayerMode;
        this.difficulty = difficulty;
        this.isFirstHuman = isFirstHuman;

        setLayout(null);
        setBackground(Color.BLACK);

        JPanel contentPanel = new JPanel(new GridBagLayout());
        contentPanel.setOpaque(false);
        contentPanel.setBounds(0, 0, app.screen_width, app.screen_height);
        this.add(contentPanel);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.anchor = GridBagConstraints.CENTER;

        if (scorePlayer1 > scorePlayer2) {
            SoundManager.playSound("res/sounds/player1_win.wav");
            ketqua = "Player 1 win";
        } else if (scorePlayer1 < scorePlayer2) {
            SoundManager.playSound("res/sounds/bot_win.wav");
            ketqua = "Player 2 win";
        } else {
            ketqua = "Peace!";
        }

        // Game Over Label
        JLabel gameOverLabel = new JLabel("END GAMEGAME");
        gameOverLabel.setFont(new Font("Arial", Font.BOLD, 48));
        gameOverLabel.setForeground(Color.WHITE);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(40, 0, 20, 0);
        contentPanel.add(gameOverLabel, gbc);

        // Result Label
        JLabel resultLabel = new JLabel(ketqua);
        resultLabel.setFont(new Font("Arial", Font.BOLD, 28));
        resultLabel.setForeground(Color.WHITE);
        gbc.gridy = 1;
        gbc.insets = new Insets(0, 0, 30, 0);
        contentPanel.add(resultLabel, gbc);

        // Hiển thị icon và điểm số
        if (scorePlayer1 > scorePlayer2) {
            addWinnerPanel(contentPanel, gbc, 2, true, scorePlayer1, scorePlayer2);
        } else if (scorePlayer1 < scorePlayer2) {
            addWinnerPanel(contentPanel, gbc, 2, false, scorePlayer2, scorePlayer1);
        } else {
            addTiePanel(contentPanel, gbc, 2, scorePlayer1, scorePlayer2);
        }

        // Nút "Chơi lại"
        JPanel buttonPane = new JPanel(new FlowLayout(FlowLayout.CENTER, 50, 0));
        buttonPane.setOpaque(false);

        JButton playAgainIcon = new JButton();
        createButton(playAgainIcon, "res/images/play_again_button.png", 320, 70);
        buttonPane.add(playAgainIcon);

        gbc.gridy = 4;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(40, 0, 20, 0);
        contentPanel.add(buttonPane, gbc);

        // Nút "Menu chính"
        JPanel buttonPanel1 = new JPanel(new FlowLayout(FlowLayout.CENTER, 50, 0));
        buttonPanel1.setOpaque(false);

        JButton mainMenuIcon = new JButton();
        createButton(mainMenuIcon, "res/images/main_menu_button.png", 320, 70);
        buttonPanel1.add(mainMenuIcon);

        gbc.gridy = 5;
        gbc.insets = new Insets(20, 0, 40, 0);
        contentPanel.add(buttonPanel1, gbc);

        // Sự kiện "Chơi lại"
        playAgainIcon.addActionListener(e -> {
            Panel newGamePanel = new Panel(app.screen_width, app.screen_height, app, boardSize, onePlayerMode, difficulty, isFirstHuman);
            app.mainPanel.add(newGamePanel, "Game");
            app.showScreen("Game");
        });

        // Sự kiện "Menu chính"
        mainMenuIcon.addActionListener(e -> app.showScreen("MainMenu"));
    }

    private void addWinnerPanel(JPanel container, GridBagConstraints gbc, int row, boolean isPlayer1, int winnerScore, int loserScore) {
        // Xác định icon cho người chơi 1 và người chơi 2
        String player1IconPath;
        String player2IconPath;
        if (onePlayerMode) {
            player1IconPath = isFirstHuman ? "res/images/person_icon.png" : "res/images/computer_icon.png";
            player2IconPath = !isFirstHuman ? "res/images/person_icon.png" : "res/images/computer_icon.png";
        } else {
            player1IconPath = "res/images/person_icon.png";
            player2IconPath = "res/images/person_icon.png";
        }

        // Icon lớn của người thắng
        JPanel winnerPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 0));
        winnerPanel.setOpaque(false);
        int winnerIconSize = 120;
        String winnerIconPath = isPlayer1 ? player1IconPath : player2IconPath;

        ImageIcon winnerIcon = new ImageIcon(Objects.requireNonNull(getClass().getResource(winnerIconPath)));
        Image resizedWinnerImage = winnerIcon.getImage().getScaledInstance(winnerIconSize, winnerIconSize, Image.SCALE_SMOOTH);
        JLabel winnerIconLabel = new JLabel(new ImageIcon(resizedWinnerImage));
        winnerPanel.add(winnerIconLabel);

        gbc.gridy = row;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(20, 0, 40, 0);
        container.add(winnerPanel, gbc);

        // Panel hiển thị tỉ số
        JPanel scoresPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        scoresPanel.setOpaque(false);
        int iconSize = 60;
        int fontSize = 28;

        // Người chơi 1
        ImageIcon player1Icon = new ImageIcon(Objects.requireNonNull(getClass().getResource(player1IconPath)));
        Image resizedPlayer1Image = player1Icon.getImage().getScaledInstance(iconSize, iconSize, Image.SCALE_SMOOTH);
        JLabel player1IconLabel = new JLabel(new ImageIcon(resizedPlayer1Image));
        scoresPanel.add(player1IconLabel);

        scoresPanel.add(Box.createHorizontalStrut(5));
        JLabel player1Score = new JLabel(String.valueOf(isPlayer1 ? winnerScore : loserScore));
        player1Score.setFont(new Font("Arial", Font.BOLD, fontSize));
        player1Score.setForeground(Color.WHITE);
        scoresPanel.add(player1Score);

        // Dấu cách giữa hai người chơi
        scoresPanel.add(Box.createHorizontalStrut(30));

        // Người chơi 2
        ImageIcon player2Icon = new ImageIcon(Objects.requireNonNull(getClass().getResource(player2IconPath)));
        Image resizedPlayer2Image = player2Icon.getImage().getScaledInstance(iconSize, iconSize, Image.SCALE_SMOOTH);
        JLabel player2IconLabel = new JLabel(new ImageIcon(resizedPlayer2Image));
        scoresPanel.add(player2IconLabel);

        scoresPanel.add(Box.createHorizontalStrut(5));
        JLabel player2Score = new JLabel(String.valueOf(isPlayer1 ? loserScore : winnerScore));
        player2Score.setFont(new Font("Arial", Font.BOLD, fontSize));
        player2Score.setForeground(Color.WHITE);
        scoresPanel.add(player2Score);

        gbc.gridy = row + 1;
        gbc.insets = new Insets(0, 0, 40, 0);
        container.add(scoresPanel, gbc);
    }

    private void addTiePanel(JPanel container, GridBagConstraints gbc, int row, int scorePlayer1, int scorePlayer2) {
        // Xác định icon cho người chơi 1 và người chơi 2
        String player1IconPath;
        String player2IconPath;
        if (onePlayerMode) {
            player1IconPath = isFirstHuman ? "res/images/person_icon.png" : "res/images/computer_icon.png";
            player2IconPath = !isFirstHuman ? "res/images/person_icon.png" : "res/images/computer_icon.png";
        } else {
            player1IconPath = "res/images/person_icon.png";
            player2IconPath = "res/images/person_icon.png";
        }

        // Hiển thị cả hai icon
        JPanel tiePanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 40, 0));
        tiePanel.setOpaque(false);
        int iconSize = 80;

        // Người chơi 1
        ImageIcon player1Icon = new ImageIcon(Objects.requireNonNull(getClass().getResource(player1IconPath)));
        Image resizedPlayer1Image = player1Icon.getImage().getScaledInstance(iconSize, iconSize, Image.SCALE_SMOOTH);
        JLabel player1IconLabel = new JLabel(new ImageIcon(resizedPlayer1Image));
        tiePanel.add(player1IconLabel);

        // Người chơi 2
        ImageIcon player2Icon = new ImageIcon(Objects.requireNonNull(getClass().getResource(player2IconPath)));
        Image resizedPlayer2Image = player2Icon.getImage().getScaledInstance(iconSize, iconSize, Image.SCALE_SMOOTH);
        JLabel player2IconLabel = new JLabel(new ImageIcon(resizedPlayer2Image));
        tiePanel.add(player2IconLabel);

        gbc.gridy = row;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(20, 0, 40, 0);
        container.add(tiePanel, gbc);

        // Hiển thị tỉ số
        JPanel scoresPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        scoresPanel.setOpaque(false);
        int smallIconSize = 60;
        int fontSize = 28;

        // Người chơi 1
        ImageIcon smallPlayer1Icon = new ImageIcon(Objects.requireNonNull(getClass().getResource(player1IconPath)));
        Image resizedSmallPlayer1Image = smallPlayer1Icon.getImage().getScaledInstance(smallIconSize, smallIconSize, Image.SCALE_SMOOTH);
        JLabel smallPlayer1IconLabel = new JLabel(new ImageIcon(resizedSmallPlayer1Image));
        scoresPanel.add(smallPlayer1IconLabel);

        scoresPanel.add(Box.createHorizontalStrut(5));
        JLabel player1Score = new JLabel(String.valueOf(scorePlayer1));
        player1Score.setFont(new Font("Arial", Font.BOLD, fontSize));
        player1Score.setForeground(Color.WHITE);
        scoresPanel.add(player1Score);

        // Dấu cách và dấu gạch ngang
        scoresPanel.add(Box.createHorizontalStrut(20));
        JLabel separator = new JLabel("-");
        separator.setFont(new Font("Arial", Font.BOLD, fontSize));
        separator.setForeground(Color.WHITE);
        scoresPanel.add(separator);
        scoresPanel.add(Box.createHorizontalStrut(20));

        // Người chơi 2
        ImageIcon smallPlayer2Icon = new ImageIcon(Objects.requireNonNull(getClass().getResource(player2IconPath)));
        Image resizedSmallPlayer2Image = smallPlayer2Icon.getImage().getScaledInstance(smallIconSize, smallIconSize, Image.SCALE_SMOOTH);
        JLabel smallPlayer2IconLabel = new JLabel(new ImageIcon(resizedSmallPlayer2Image));
        scoresPanel.add(smallPlayer2IconLabel);

        scoresPanel.add(Box.createHorizontalStrut(5));
        JLabel player2Score = new JLabel(String.valueOf(scorePlayer2));
        player2Score.setFont(new Font("Arial", Font.BOLD, fontSize));
        player2Score.setForeground(Color.WHITE);
        scoresPanel.add(player2Score);

        gbc.gridy = row + 1;
        gbc.insets = new Insets(0, 0, 40, 0);
        container.add(scoresPanel, gbc);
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
                playSound("res/sounds/click.wav");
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
}