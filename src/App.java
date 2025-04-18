import javax.sound.sampled.Clip;
import javax.swing.*;
import java.awt.*;

public class App extends JFrame {
    private CardLayout cardLayout;
    private JPanel mainPanel;
    private final int screen_width = 1000;
    private final int screen_height = 800;
    private SettingsGame settingsPanel;
    private Panel gamePanel;
    public int x,y;
    public App() {
        this.setTitle("Dots and Boxes");
        this.setSize(screen_width, screen_height);
        this.setLocationRelativeTo(null);
        this.setResizable(false);
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);

        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);
        SoundManager.playBackgroundMusic("res/sounds/time_for_adventure.wav");

        MainMenuScreen mainMenu = new MainMenuScreen(this);
        SettingsGame settings = new SettingsGame(this);
        Panel gamePanel = new Panel(screen_width, screen_height, this);
        // Khởi tạo GameOverScreen với điểm số mặc định (sẽ được cập nhật sau)
        GameOverScreen gameOverScreen = new GameOverScreen(0, 0, "Medium", this);

        mainPanel.add(mainMenu, "MainMenu");
        mainPanel.add(settings, "Settings");
        mainPanel.add(gamePanel, "Game");
        mainPanel.add(new SettingsPanel(), "Settingscreen");
        mainPanel.add(gameOverScreen, "GameOverScreen");

        this.add(mainPanel);
        this.setVisible(true);
    }
    public void startGameWithSettings(String boardSize, boolean onePlayerMode, String difficulty) {
        // Create new game panel with the settings
        if (gamePanel != null) {
            remove(gamePanel);
        }
        gamePanel = new Panel(getWidth(), getHeight(), this, boardSize, onePlayerMode, difficulty);
        mainPanel.add(gamePanel,"Game");
        showScreen("Game");
    }
    public void showScreen(String name) {
        cardLayout.show(mainPanel, name);
    }
    public static void main(String[] args) throws Exception {
        System.out.println("Starting App...");
        new App();
        System.out.println("App launched.");
    }
}
