import java.util.*;

public class Player {
    private String name;
    private int money = 1500;
    private int position = 0;
    private boolean bankrupt = false;
    private List<PropertyTile> properties = new ArrayList<>();

    public Player(String name) {
        this.name = name;
    }

    public void move(int steps) {
        position = (position + steps) % 40;
    }

    public void pay(int amount) {
        money -= amount;
        if (money < 0) bankrupt = true;
    }

    public void receive(int amount) {
        money += amount;
    }

    public void addProperty(PropertyTile p) {
        properties.add(p);
    }

    public String getName() { return name; }
    public int getPosition() { return position; }
    public int getMoney() { return money; }
    public boolean isBankrupt() { return bankrupt; }
    public void showStatus() {
    System.out.println("👤 " + name + " | 💰 $" + money + " | 📍 Position: " + position);
}
}