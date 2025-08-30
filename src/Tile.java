import java.util.LinkedList;

public class Tile {
    public LinkedList<Tile> right;
    public LinkedList<Tile> left;
    public LinkedList<Tile> bottom;
    public LinkedList<Tile> top;
    public String type;

    public Tile(String t) {
        right = new LinkedList<Tile>();
        left = new LinkedList<Tile>();
        bottom = new LinkedList<Tile>();
        top = new LinkedList<Tile>();
        type = t;
    }

    public boolean isFree() {
        if (top.size() == 0) {
            if (right.size() == 0 || left.size() == 0) {
                return true;
            }
        }
        return false;
    }

    public void detachTile() {
        for (Tile t : right) {
            t.left.remove(this);
        }
        for (Tile t : left) {
            t.right.remove(this);
        }
        for (Tile t : bottom) {
            t.top.remove(this);
        }
    }

    public String showAdjacency() {
        String res = "";
        res += "Type: " + type + "\n";
        res += "Right:\n";
        for (Tile t : right) {
            res += t.type;
            res += "\n";
        }
        res += "Left:\n";
        for (Tile t : left) {
            res += t.type;
            res += "\n";
        }
        res += "Top:\n";
        for (Tile t : top) {
            res += t.type;
            res += "\n";
        }
        res += "Bottom:\n";
        for (Tile t : bottom) {
            res += t.type;
            res += "\n";
        }
        return res;
    }
}
