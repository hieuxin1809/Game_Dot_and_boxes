import javax.swing.JPanel;
import java.awt.*;

public class GamePanel extends JPanel {
    private int m,n; //cot x hang (mxn)
    private int sizeOfOneEle;
    private int default_dx;
    private int default_dy;
    Panel panel;

    public static boolean[][] isSelectedHorizonalLine;
    public static boolean[][] isSelectedVerticalLine;

    private boolean[][] isSquareActived;
    private boolean[][] isFirstPlayerScore;

    private int colOfJustActivatedSquare;
    private int rowOfJustActivatedSquare;

    public GamePanel(String boardSize, Panel panel) {
        this.panel = panel;
        this.setBackground(Color.WHITE);
        this.setSize(970, 580);
        this.setLayout(null);

        loadData("Small");
        generateGameBoard(panel);

    }

    private void generateGameBoard(Panel panel) {
        for(int i = 0; i < 2*n+1; i++) {
            int x = i/2;
            if(i % 2 == 0) {
                for (int j = 0; j < m; j++) {
                    Line line = new Line(default_dx+sizeOfOneEle*j+15, default_dy + x * sizeOfOneEle, sizeOfOneEle-20, 10, this, x, j, true);
                    this.add(line);
                }
            } else {
                for (int j = 0; j <= m; j++) {
                    Line line = new Line(default_dx+sizeOfOneEle*j, default_dy + x * sizeOfOneEle+15, 10, sizeOfOneEle-20, this, x, j, false);
                    this.add(line);
                }
            }
        }
        for(int i = 0; i <= n; i++) {
            for(int j = 0; j <= m; j++) {
                this.add(new Dot(default_dx + j * sizeOfOneEle - 5, default_dy + i * sizeOfOneEle - 5,20,20));
            }
        }

        this.revalidate();
        this.repaint();

        for(int i = 0; i< isSelectedHorizonalLine.length; i++) {
            for(int j = 0; j < isSelectedHorizonalLine[0].length; j++){
                System.out.print(isSelectedHorizonalLine[i][j]);
            }
            System.out.print("\n");
        }
        for(int i = 0; i< isSelectedVerticalLine.length; i++) {
            for(int j = 0; j < isSelectedVerticalLine[0].length; j++){
                System.out.print(isSelectedVerticalLine[i][j]);
            }
            System.out.print("\n");
        }
    }

    private void loadData(String boardSize) {
        switch (boardSize) {
            case "Medium":
                m = 5;
                n = 4;
                break;
            case "Large":
                m = 8;
                n = 6;
                break;
            case "Extra Large":
                m = 11;
                n = 9;
                break;
            default:
                m = 3;
                n = 2;
        }
        sizeOfOneEle = (580 - 40)/n;
        default_dx = (970-sizeOfOneEle*m)/2;
        default_dy = 20;

        isSquareActived = new boolean[n][m];
        isFirstPlayerScore = new boolean[n][m];

        isSelectedHorizonalLine = new boolean[n+1][m];
        isSelectedVerticalLine = new boolean[n][m+1];
    }

    public static void setIsSelectedLine (int row, int col, boolean isHorizontal, GamePanel gamePanel) {
        if(isHorizontal) {
            isSelectedHorizonalLine[row][col] = true;
        } else {
            isSelectedVerticalLine[row][col] = true;
        }
        gamePanel.updateTurnPanel();
    }

    private void updateTurnPanel() {
        if(!isScored()){
            Panel.toggleTurn(panel);
        }
    }

    private boolean isScored() {
        boolean isScored = false;
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < m; j++) {
                if(isSelectedHorizonalLine[i+1][j]&&isSelectedHorizonalLine[i][j]
                        &&isSelectedVerticalLine[i][j+1]&&isSelectedVerticalLine[i][j]){
                    if(!isSquareActived[i][j]){
                        isSquareActived[i][j] = true;
                        isFirstPlayerScore[i][j] = Panel.isFirstPlayerTurn;

                        colOfJustActivatedSquare = j;
                        rowOfJustActivatedSquare = i;

                        if(Panel.isFirstPlayerTurn){
                            Panel.firstPlayerScore++;
                        } else {
                            Panel.secondPlayerScore++;
                        }
                        panel.updatePlayerScoreLabel();
                        System.out.println(Panel.firstPlayerScore + " : " + Panel.secondPlayerScore);
                        getParent().repaint();
                        isScored = true;
                    }
                }
            }
        }
        return isScored;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        for(int i = 0; i < n; i++) {
            for(int j = 0; j < m; j++) {
                if(isSelectedHorizonalLine[i+1][j]&&isSelectedHorizonalLine[i][j]
                        &&isSelectedVerticalLine[i][j+1]&&isSelectedVerticalLine[i][j]){
                    if(isSquareActived[i][j]){
                        g.setColor(isFirstPlayerScore[i][j] ? new Color(245,95,130) : new Color(127,109,242));

                        g.fillRect(default_dx+j*sizeOfOneEle, default_dy+i*sizeOfOneEle, sizeOfOneEle,sizeOfOneEle);
                    }
                }
            }
        }
    }
}
