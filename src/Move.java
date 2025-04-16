import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;


public class Move {
    int col;
    int row;
    boolean isHorizontal;

    public Move(int col, int row, boolean isHorizontal) {
        this.col = col;
        this.row = row;
        this.isHorizontal = isHorizontal;
    }

    public int getCol() {
        return col;
    }

    public int getRow() {
        return row;
    }

    public boolean isHorizontal() {
        return isHorizontal;
    }

    @Override
    public String toString() {
        return "Move{" +
                "col=" + col +
                ", row=" + row +
                ", isHorizontal=" + isHorizontal +
                '}';
    }
}