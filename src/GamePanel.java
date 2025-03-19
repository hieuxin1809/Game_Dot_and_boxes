import javax.swing.JPanel;
import java.awt.*;
import java.util.Arrays;
import java.util.ArrayList;

public class GamePanel extends JPanel {
    public GamePanel(String boardSize) {
        this.setBackground(Color.BLACK);
        this.setSize(970, 580);
        this.setLayout(null);

        Square square = new Square(200);
        square.setBounds(15,15,250,250);

        this.add(square);
    }
}
