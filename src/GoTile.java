public class GoTile extends Tile {
    @Override
    public void landOn(Player player, GameManager game) {
        System.out.println("🏁 Pass GO get 200");
        player.receive(200);
    }
}