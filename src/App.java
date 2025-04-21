import javax.swing.*;
import java.awt.*;

public class App extends JFrame {
    final private CardLayout cardLayout;
    public JPanel mainPanel;
    public final int screen_width = 1000;
    public final int screen_height = 800;
    public Panel gamePanel;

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
        // Initialize GameOverScreen with default scores (will be updated later)
        GameOverScreen gameOverScreen = new GameOverScreen(0, 0, "Medium", this, true, "Easy",gamePanel.firstPlayerHuman);

        mainPanel.add(mainMenu, "MainMenu");
        mainPanel.add(settings, "Settings");
        mainPanel.add(gamePanel, "Game");
        mainPanel.add(new SettingsPanel(), "Settingscreen");
        mainPanel.add(gameOverScreen, "GameOverScreen");

        this.add(mainPanel);
        this.setVisible(true);
    }

    // Updated method with firstPlayerHuman parameter
    // Updated method with firstPlayerHuman parameter
    public void startGameWithSettings(String boardSize, boolean onePlayerMode, String difficulty, boolean firstPlayerHuman) {
        // Create new game panel with the settings
        if (gamePanel != null) {
            remove(gamePanel);
        }
        gamePanel = new Panel(getWidth(), getHeight(), this, boardSize, onePlayerMode, difficulty, firstPlayerHuman);
        mainPanel.add(gamePanel, "Game");
        showScreen("Game");
    }


    // Original method for backward compatibility
    public void startGameWithSettings(String boardSize, boolean onePlayerMode, String difficulty) {
        startGameWithSettings(boardSize, onePlayerMode, difficulty, true);
    }

    public void showScreen(String name) {
        cardLayout.show(mainPanel, name);
    }

    public static void main(String[] args) {
        System.out.println("Starting App...");
        new App();
        System.out.println("App launched.");
    }
}