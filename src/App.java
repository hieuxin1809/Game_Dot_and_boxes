import javax.swing.*;

public class App extends JFrame{
    private final int screen_width = 1000;
    private final int screen_height = 800;
    private Panel panel = new Panel(screen_width, screen_height);
    
    public App() {
        this.setTitle("Dots and Boxes");
        this.setSize(screen_width, screen_height);
        this.setLocationRelativeTo(null);
        this.setResizable(false);
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);

        this.add(panel);

        this.setVisible(true);
    }

    public static void main(String[] args) throws Exception {
        new App();
    }
}
