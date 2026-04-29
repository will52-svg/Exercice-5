public class Main {
    public static void main(String[] args) {

        Reine queen = new Reine(0, 0);
        Position testPosition = new Position(3, 10);

        if (queen.isValidMove(testPosition)) {
            System.out.println("Yes, I can move there.");
        } else {
            System.out.println("Nope, can't do!");
        }
    }
}