import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.swing.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.*;

public class SettingsPanel extends JPanel {

    public SettingsPanel() {
        setLayout(new BorderLayout());    
        // === Top bar with title and close button ===
        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setBackground(new Color(240, 240, 240));
        topBar.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 10));
    
        JLabel title = new JLabel("Settings");
        title.setFont(new Font("Arial", Font.BOLD, 22));
        topBar.add(title, BorderLayout.WEST);
    
        // Tạo panel cố định cho nút "close"
        JPanel closeButtonPanel = new JPanel();
        closeButtonPanel.setLayout(new BorderLayout());
        closeButtonPanel.setBackground(new Color(240, 240, 240));  // Cùng nền với topBar
        closeButtonPanel.setPreferredSize(new Dimension(100, 60)); // Kích thước cố định cho panel chứa nút close
        closeButtonPanel.setMaximumSize(new Dimension(100, 60));
    
        // Tạo nút close
        JButton closeBtn = new JButton();
        createButton(closeBtn, "res/images/icon_exit.png", 50, 50);
        closeBtn.setFocusPainted(false);
        closeBtn.setContentAreaFilled(false);
        closeBtn.setBorderPainted(false);
        closeBtn.addActionListener(e -> {
            Window window = SwingUtilities.getWindowAncestor(SettingsPanel.this);
            if (window instanceof JDialog) {
                ((JDialog) window).dispose();
            }
        });
    
        // Thêm nút close vào panel
        closeButtonPanel.add(closeBtn, BorderLayout.CENTER);  // Căn giữa nút close trong panel
    
        // Thêm panel close vào topBar
        topBar.add(closeButtonPanel, BorderLayout.EAST);
    
        add(topBar, BorderLayout.NORTH);
    
        // === Center content with options ===
        JPanel content = new JPanel();
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.setBackground(new Color(30, 30, 30));
        content.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
    
        content.add(createToggleOption("Sound Effects"));
        content.add(Box.createRigidArea(new Dimension(0, 15)));
        // content.add(createToggleOption("High Quality"));
        // content.add(Box.createRigidArea(new Dimension(0, 20)));
    
        add(content, BorderLayout.CENTER);
    
        setPreferredSize(new Dimension(320, 0));
    }
    
    

    private void createButton(JButton button, String imageUrl, int width, int height) {
        ImageIcon buttonImageIcon = new ImageIcon(getClass().getResource(imageUrl));
        Image buttonBackImage = buttonImageIcon.getImage().getScaledInstance(width, height, Image.SCALE_SMOOTH);
        button.setIcon(new ImageIcon(buttonBackImage));
        button.setBackground(Color.WHITE);
        button.setBorder(BorderFactory.createEmptyBorder());
        button.setContentAreaFilled(false); // Tắt sự kiện click để giữ hình ảnh nền
    
        // Thêm MouseListener để thay đổi kích thước khi di chuột
        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                // Phóng to icon của nút khi di chuột vào
                Image newImage = buttonImageIcon.getImage().getScaledInstance(width + 5, height + 5, Image.SCALE_SMOOTH);
                button.setIcon(new ImageIcon(newImage));  // Cập nhật icon
                button.repaint();  // Cập nhật giao diện
            }
    
            @Override
            public void mouseExited(MouseEvent e) {
                // Trả lại kích thước icon ban đầu khi chuột rời khỏi
                Image newImage = buttonImageIcon.getImage().getScaledInstance(width, height, Image.SCALE_SMOOTH);
                button.setIcon(new ImageIcon(newImage));  // Cập nhật icon
                button.repaint();  // Cập nhật giao diện
            }
    
            @Override
            public void mousePressed(MouseEvent e) {
                // Dịch nút xuống khi nhấn chuột (thay đổi vị trí không cần thiết)
                button.setIcon(new ImageIcon(buttonImageIcon.getImage().getScaledInstance(width + 20, height + 20, Image.SCALE_SMOOTH)));
                button.repaint();  // Cập nhật giao diện
                SoundManager.playSound("res/sounds/click.wav");
            }
    
            @Override
            public void mouseReleased(MouseEvent e) {
                // Trả lại icon về kích thước ban đầu khi thả chuột
                button.setIcon(new ImageIcon(buttonImageIcon.getImage().getScaledInstance(width, height, Image.SCALE_SMOOTH)));
                button.repaint();  // Cập nhật giao diện
            }
        });
    }
    
    private JPanel createToggleOption(String labelText) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(50, 50, 50));
        panel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 50));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
    
        JLabel label = new JLabel(labelText);
        label.setForeground(Color.WHITE);
        label.setFont(new Font("Arial", Font.BOLD, 14));
    
        JToggleButton toggle = new JToggleButton(SoundManager.soundEnabled ? "ON" : "OFF");
        toggle.setSelected(SoundManager.soundEnabled);
        toggle.setFocusPainted(false);
        toggle.setBackground(new Color(0, 200, 150));
        toggle.setForeground(Color.WHITE);
        toggle.setFont(new Font("Arial", Font.BOLD, 12));
    
        toggle.addActionListener(e -> {
            if (toggle.isSelected()) {
                SoundManager.soundEnabled = true;
                toggle.setText("ON");
                SoundManager.playBackgroundMusic("/res/sounds/time_for_adventure.wav");
            } else {
                SoundManager.soundEnabled = false;
                toggle.setText("OFF");
                SoundManager.stopBackgroundMusic();
            }
        });
    
        panel.add(label, BorderLayout.WEST);
        panel.add(toggle, BorderLayout.EAST);
    
        return panel;
    }
    
    
}
