import java.util.*;

public class GameManager {
    private List<Player> players = new ArrayList<>();
    private Board board;
    private Dice dice = new Dice();
    private Scanner sc = new Scanner(System.in);

    public void startGame() {
        System.out.println("=== MONOPOLY GAME ===");

        System.out.print("Number of players (2-4): ");
        int n = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < n; i++) {
            System.out.print("Player's name " + (i+1) + ": ");
            String name = sc.nextLine();
            players.add(new Player(name));
        }

        board = new Board();

        boolean playing = true;
        while (playing) {
            for (Player p : players) {
                if (p.isBankrupt()) continue;

                System.out.println("\n--- Turn of " + p.getName() + " ---");
                System.out.println("💰 Money: $" + p.getMoney());
                p.showStatus();

                int roll = dice.roll();
                System.out.println("Dice: " + roll);

                p.move(roll);
                Tile tile = board.getTile(p.getPosition());

                tile.landOn(p, this);

                if (checkWin()) {
                    playing = false;
                    break;
                }
            }
        }
    }

    public boolean checkWin() {
        int active = 0;
        Player winner = null;

        for (Player p : players) {
            if (!p.isBankrupt()) {
                active++;
                winner = p;
            }
        }

        if (active == 1) {
            System.out.println("🏆 Winner Winner Chicken Dinner: " + winner.getName());
            return true;
        }
        return false;
    }
}