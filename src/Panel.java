import javax.swing.*;

import java.awt.*;
import java.awt.event.*;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;

public class Panel extends JPanel {
    private boolean isFirstPlayerTurn = true;

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
    }

    public Panel(int width, int height) {
        this.setBackground(Color.WHITE);
        this.setLayout(null);

        JButton backButton = new JButton();
        backButton.setBounds(20, 20, 56, 56);
        createButton(backButton, "res/images/back_button.png");

        JButton settingButton = new JButton();
        settingButton.setBounds(width - 34 - 56, 20, 56, 56);
        createButton(settingButton, "res/images/setting_button.png");

        JLabel playerTurnLabel = new JLabel();
        playerTurnLabel.setBounds(width / 2 - 100, 32, 200, 56);
        String imageUrl = isFirstPlayerTurn ? "res/images/person_icon.png" : "res/images/computer_icon.png";
        createLabel(playerTurnLabel, imageUrl, "Turn");

        JLabel firstPlayerScore = new JLabel();
        firstPlayerScore.setBounds(50, height - 48 - 56, 100, 56);
        createLabel(firstPlayerScore, "res/images/person_icon_2.png", "0");

        JLabel secondPlayerScore = new JLabel();
        secondPlayerScore.setBounds(width - 150, height - 48 - 56, 100, 56);
        createLabel(secondPlayerScore, "res/images/computer_icon_2.png", "0");

        JPanel gameFrame = new JPanel();
        gameFrame.setBackground(Color.BLACK);
        gameFrame.setBounds(10, 100, 970, 580);
        gameFrame.setLayout(null);
        createGameFrame("Small", gameFrame);

        this.add(backButton);
        this.add(settingButton);

        this.add(playerTurnLabel);
        this.add(firstPlayerScore);
        this.add(secondPlayerScore);

        this.add(gameFrame);
    }

    private void createGameFrame(String boardSize, JPanel gameFrame) {
        ArrayList<ArrayList<Integer>> boardSizes = new ArrayList<>();
        boardSizes.add(new ArrayList<>(Arrays.asList(3, 2))); // Small
        boardSizes.add(new ArrayList<>(Arrays.asList(5, 4))); // Medium
        boardSizes.add(new ArrayList<>(Arrays.asList(8, 6))); // Large
        boardSizes.add(new ArrayList<>(Arrays.asList(11, 9))); // Extra Large

        JPanel gamePanel = new JPanel();

        int rows = 0, cols = 0, sizeOfOneEle = 50; // Kích thước mặc định
        switch (boardSize) {
            case "Small":        
                gamePanel.setBounds(110,40,750,500);
                gamePanel.setBackground(Color.WHITE);
    
                gameFrame.add(gamePanel);

                cols = boardSizes.get(0).get(0);
                rows = boardSizes.get(0).get(1);
                sizeOfOneEle = 250;
                break;
            case "Medium":
                cols = boardSizes.get(1).get(0);
                rows = boardSizes.get(1).get(1);
                break;
            case "Large":
                cols = boardSizes.get(2).get(0);
                rows = boardSizes.get(2).get(1);
                break;
            case "Extra Large":
                cols = boardSizes.get(3).get(0);
                rows = boardSizes.get(3).get(1);
                break;
        }

        // // Xóa tất cả nội dung cũ của gamePanel
        gamePanel.removeAll();
        gamePanel.setLayout(new GridLayout(rows, cols, 0, 0)); // GridLayout cho bảng
        
        // // Thêm các ô vuông vào bảng
        for (int i = 0; i < rows * cols; i++) {
            JPanel cell = new JPanel();
            cell.setPreferredSize(new Dimension(sizeOfOneEle, sizeOfOneEle));
            cell.setBorder(BorderFactory.createLineBorder(Color.BLACK));
            cell.setBackground(Color.LIGHT_GRAY);
            gamePanel.add(cell);
        }

        gamePanel.revalidate();
        gamePanel.repaint();

        gameFrame.revalidate();
        gameFrame.repaint();
    }

    private void createLabel(JLabel label, String imageUrl, String content) {
        ImageIcon labelImageIcon = new ImageIcon(getClass().getResource(imageUrl));
        File file = new File(imageUrl);
        if (!file.exists()) {
            System.out.println("Ảnh không tồn tại!");
        }
        Image img = labelImageIcon.getImage().getScaledInstance(48, 48, Image.SCALE_SMOOTH);
        label.setIcon(new ImageIcon(img));
        label.setText(content);
        label.setHorizontalTextPosition(JLabel.RIGHT);
        label.setVerticalTextPosition(JLabel.CENTER);

        label.setOpaque(true);
        label.setBackground(Color.WHITE);
        label.setFont(new Font("Arial", Font.BOLD, 26));
    }

    private void createButton(JButton button, String imageUrl) {
        ImageIcon buttonImageIcon = new ImageIcon(getClass().getResource(imageUrl));
        Image buttonBackImage = buttonImageIcon.getImage().getScaledInstance(56, 56, Image.SCALE_SMOOTH);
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

        // button.addActionListener(e -> {

        // });
    }
}
