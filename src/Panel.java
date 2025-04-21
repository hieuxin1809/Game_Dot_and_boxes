import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Panel extends JPanel {
    public static boolean isFirstPlayerTurn = true;
    public static int firstPlayerScore = 0;
    public static int secondPlayerScore = 0;

    private JLabel playerTurnLabel;
    private JLabel firstPlayerScoreLabel;
    private JLabel secondPlayerScoreLabel;
    private App frame;
    public static boolean isAgainstBot = true;
    public boolean firstPlayerHuman = true; // Add flag for who is the first player
    public boolean secondPlayerIsHuman = true; // Add flag for who is the second player

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
    }

    // Updated constructor with firstPlayerHuman parameter
    // Updated constructor with firstPlayerHuman parameter
    public Panel(int width, int height, App frame, String boardSize, boolean onePlayerMode, String difficulty, boolean firstPlayerHuman) {
        this.setBackground(Color.WHITE);
        this.setLayout(null);
        this.frame = frame;
        this.firstPlayerHuman = firstPlayerHuman;

        // In one player mode, if computer is first, second must be human
        if (onePlayerMode && !firstPlayerHuman) {
            secondPlayerIsHuman = true;
        } else if (onePlayerMode) {
            secondPlayerIsHuman = false; // If human is first in 1 player mode, computer is second
        } else {
            secondPlayerIsHuman = true; // In 2 player mode, both are human
        }

        isFirstPlayerTurn = true; // Always start with the first player's turn
        firstPlayerScore = 0;
        secondPlayerScore = 0;

        addComponent(width, height, frame);

        // Create game panel with specified board size
        GamePanel gamePanel = new GamePanel(boardSize, this, onePlayerMode, difficulty, frame);
        gamePanel.setBounds(10, 100, 970, 580);
        this.add(gamePanel);

        // If computer goes first in one player mode, trigger its move
        if (onePlayerMode && !firstPlayerHuman) {
            gamePanel.triggerComputerFirstMove();
        }
    }

    // Original constructor for backward compatibility
    public Panel(int width, int height, App frame, String boardSize, boolean onePlayerMode, String difficulty) {
        this(width, height, frame, boardSize, onePlayerMode, difficulty, true);
    }

    // Original constructor for backward compatibility
    public Panel(int width, int height, App frame) {
        this(width, height, frame, "Small", true, "Easy", true);
    }

    private void addComponent(int width, int height, App frame) {
        JButton backButton = new JButton();
        backButton.addActionListener(e -> frame.showScreen("Settings"));
        backButton.setBounds(20, 20, 56, 56);
        createButton(backButton, "res/images/back_button.png");

        JButton settingButton = new JButton();
        settingButton.setBounds(width - 34 - 56, 20, 56, 56);
        createButton(settingButton, "res/images/setting_button.png");
        settingButton.addActionListener(e -> {
            JDialog settingsDialog = new JDialog(SwingUtilities.getWindowAncestor(this), "Settings", Dialog.ModalityType.MODELESS);
            SettingsPanel panel = new SettingsPanel();
            settingsDialog.setUndecorated(true);
            settingsDialog.setContentPane(panel);
            settingsDialog.pack();
            settingsDialog.setSize(panel.getPreferredSize().width, getHeight());
            settingsDialog.setLocation(getLocationOnScreen().x + getWidth() - panel.getPreferredSize().width, getLocationOnScreen().y);
            settingsDialog.setVisible(true);
        });

        playerTurnLabel = new JLabel();
        playerTurnLabel.setBounds(width / 2 - 100, 32, 200, 56);
        updatePlayerTurnLabel();

        firstPlayerScoreLabel = new JLabel();
        firstPlayerScoreLabel.setBounds(50, height - 48 - 56, 100, 56);

        secondPlayerScoreLabel = new JLabel();
        secondPlayerScoreLabel.setBounds(width - 150, height - 48 - 56, 100, 56);

        updatePlayerScoreLabel();

        this.add(backButton);
        this.add(settingButton);
        this.add(playerTurnLabel);
        this.add(firstPlayerScoreLabel);
        this.add(secondPlayerScoreLabel);
    }

    private void createButton(JButton button, String imageUrl) {
        ImageIcon buttonImageIcon = new ImageIcon(getClass().getResource(imageUrl));
        Image buttonBackImage = buttonImageIcon.getImage().getScaledInstance(56, 56, Image.SCALE_SMOOTH);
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
                SoundManager.playSound("res/sounds/click.wav");
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                button.setLocation(button.getX(), button.getY() - 5);
                button.repaint();
            }
        });
    }

    public void updatePlayerTurnLabel() {
        // Determine correct icon based on whose turn it is and player types
        String imageUrl;
        if (isFirstPlayerTurn) {
            imageUrl = firstPlayerHuman ? "res/images/person_icon.png" : "res/images/computer_icon.png";
        } else {
            imageUrl = secondPlayerIsHuman ? "res/images/person_icon.png" : "res/images/computer_icon.png";
        }

        ImageIcon icon = new ImageIcon(getClass().getResource(imageUrl));
        Image img = icon.getImage().getScaledInstance(48, 48, Image.SCALE_SMOOTH);
        playerTurnLabel.setIcon(new ImageIcon(img));

        playerTurnLabel.setText("Turn");
        playerTurnLabel.setHorizontalTextPosition(JLabel.RIGHT);
        playerTurnLabel.setVerticalTextPosition(JLabel.CENTER);

        playerTurnLabel.setOpaque(true);
        playerTurnLabel.setBackground(Color.WHITE);
        playerTurnLabel.setFont(new Font("Arial", Font.BOLD, 26));

        playerTurnLabel.repaint();
    }


    public static void toggleTurn(Panel panel) {
        isFirstPlayerTurn = !isFirstPlayerTurn;
        panel.updatePlayerTurnLabel();
    }

    public void updatePlayerScoreLabel() {
        // Update first player score label with appropriate icon (person or computer)
        String firstPlayerIconPath = firstPlayerHuman ? "res/images/person_icon_2.png" : "res/images/computer_icon_2.png";
        ImageIcon firstPlayerImageIcon = new ImageIcon(getClass().getResource(firstPlayerIconPath));
        Image firstPlayerImg = firstPlayerImageIcon.getImage().getScaledInstance(48, 48, Image.SCALE_SMOOTH);
        firstPlayerScoreLabel.setIcon(new ImageIcon(firstPlayerImg));
        firstPlayerScoreLabel.setText(String.valueOf(firstPlayerScore));
        firstPlayerScoreLabel.setHorizontalTextPosition(JLabel.RIGHT);
        firstPlayerScoreLabel.setVerticalTextPosition(JLabel.CENTER);

        firstPlayerScoreLabel.setOpaque(true);
        firstPlayerScoreLabel.setBackground(Color.WHITE);
        firstPlayerScoreLabel.setFont(new Font("Arial", Font.BOLD, 26));

        // Update second player score label with appropriate icon (person or computer)
        String secondPlayerIconPath = secondPlayerIsHuman ? "res/images/person_icon_2.png" : "res/images/computer_icon_2.png";
        ImageIcon secondPlayerImageIcon = new ImageIcon(getClass().getResource(secondPlayerIconPath));
        Image secondPlayerImg = secondPlayerImageIcon.getImage().getScaledInstance(48, 48, Image.SCALE_SMOOTH);
        secondPlayerScoreLabel.setIcon(new ImageIcon(secondPlayerImg));
        secondPlayerScoreLabel.setText(String.valueOf(secondPlayerScore));
        secondPlayerScoreLabel.setHorizontalTextPosition(JLabel.RIGHT);
        secondPlayerScoreLabel.setVerticalTextPosition(JLabel.CENTER);

        secondPlayerScoreLabel.setOpaque(true);
        secondPlayerScoreLabel.setBackground(Color.WHITE);
        secondPlayerScoreLabel.setFont(new Font("Arial", Font.BOLD, 26));

        firstPlayerScoreLabel.repaint();
        secondPlayerScoreLabel.repaint();
    }

    // Getter for current turn and player status
    public boolean isCurrentPlayerComputer() {
        return (isFirstPlayerTurn && !firstPlayerHuman) || (!isFirstPlayerTurn && !secondPlayerIsHuman);
    }
}