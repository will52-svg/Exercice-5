public class Reine {

    int row;
    int column;

    public Reine(int row, int column) {
        this.row = row;
        this.column = column;
    }

    boolean isValidMove(Position newPosition) {

        // mouvement horizontal ou vertical (comme Rock)
        boolean rookMove = (newPosition.column == this.column ||
                newPosition.row == this.row);

        // mouvement diagonal (comme Bishop)
        boolean bishopMove = (Math.abs(newPosition.column - this.column) ==
                Math.abs(newPosition.row - this.row));

        return rookMove || bishopMove;
    }
}