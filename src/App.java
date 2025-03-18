import javax.swing.*;

public class App extends JFrame{
    private Panel panel = new Panel();
    
    public App() {
        this.add(panel);
        this.pack();
        this.setTitle("Dots and Boxes");
        this.setSize(1200, 800);
        this.setLocationRelativeTo(null);
        this.setResizable(false);
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setVisible(true);
    }

    public static void main(String[] args) throws Exception {
        new App();
    }
}
