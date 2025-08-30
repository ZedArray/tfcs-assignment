import java.util.Collections;
import java.util.LinkedList;

public class Main {
    public static void main(String[] args) {
        LinkedList<Tile> tileList = initTiles();
        tileList = autoPlay(tileList);
        
        System.out.println("fin " + tileList.size());
        if (tileList.size() == 0) {
            System.out.println("YOU WIN!!");
        }
        else {
            System.out.println("No more moves");
        }


        // int freeAmount = 0;
        // for (Tile t : tileList) {
        //     if (t.isFree()) {
        //         freeAmount += 1;
        //     }
        // }
        // System.out.println("The Stuff");
        // for (int i = 0; i <= 143; i++){
        //     if (tileList.get(i).isFree()) {
        //         // System.out.println(i);
        //         freeAmount += 1;
        //     }
        // }
        // System.out.println("Free: " + freeAmount);
        // System.out.println(tileList.get(0).showAdjacency());
        // System.out.println(tileList.size());
    }
    
    private static LinkedList<Tile> autoPlay(LinkedList<Tile> tiles) {
        boolean passedThrough = false;
        while (!passedThrough) {
            boolean foundMatch = false;
            int start = tiles.size();
            int i = 0;
            for(; i < tiles.size(); i++) {
                Tile t1 = tiles.get(i);

                if (t1.isFree()) {
                    System.out.println("Free t1(" + i + "): " + t1.type);
                    int j = i + 1;
                    for (; j < tiles.size(); j++)  {
                        Tile t2 = tiles.get(j);
                        // System.out.println(j + " " + t2.type);
                        if (t1.type.equals(t2.type)) {
                            System.out.println("Found Pair(" + j + "): " + t2.type);
                            if (t2.isFree()) {
                                // System.out.println(t1.type);
                                // System.out.println(t2.type);
                                System.out.println("Freed " + t1.type + " and " + t2.type);
                                tiles.get(i).detachTile();
                                tiles.get(j).detachTile();
                                tiles.remove(j);
                                tiles.remove(i);
                                foundMatch = true;
                                break;
                            }
                            else {
                                System.out.println("but not free");
                            }
                        }
                    }

                    System.out.println();
                    // Remove if we don't want a reset for every found pair
                    if (foundMatch) {
                        break;
                    }
                }
            }
            if (tiles.size() == start) {
                passedThrough = true;
            }

            // if (!foundMatch) {
            //     break;
            // }
        }

        return tiles;
    }

