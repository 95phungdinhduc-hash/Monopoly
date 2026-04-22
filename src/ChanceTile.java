import java.util.Random;

public class ChanceTile extends Tile {
    private Random rand = new Random();

    @Override
    public void landOn(Player player, GameManager game) {
        int r = rand.nextInt(3);

        if (r == 0) {
            System.out.println("🎁 Recieve 200");
            player.receive(200);
        } else if (r == 1) {
            System.out.println("💀 Lose 100");
            player.pay(100);
        } else {
            System.out.println("🚶 Move 3 steps forward");
            player.move(3);
        }
        System.out.println("💰 Money Left: $" + player.getMoney());
    }
}