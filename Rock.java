public class Rock {

    int row;
    int column;

    public Rock(int row, int column) {
        this.row = row;
        this.column = column;
    }

    boolean isValidMove(Position newPosition) {
        return newPosition.column == this.column || newPosition.row == this.row;
    }
}