    private static LinkedList<Tile> initTiles() {
        int topIndex = 0;
        LinkedList<Tile> tileList = new LinkedList<Tile>();

        // Adding characters 4 of each
        for (int i = 1; i <= 9; i++) {
            for (int j = 0; j < 4; j++) {
                tileList.add(new Tile("Char" + i));
            }
        }
        // Adding circles 4 of each
        for (int i = 1; i <= 9; i++) {
            for (int j = 0; j < 4; j++) {
                tileList.add(new Tile("Circle" + i));
            }
        }
        // Adding bamboos 4 of each
        for (int i = 1; i <= 9; i++) {
            for (int j = 0; j < 4; j++) {
                tileList.add(new Tile("Bamboo" + i));
            }
        }
        // Adding seasons
        for (int i = 0; i < 4; i++) {
            tileList.add(new Tile("Season"));
        }
        // Adding flowers
        for (int i = 0; i < 4; i++) {
            tileList.add(new Tile("Flower"));
        }
        // Adding winds 4 each
        for (int i = 1; i <= 4; i++) {
            for (int j = 0; j < 4; j++) {
                tileList.add(new Tile("Wind" + i));
            }
        }
        // Adding dragons 4 each
        for (int i = 1; i <= 3; i++) {
            for (int j = 0; j < 4; j++) {
                tileList.add(new Tile("Dragon" + i));
            }
        }

        Collections.shuffle(tileList);

        // First Layer
        for (int i = 1; i <= 4; i++) {
            tileList.get(0).bottom.add(tileList.get(i));
        }

        // Second Layer
        for (int i = 1; i <= 4; i++) {
            tileList.get(i).top.add(tileList.get(0));
            if (i % 2 == 1) {
                tileList.get(i).right.add(tileList.get(i + 1));
            }
            else {
                tileList.get(i).left.add(tileList.get(i - 1));
            }
        }

        // Third Layer
        for (int i = 0; i < 4; i++) {
            int index = i + 5;
            if (i == 0) {
                tileList.get(index).right.add(tileList.get(index + 1));
            }
            else if (i == 3) {
                tileList.get(index).left.add(tileList.get(index - 1));
            }
            else {
                tileList.get(index).left.add(tileList.get(index - 1));
                tileList.get(index).right.add(tileList.get(index + 1));
            }
        }
        topIndex = 1;
        for (int i = 0; i < 8; i++) {
            int index = i + 9;
            if (i % 4 == 0) {
                tileList.get(index).right.add(tileList.get(index + 1));
            }
            else if (i % 4 == 3) {
                tileList.get(index).left.add(tileList.get(index - 1));
            }
            else {
                tileList.get(index).left.add(tileList.get(index - 1));
                tileList.get(index).right.add(tileList.get(index + 1));
                tileList.get(index).top.add(tileList.get(topIndex++));
                tileList.get(index).top.getFirst().bottom.add(tileList.get(index));
            }
        }
        for (int i = 0; i < 4; i++) {
            int index = i + 17;
            if (i == 0) {
                tileList.get(index).right.add(tileList.get(index + 1));
            }
            else if (i == 3) {
                tileList.get(index).left.add(tileList.get(index - 1));
            }
            else {
                tileList.get(index).left.add(tileList.get(index - 1));
                tileList.get(index).right.add(tileList.get(index + 1));
            }
        }

        // Fourth Layer
        for (int i = 0; i < 6; i++) {
            int index = i + 21;
            if (i == 0) {
                tileList.get(index).right.add(tileList.get(index + 1));
            }
            else if (i == 5) {
                tileList.get(index).left.add(tileList.get(index - 1));
            }
            else {
                tileList.get(index).left.add(tileList.get(index - 1));
                tileList.get(index).right.add(tileList.get(index + 1));
            }
        }
        // System.out.println(topIndex);
        topIndex = 5;
        for (int i = 0; i < 24; i++) {
            int index = i + 27;
            if (i % 6 == 0) {
                tileList.get(index).right.add(tileList.get(index + 1));
            }
            else if (i % 6 == 5) {
                tileList.get(index).left.add(tileList.get(index - 1));
            }
            else {
                tileList.get(index).left.add(tileList.get(index - 1));
                tileList.get(index).right.add(tileList.get(index + 1));
                tileList.get(index).top.add(tileList.get(topIndex++));
                tileList.get(index).top.getFirst().bottom.add(tileList.get(index));
            }
        }
        for (int i = 0; i < 6; i++) {
            int index = i + 51;
            if (i == 0) {
                tileList.get(index).right.add(tileList.get(index + 1));
            }
            else if (i == 5) {
                tileList.get(index).left.add(tileList.get(index - 1));
            }
            else {
                tileList.get(index).left.add(tileList.get(index - 1));
                tileList.get(index).right.add(tileList.get(index + 1));
            }
        }

        
        // Fifth Layer
        // Row 1 (57 - 68)
        for (int i = 0; i < 12; i++) {
            int index = i + 57;
            if (i == 0) {
                tileList.get(index).right.add(tileList.get(index + 1));
            }
            else if (i == 11) {
                tileList.get(index).left.add(tileList.get(index - 1));
            }
            else {
                tileList.get(index).left.add(tileList.get(index - 1));
                tileList.get(index).right.add(tileList.get(index + 1));
            }
        }
        // Row 2 (69 - 76)
        topIndex = 21;
        for (int i = 0; i < 8; i++) {
            int index = i + 69;
            if (i == 0) {
                tileList.get(index).right.add(tileList.get(index + 1));
            }
            else if (i == 7) {
                tileList.get(index).left.add(tileList.get(index - 1));
            }
            else {
                tileList.get(index).left.add(tileList.get(index - 1));
                tileList.get(index).right.add(tileList.get(index + 1));
                tileList.get(index).top.add(tileList.get(topIndex++));
                tileList.get(index).top.get(0).bottom.add(tileList.get(index));
            }
        }
        // Row 3 (77 - 86)
        for (int i = 0; i < 10; i++) {
            int index = i + 77;
            if (i == 0) {
                tileList.get(index).right.add(tileList.get(index + 1));
            }
            else if (i == 1) {
                tileList.get(index).right.add(tileList.get(index + 1));
                tileList.get(index).left.add(tileList.get(index - 1));
            }
            else if (i == 8) {
                tileList.get(index).right.add(tileList.get(index + 1));
                tileList.get(index).left.add(tileList.get(index - 1));
            }
            else if (i == 9) {
                tileList.get(index).left.add(tileList.get(index - 1));
            }
            else {
                tileList.get(index).left.add(tileList.get(index - 1));
                tileList.get(index).right.add(tileList.get(index + 1));
                tileList.get(index).top.add(tileList.get(topIndex++));
                tileList.get(index).top.get(0).bottom.add(tileList.get(index));
            }
        }
        // Row 4 (87 - 101)
        // Middle with double thingies
        for (int i = 0; i < 15; i++) {
            int index = i + 87;
            if (i == 0) {
                tileList.get(index).right.add(tileList.get(index + 1));
                tileList.get(index).right.add(tileList.get(102));
                tileList.get(102).left.add(tileList.get(index));
            }
            else if (i > 0 && i <= 3) {
                tileList.get(index).right.add(tileList.get(index + 1));
                tileList.get(index).left.add(tileList.get(index - 1));
            }
            else if (i >= 10 && i < 13) {
                tileList.get(index).right.add(tileList.get(index + 1));
                tileList.get(index).left.add(tileList.get(index - 1));
            }
            else if (i == 13) {
                tileList.get(index).left.add(tileList.get(index - 1));
                tileList.get(index).left.add(tileList.get(113));
                tileList.get(113).right.add(tileList.get(index));
                tileList.get(index).right.add(tileList.get(index + 1));
            }
            else if (i == 14) {
                tileList.get(index).left.add(tileList.get(index - 1));
            }
            else {
                tileList.get(index).left.add(tileList.get(index - 1));
                tileList.get(index).right.add(tileList.get(index + 1));
                tileList.get(index).top.add(tileList.get(topIndex++));
                tileList.get(index).top.get(0).bottom.add(tileList.get(index));
            }
        }
        // Row 5 (102 - 113)
        for (int i = 0; i < 12; i++) {
            int index = i + 102;
            if (i == 0) {
                tileList.get(index).right.add(tileList.get(index + 1));
            }
            else if (i > 0 && i <= 2) {
                tileList.get(index).right.add(tileList.get(index + 1));
                tileList.get(index).left.add(tileList.get(index - 1));
            }
            else if (i >= 10 && i < 11) {
                tileList.get(index).right.add(tileList.get(index + 1));
                tileList.get(index).left.add(tileList.get(index - 1));
            }
            else if (i == 11) {
                tileList.get(index).left.add(tileList.get(index - 1));
            }
            else {
                tileList.get(index).left.add(tileList.get(index - 1));
                tileList.get(index).right.add(tileList.get(index + 1));
                tileList.get(index).top.add(tileList.get(topIndex++));
                tileList.get(index).top.get(0).bottom.add(tileList.get(index));
            }
        }
        // Row 6 (114 - 123)
        for (int i = 0; i < 10; i++) {
            int index = i + 114;
            if (i == 0) {
                tileList.get(index).right.add(tileList.get(index + 1));
            }
            else if (i == 1) {
                tileList.get(index).right.add(tileList.get(index + 1));
                tileList.get(index).left.add(tileList.get(index - 1));
            }
            else if (i == 8) {
                tileList.get(index).right.add(tileList.get(index + 1));
                tileList.get(index).left.add(tileList.get(index - 1));
            }
            else if (i == 9) {
                tileList.get(index).left.add(tileList.get(index - 1));
            }
            else {
                tileList.get(index).left.add(tileList.get(index - 1));
                tileList.get(index).right.add(tileList.get(index + 1));
                tileList.get(index).top.add(tileList.get(topIndex++));
                tileList.get(index).top.get(0).bottom.add(tileList.get(index));
            }
        }
        // Row 7 (124 - 131)
        for (int i = 0; i < 8; i++) {
            int index = i + 124;
            if (i == 0) {
                tileList.get(index).right.add(tileList.get(index + 1));
            }
            else if (i == 7) {
                tileList.get(index).left.add(tileList.get(index - 1));
            }
            else {
                tileList.get(index).left.add(tileList.get(index - 1));
                tileList.get(index).right.add(tileList.get(index + 1));
                tileList.get(index).top.add(tileList.get(topIndex++));
                tileList.get(index).top.get(0).bottom.add(tileList.get(index));
            }
        }
        // Row 8 (132 - 143)
        for (int i = 0; i < 12; i++) {
            int index = i + 132;
            if (i == 0) {
                tileList.get(index).right.add(tileList.get(index + 1));
            }
            else if (i == 11) {
                tileList.get(index).left.add(tileList.get(index - 1));
            }
            else {
                tileList.get(index).left.add(tileList.get(index - 1));
                tileList.get(index).right.add(tileList.get(index + 1));
            }
        }

        return tileList;
    }
}

    /* 
        tileList.get(1).top.add(tileList.get(0));
        tileList.get(2).top.add(tileList.get(0));
        tileList.get(3).top.add(tileList.get(0));
        tileList.get(4).top.add(tileList.get(0));

        tileList.get(1).right.add(tileList.get(2));
        tileList.get(2).left.add(tileList.get(1));
        tileList.get(3).right.add(tileList.get(4));
        tileList.get(4).left.add(tileList.get(3));

        tileList.get(1).bottom.add(tileList.get(10));
        tileList.get(2).bottom.add(tileList.get(11));
        tileList.get(3).bottom.add(tileList.get(14));
        tileList.get(4).bottom.add(tileList.get(15));
         */
    
    /* tileList.get(5).right.add(tileList.get(6));
        tileList.get(6).left.add(tileList.get(5));
        tileList.get(6).right.add(tileList.get(7));
        tileList.get(7).left.add(tileList.get(6));
        tileList.get(7).right.add(tileList.get(8));
        tileList.get(8).left.add(tileList.get(7));

        tileList.get(9).right.add(tileList.get(10));
        tileList.get(10).left.add(tileList.get(9));
        tileList.get(10).right.add(tileList.get(11));
        tileList.get(10).top.add(tileList.get(1));
        tileList.get(11).left.add(tileList.get(10));
        tileList.get(11).right.add(tileList.get(12));
        tileList.get(11).top.add(tileList.get(2));
        tileList.get(12).left.add(tileList.get(11));

        tileList.get(13).right.add(tileList.get(14));
        tileList.get(14).left.add(tileList.get(13));
        tileList.get(14).right.add(tileList.get(15));
        tileList.get(14).top.add(tileList.get(3));
        tileList.get(15).left.add(tileList.get(14));
        tileList.get(15).right.add(tileList.get(16));
        tileList.get(15).top.add(tileList.get(4));
        tileList.get(16).left.add(tileList.get(15));

        tileList.get(17).right.add(tileList.get(18));
        tileList.get(18).left.add(tileList.get(17));
        tileList.get(18).right.add(tileList.get(19));
        tileList.get(19).left.add(tileList.get(18));
        tileList.get(19).right.add(tileList.get(20));
        tileList.get(20).left.add(tileList.get(19));

        tileList.get(5).bottom.add(tileList.get(28));
        tileList.get(6).bottom.add(tileList.get(29));
        tileList.get(7).bottom.add(tileList.get(30));
        tileList.get(8).bottom.add(tileList.get(31));

        tileList.get(9).bottom.add(tileList.get(34));
        tileList.get(10).bottom.add(tileList.get(35));
        tileList.get(11).bottom.add(tileList.get(36));
        tileList.get(12).bottom.add(tileList.get(37));

        tileList.get(13).bottom.add(tileList.get(40));
        tileList.get(14).bottom.add(tileList.get(41));
        tileList.get(15).bottom.add(tileList.get(42));
        tileList.get(16).bottom.add(tileList.get(43));

        tileList.get(17).bottom.add(tileList.get(46));
        tileList.get(18).bottom.add(tileList.get(47));
        tileList.get(19).bottom.add(tileList.get(48));
        tileList.get(20).bottom.add(tileList.get(49)); */
    
    /* tileList.get(21).right.add(tileList.get(22));
    tileList.get(22).left.add(tileList.get(21));
    tileList.get(22).right.add(tileList.get(23));
    tileList.get(23).left.add(tileList.get(22));
    tileList.get(23).right.add(tileList.get(24));
    tileList.get(24).left.add(tileList.get(23));
    tileList.get(24).right.add(tileList.get(25));
    tileList.get(25).left.add(tileList.get(24));
    tileList.get(25).right.add(tileList.get(26));
    tileList.get(26).left.add(tileList.get(25)); */


    /* tileList.get(27).right.add(tileList.get(28));
    tileList.get(28).left.add(tileList.get(27));
    tileList.get(28).right.add(tileList.get(29));
    tileList.get(28).top.add(tileList.get(5));
    tileList.get(29).left.add(tileList.get(28));
    tileList.get(29).right.add(tileList.get(30));
    tileList.get(29).top.add(tileList.get(6));
    tileList.get(30).left.add(tileList.get(29));
    tileList.get(30).right.add(tileList.get(31));
    tileList.get(30).top.add(tileList.get(7));
    tileList.get(31).left.add(tileList.get(30));
    tileList.get(31).right.add(tileList.get(32));
    tileList.get(31).top.add(tileList.get(8));
    tileList.get(32).left.add(tileList.get(31));

    tileList.get(33).right.add(tileList.get(34));
    tileList.get(34).left.add(tileList.get(33));
    tileList.get(34).right.add(tileList.get(35));
    tileList.get(34).top.add(tileList.get(9));
    tileList.get(35).left.add(tileList.get(34));
    tileList.get(35).right.add(tileList.get(36));
    tileList.get(35).top.add(tileList.get(10));
    tileList.get(36).left.add(tileList.get(35));
    tileList.get(36).right.add(tileList.get(36));
    tileList.get(36).top.add(tileList.get(11));
    tileList.get(37).left.add(tileList.get(36));
    tileList.get(37).right.add(tileList.get(38));
    tileList.get(37).top.add(tileList.get(12));
    tileList.get(38).left.add(tileList.get(37));

    tileList.get(39).right.add(tileList.get(40));
    tileList.get(40).left.add(tileList.get(39));
    tileList.get(40).right.add(tileList.get(41));
    tileList.get(40).top.add(tileList.get(13));
    tileList.get(41).left.add(tileList.get(40));
    tileList.get(41).right.add(tileList.get(42));
    tileList.get(41).top.add(tileList.get(14));
    tileList.get(42).left.add(tileList.get(41));
    tileList.get(42).right.add(tileList.get(43));
    tileList.get(42).top.add(tileList.get(15));
    tileList.get(43).left.add(tileList.get(42));
    tileList.get(43).right.add(tileList.get(44));
    tileList.get(43).top.add(tileList.get(16));
    tileList.get(44).left.add(tileList.get(43));

    tileList.get(45).right.add(tileList.get(46));
    tileList.get(46).left.add(tileList.get(45));
    tileList.get(46).right.add(tileList.get(47));
    tileList.get(46).top.add(tileList.get(17));
    tileList.get(47).left.add(tileList.get(46));
    tileList.get(47).right.add(tileList.get(48));
    tileList.get(47).top.add(tileList.get(18));
    tileList.get(48).left.add(tileList.get(47));
    tileList.get(48).right.add(tileList.get(49));
    tileList.get(48).top.add(tileList.get(19));
    tileList.get(49).left.add(tileList.get(48));
    tileList.get(49).right.add(tileList.get(50));
    tileList.get(49).top.add(tileList.get(20));
    tileList.get(50).left.add(tileList.get(49)); */

    /* tileList.get(51).right.add(tileList.get(52));
    tileList.get(52).left.add(tileList.get(51));
    tileList.get(52).right.add(tileList.get(53));
    tileList.get(53).left.add(tileList.get(52));
    tileList.get(53).right.add(tileList.get(54));
    tileList.get(54).left.add(tileList.get(53));
    tileList.get(54).right.add(tileList.get(55));
    tileList.get(55).left.add(tileList.get(54));
    tileList.get(55).right.add(tileList.get(56));
    tileList.get(56).left.add(tileList.get(55)); */