import java.util.*;

public class Board {
    private List<Tile> tiles = new ArrayList<>();

    public Board() {
        tiles.add(new GoTile());

        for (int i = 1; i < 40; i++) {
            if (i % 10 == 0)
                tiles.add(new JailTile());
            else if (i % 5 == 0)
                tiles.add(new TaxTile(100));
            else if (i % 3 == 0)
                tiles.add(new ChanceTile());
            else
                tiles.add(new PropertyTile("Square " + i, 200));
        }
    }

    public Tile getTile(int pos) {
        return tiles.get(pos);
    }
}