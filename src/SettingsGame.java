import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class SettingsGame extends JPanel {
    private final String[] playersOptions = {"1 Player", "2 Players"};
    private final String[] difficultyOptions = {"Easy", "Medium", "Hard"};
    private final String[] boardSizeOptions = { "3 x 2", "5 x 4", "8 x 6", "11 x 9"};
    private int playersIndex = 0, difficultyIndex = 0, boardSizeIndex = 0;
    private JLabel playersLabel, difficultyLabel, boardSizeLabel, player1Label, player2Label;
    private final ImageIcon playerIcon = new ImageIcon(getClass().getResource("res/images/person_icon.png"));
    private final ImageIcon playerIcon2 = new ImageIcon(getClass().getResource("res/images/PersonIcon2.png"));
    private final ImageIcon computerIcon = new ImageIcon(getClass().getResource("res/images/computer_icon.png"));
    private boolean isFirstPlayerHuman = true; // Track who goes first

    public SettingsGame(App frame) {
        this.setLayout(null);
        int widthButton = 320, heightButton = 70;

        JLabel text1 = new JLabel("OPTIONS");
        text1.setFont(new Font("Lisboa Hebrew Ultra Bold", Font.BOLD, 40));
        text1.setBounds(420, 25, 300, 40);
        this.add(text1);

        JButton startButton = new JButton();
        startButton.addActionListener(e -> {
            // Get settings from the settings screen
            String boardSize = getBoardSize();
            boolean onePlayerMode = isOnePlayerMode();
            String difficulty = getDifficulty();
            // Start the game with the selected settings and turn order
            frame.startGameWithSettings(boardSize, onePlayerMode, difficulty, isFirstPlayerHuman);
        });
        createButton(startButton, "res/images/start_button.png", widthButton, heightButton);
        startButton.setBounds(350, 600, widthButton, heightButton);
        this.add(startButton);

        JButton settingButton = new JButton();
        settingButton.setBounds(1000 - 34 - 56, 20, 56, 56);
        createButton(settingButton, "res/images/setting_button.png", 56, 56);
        settingButton.addActionListener(e -> {
            JDialog settingsDialog = new JDialog(SwingUtilities.getWindowAncestor(this), "Settings", Dialog.ModalityType.MODELESS);
            SettingsPanel panel = new SettingsPanel();
            settingsDialog.setUndecorated(true); // No frame
            settingsDialog.setContentPane(panel);
            settingsDialog.pack();  // Ensure components are properly packaged
            settingsDialog.setSize(panel.getPreferredSize().width, getHeight());  // Set dialog size
            settingsDialog.setLocation(getLocationOnScreen().x + getWidth() - panel.getPreferredSize().width, getLocationOnScreen().y);
            settingsDialog.setVisible(true);
        });
        this.add(settingButton);

        JButton backButton = new JButton();
        backButton.addActionListener(e -> frame.showScreen("MainMenu"));
        backButton.setBounds(20, 20, 56, 56);
        createButton(backButton, "res/images/back.png", 56, 56);
        this.add(backButton);

        // Player icons setup
        player1Label = new JLabel(getScaledIcon(playerIcon, 80, 80));
        player2Label = new JLabel(getScaledIcon(computerIcon, 80, 80));

        // Position the player icons
        player1Label.setBounds(420, 200, 80, 80);
        player2Label.setBounds(520, 200, 80, 80);

        // Make player icons clickable to switch turn order
        player1Label.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                switchPlayerOrder();
            }
        });

        player2Label.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                switchPlayerOrder();
            }
        });

        // Add to the interface
        this.add(player1Label);
        this.add(player2Label);

        playersLabel = createOptionPanel("Choose Players", playersOptions, 100);
        difficultyLabel = createOptionPanel("Computer Difficulty", difficultyOptions, 280);
        boardSizeLabel = createOptionPanel("Board Size", boardSizeOptions, 430);
    }

    // Switch who goes first
    private void switchPlayerOrder() {
        if (playersIndex == 1) { // Chỉ áp dụng khi là 2 người chơi
            isFirstPlayerHuman = !isFirstPlayerHuman;

            // Đổi chỗ 2 label
            Rectangle p1Bounds = player1Label.getBounds();
            Rectangle p2Bounds = player2Label.getBounds();

            player1Label.setBounds(p2Bounds);
            player2Label.setBounds(p1Bounds);

            updatePlayerIcons();
        } else {
            // Giữ nguyên behavior khi là 1 người chơi
            isFirstPlayerHuman = !isFirstPlayerHuman;
            updatePlayerIcons();
        }
    }


    // Update player icons based on current turn order
    private void updatePlayerIcons() {
        if (playersIndex == 0) { // 1 Player mode
            if (isFirstPlayerHuman) {
                player1Label.setIcon(getScaledIcon(playerIcon, 80, 80));
                player2Label.setIcon(getScaledIcon(computerIcon, 80, 80));
            } else {
                player1Label.setIcon(getScaledIcon(computerIcon, 80, 80));
                player2Label.setIcon(getScaledIcon(playerIcon, 80, 80));
            }
        } else { // 2 Players mode
            player1Label.setIcon(getScaledIcon(playerIcon, 80, 80));
            player2Label.setIcon(getScaledIcon(playerIcon2, 80, 80));
        }
    }

    private void createButton(JButton button, String imageUrl, int width, int height) {
        ImageIcon buttonImageIcon = new ImageIcon(getClass().getResource(imageUrl));
        Image buttonBackImage = buttonImageIcon.getImage().getScaledInstance(width, height, Image.SCALE_SMOOTH);
        button.setIcon(new ImageIcon(buttonBackImage));
        button.setBackground(Color.WHITE);
        button.setBorder(BorderFactory.createEmptyBorder());
        button.setContentAreaFilled(false); // turn off background color change on click

        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                button.setLocation(button.getX(), button.getY() - 2); // Move up 2px on hover
                button.repaint(); // Update UI
            }

            @Override
            public void mouseExited(MouseEvent e) {
                button.setLocation(button.getX(), button.getY() + 2); // Return to original position
                button.repaint();
            }

            @Override
            public void mousePressed(MouseEvent e) {
                button.setLocation(button.getX(), button.getY() + 5); // Move down 5px when pressed
                button.repaint();
                SoundManager.playSound("res/sounds/click.wav");

            }

            @Override
            public void mouseReleased(MouseEvent e) {
                button.setLocation(button.getX(), button.getY() - 5); // Return to original position
                button.repaint();
            }
        });
    }

    private JLabel createOptionPanel(String title, String[] options, int y) {
        JLabel titleLabel = new JLabel(title, SwingConstants.CENTER);
        titleLabel.setFont(new Font("Lisboa Hebrew Ultra Bold", Font.BOLD, 26));
        titleLabel.setBounds(350, y, 300, 40);
        this.add(titleLabel);

        JButton leftButton = new JButton();
        createButton(leftButton, "res/images/navigation_back_button.png", 50, 50);
        leftButton.setBounds(300, y + 45, 50, 50);
        this.add(leftButton);

        JButton rightButton = new JButton();
        createButton(rightButton, "res/images/navigation_next_button.png", 50, 50);
        rightButton.setBounds(650, y + 45, 50, 50);
        this.add(rightButton);

        RoundedLabel optionLabel = new RoundedLabel(options[0], 40, 40);
        optionLabel.setFont(new Font("Lisboa Hebrew Ultra Bold", Font.BOLD, 24));
        optionLabel.setBounds(335, y + 40, 330, 60);
        optionLabel.setBackground(Color.WHITE);
        this.add(optionLabel);

        // Handle option changes when button is pressed
        leftButton.addActionListener(e -> changeOption(optionLabel, options, -1));
        rightButton.addActionListener(e -> changeOption(optionLabel, options, 1));
        return optionLabel;
    }

    private void changeOption(JLabel label, String[] options, int direction) {
        if (label == playersLabel) {
            playersIndex = (playersIndex + direction + options.length) % options.length;
            label.setText(options[playersIndex]);
            // Update player icons
            updatePlayerIcons();
        } else if (label == difficultyLabel) {
            difficultyIndex = (difficultyIndex + direction + options.length) % options.length;
            label.setText(options[difficultyIndex]);
        } else if (label == boardSizeLabel) {
            boardSizeIndex = (boardSizeIndex + direction + options.length) % options.length;
            label.setText(options[boardSizeIndex]);
        }
    }

    public String getBoardSize() {
        switch (boardSizeIndex) {
            case 0: return "Small";     // 3 x 2
            case 1: return "Medium";    // 5 x 4
            case 2: return "Large";     // 8 x 6
            case 3: return "Extra Large"; // 11 x 9
            default: return "Small";
        }
    }

    public boolean isOnePlayerMode() {
        return playersIndex == 0; // Return true if "1 Player" is selected
    }

    public String getDifficulty() {
        return difficultyOptions[difficultyIndex];
    }

    // Get who goes first
    public boolean isFirstPlayerHuman() {
        return isFirstPlayerHuman;
    }

    private ImageIcon getScaledIcon(ImageIcon icon, int width, int height) {
        Image img = icon.getImage().getScaledInstance(width, height, Image.SCALE_SMOOTH);
        return new ImageIcon(img);
    }

}