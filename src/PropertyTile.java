import java.util.Scanner;

public class PropertyTile extends Tile {
    private String name;
    private int price;
    private Player owner;

    public PropertyTile(String name, int price) {
        this.name = name;
        this.price = price;
    }

    @Override
    public void landOn(Player player, GameManager game) {
        Scanner sc = new Scanner(System.in);

        if (owner == null) {
            System.out.println("You're in " + name + " price " + price);
            System.out.print("Wanna buy? (y/n): ");
            String choice = sc.nextLine();

            if (choice.equalsIgnoreCase("y")) {
                player.pay(price);
                owner = player;
                player.addProperty(this);
                System.out.println("Bought!");
                System.out.println("💰 Money Left : $" + player.getMoney());
            }
        } else if (owner != player) {
            System.out.println("Owner " + owner.getName());
            player.pay(50);
            owner.receive(50);
        }
    }
}