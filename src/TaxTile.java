public class TaxTile extends Tile {
    private int tax;

    public TaxTile(int tax) {
        this.tax = tax;
    }

    @Override
    public void landOn(Player player, GameManager game) {
        System.out.println("💸 Tax: " + tax);
        player.pay(tax);
        System.out.println("💰 Money Left: $" + player.getMoney());
    }
}