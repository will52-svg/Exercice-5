public class Bishop {

    int row;
    int column;

    public Bishop(int row, int column) {
        this.row = row;
        this.column = column;
    }

    boolean isValidMove(Position newPosition) {
        return Math.abs(newPosition.column - this.column) ==
                Math.abs(newPosition.row - this.row);
    }
}