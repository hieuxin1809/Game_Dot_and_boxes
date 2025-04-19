import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class SettingsGame extends JPanel {
    private final String[] playersOptions = {"1 Player", "2 Players"};
    private final String[] difficultyOptions = {"Easy", "Medium", "Hard"};
    private final String[] boardSizeOptions = { "3 x 2", "5 x 4", "8 x 6", "11 x 9"};
    private int playersIndex = 0, difficultyIndex = 0, boardSizeIndex = 0;
    private JLabel playersLabel, difficultyLabel, boardSizeLabel , player1Label, player2Label;
    private final ImageIcon playerIcon = new ImageIcon(getClass().getResource("res/images/person_icon.png"));
    private final ImageIcon computerIcon = new ImageIcon(getClass().getResource("res/images/computer_icon.png"));
    public SettingsGame(App frame) {
        this.setLayout(null);
        int widthButton = 320 , heightButton = 70;

        JLabel text1 = new JLabel("OPTIONS");
        text1.setFont(new Font("Lisboa Hebrew Ultra Bold", Font.BOLD, 40));
        text1.setBounds(420,25,300,40);
        this.add(text1);

        JButton startButton = new JButton();
        startButton.addActionListener(e -> {
            // Lấy các thiết lập từ màn hình cài đặt
            String boardSize = getBoardSize();
            boolean onePlayerMode = isOnePlayerMode();
            String difficulty = getDifficulty();
            // Khởi tạo trò chơi với các thiết lập đã chọn
            frame.startGameWithSettings(boardSize, onePlayerMode, difficulty);
        });
        createButton(startButton,"res/images/start_button.png",widthButton,heightButton);
        startButton.setBounds(350, 600, widthButton, heightButton);
        this.add(startButton);


        JButton settingButton = new JButton();
        settingButton.setBounds(1000- 34 - 56, 20, 56, 56);
        createButton(settingButton, "res/images/setting_button.png",56, 56);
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
        this.add(settingButton);

        JButton backButton = new JButton();
        backButton.addActionListener(e -> frame.showScreen("MainMenu"));
        backButton.setBounds(20, 20, 56, 56);
        createButton(backButton, "res/images/back.png",56,56);
        this.add(backButton);

        player1Label = new JLabel(new ImageIcon(playerIcon.getImage().getScaledInstance(80, 80, Image.SCALE_SMOOTH)));
        player2Label = new JLabel(new ImageIcon(computerIcon.getImage().getScaledInstance(80, 80, Image.SCALE_SMOOTH)));

        player1Label.setBounds(420, 200, 80, 80);
        player2Label.setBounds(520, 200, 80, 80);

        // Thêm vào giao diện
        this.add(player1Label);
        this.add(player2Label);

        playersLabel = createOptionPanel("Choose Players", playersOptions, 100);
        difficultyLabel = createOptionPanel("Computer Difficulty", difficultyOptions, 280);
        boardSizeLabel = createOptionPanel("Board Size", boardSizeOptions, 430);
    }
    private void createButton(JButton button, String imageUrl,int width , int height) {
        ImageIcon buttonImageIcon = new ImageIcon(getClass().getResource(imageUrl));
        Image buttonBackImage = buttonImageIcon.getImage().getScaledInstance(width, height, Image.SCALE_SMOOTH);
        button.setIcon(new ImageIcon(buttonBackImage));
        button.setBackground(Color.WHITE);
        button.setBorder(BorderFactory.createEmptyBorder());
        button.setContentAreaFilled(false); // tắt sự kiện click đôủ màu nền thành sáng

        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                button.setLocation(button.getX(), button.getY() - 2); // Dịch lên 5px khi hover
                button.repaint(); // Cập nhật giao diện
            }

            @Override
            public void mouseExited(MouseEvent e) {
                button.setLocation(button.getX(), button.getY() + 2); // Trả về vị trí cũ khi rời chuột
                button.repaint();
            }

            @Override
            public void mousePressed(MouseEvent e) {
                button.setLocation(button.getX(), button.getY() + 5); // Dịch xuống 2px khi nhấn
                button.repaint();
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                button.setLocation(button.getX(), button.getY() - 5); // Trả về vị trí cũ khi thả chuột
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
        createButton(leftButton,"res/images/navigation_back_button.png",50,50);
        leftButton.setBounds(300, y + 45, 50, 50);
        this.add(leftButton);

        JButton rightButton = new JButton();
        createButton(rightButton,"res/images/navigation_next_button.png",50,50);
        rightButton.setBounds(650, y + 45, 50, 50);
        this.add(rightButton);

        RoundedLabel optionLabel = new RoundedLabel(options[0], 40,40);
        optionLabel.setFont(new Font("Lisboa Hebrew Ultra Bold", Font.BOLD, 24));
        optionLabel.setBounds(335, y + 40, 330, 60);
        optionLabel.setBackground(Color.WHITE);
        this.add(optionLabel);

        // Xử lý thay đổi giá trị khi nhấn nút
        leftButton.addActionListener(e -> changeOption(optionLabel, options, -1));
        rightButton.addActionListener(e -> changeOption(optionLabel, options, 1));
        return optionLabel;
    }

    private void changeOption(JLabel label, String[] options, int direction) {
        if (label == playersLabel) {
            playersIndex = (playersIndex + direction + options.length) % options.length;
            label.setText(options[playersIndex]);
            // Cập nhật hình ảnh người chơi
            if (playersIndex == 0) { // 1 Player: Player vs Computer
                player1Label.setIcon(getScaledIcon(playerIcon, 80, 80));
                player2Label.setIcon(getScaledIcon(computerIcon, 80, 80));
            } else { // 2 Players: Player vs Player
                player1Label.setIcon(getScaledIcon(playerIcon, 80, 80));
                player2Label.setIcon(getScaledIcon(playerIcon, 80, 80));
            }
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
            case 0: return "Small";     // 5 x 4
            case 1: return "Medium";    // 8 x 6
            case 2: return "Large";     // 10 x 10
            case 3: return "Extra Large";
            default: return "Small";
        }
    }
    public boolean isOnePlayerMode() {
        return playersIndex == 0; // Return true if "1 Player" is selected
    }
    public String getDifficulty() {
        return difficultyOptions[difficultyIndex];
    }
    private ImageIcon getScaledIcon(ImageIcon icon, int width, int height) {
        Image img = icon.getImage().getScaledInstance(width, height, Image.SCALE_SMOOTH);
        return new ImageIcon(img);
    }


}



