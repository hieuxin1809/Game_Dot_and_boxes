import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.Objects;

public class MainMenuScreen extends JPanel {
    public MainMenuScreen(App frame){
        this.setLayout(null);
        int widthButton = 320 , heightButton = 70;

        JLabel imageLabel = new JLabel();
        ImageIcon icon = new ImageIcon(Objects.requireNonNull(getClass().getResource("res/images/game_title.png")));
        Image image = icon.getImage().getScaledInstance(450,400,Image.SCALE_SMOOTH);
        imageLabel.setIcon(new ImageIcon(image));
        imageLabel.setBounds(280,40,450,400);
        this.add(imageLabel);

        JButton playButton = new JButton();
        playButton.addActionListener(e -> frame.showScreen("Settings"));
        createButton(playButton,"res/images/play_game_button.png",widthButton,heightButton);
        playButton.setBounds(350, 460, widthButton, heightButton);
        this.add(playButton);

        JButton exitButton = new JButton();
        exitButton.addActionListener(e -> System.exit(0));
        createButton(exitButton,"res/images/exit_button.png",widthButton,heightButton);
        exitButton.setBounds(350, 550, widthButton, heightButton);
        this.add(exitButton);

        JButton settingButton = new JButton();
        settingButton.setBounds(1000 - 34 - 56, 20, 56, 56);
        createButton(settingButton, "res/images/setting_button.png",56,56);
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
    }
    private void createButton(JButton button, String imageUrl,int width , int height) {
        ImageIcon buttonImageIcon = new ImageIcon(Objects.requireNonNull(getClass().getResource(imageUrl)));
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
                SoundManager.playSound("res/sounds/click.wav");
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                button.setLocation(button.getX(), button.getY() - 5); // Trả về vị trí cũ khi thả chuột
                button.repaint();
            }
        });
    }
}
