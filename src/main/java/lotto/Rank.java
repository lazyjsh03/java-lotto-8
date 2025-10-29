package lotto;

public enum Rank {
    First(6),
    Second(5, true),
    Third(5, false),
    Fourth(4),
    Fifth(3);

    private final int matches;
    private final boolean bonusMatch;

    Rank(int matches) {
        this(matches, false);
    }

    Rank(int matches, boolean bonusMatch) {
        this.matches = matches;
        this.bonusMatch = bonusMatch;
    }

    public static Rank valueOf(int matches, boolean bonusMatch) {
        for (Rank rank : Rank.values()) {
            if (rank.matches == matches && rank.bonusMatch == bonusMatch) {
                return rank;
            }
        }

        return null;
    }
}
