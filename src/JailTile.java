public class JailTile extends Tile {
    @Override
    public void landOn(Player player, GameManager game) {
        System.out.println("🚔 Go to jail (Lose turn)");
    }
}