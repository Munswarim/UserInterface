package enums;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public enum Interest {
    PONIES("Ponies"),
    POLO("Polo"),
    DOUGH("Dough"),
    SNAILS("Snails"),
    BALLS("Balls"),
    POST_ITS("Post-its"),
    FAUCETS("Faucets"),
    ENVELOPPES("Enveloppes"),
    CABLES("Cables"),
    QUESTIONS("Questions"),
    SQUARES("Squares"),
    PURPLE("Purple"),
    COTTON("Cotton"),
    DRY_WALL("Dry-wall"),
    CLOSETS("Closets"),
    TIRES("Tires"),
    WINDOWS("Windows"),
    MULLETS("Mullets"),
    CINNAMON("Cinnamon");

    private static final List<Interest> VALUES = Arrays.asList(values());
    private static final int SIZE = VALUES.size();

    private final String label;

    Interest(String label) {
        this.label = label;
    }

    public String label() {
        return label;
    }

    public static List<Interest> random(int count) {
        if (count < 1 || count > SIZE) {
            throw new IllegalArgumentException("Interest count must be between 1 and " + SIZE);
        }
        Collections.shuffle(VALUES);
        return new ArrayList<>(VALUES.subList(0, count));
    }
}
