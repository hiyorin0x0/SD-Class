package common;

import java.util.Objects;

/**
 * Immutable Flyweight implementation of a playing card.
 */
public final class Card {

    private static final Card[][] CARDS = new Card[Suit.values().length][Rank.values().length];

    private final Rank aRank;
    private final Suit aSuit;

    static {
        for (Suit suit : Suit.values()) {
            for (Rank rank : Rank.values()) {
                CARDS[suit.ordinal()][rank.ordinal()] = new Card(rank, suit);
            }
        }
    }

    private Card(Rank pRank, Suit pSuit) {
        aRank = pRank;
        aSuit = pSuit;
    }

    /**
     * Returns the canonical Flyweight {@link Card} instance for the given rank and suit.
     *
     * @param pRank Card rank (non-null)
     * @param pSuit Card suit (non-null)
     * @return Unique Card instance for (pRank, pSuit)
     */
    public static Card get(Rank pRank, Suit pSuit) {
        Objects.requireNonNull(pRank, "Rank must not be null");
        Objects.requireNonNull(pSuit, "Suit must not be null");
        return CARDS[pSuit.ordinal()][pRank.ordinal()];
    }

    public Rank rank() {
        return aRank;
    }

    public Suit suit() {
        return aSuit;
    }

    @Override
    public String toString() {
        return String.format("%s of %s", aRank, aSuit);
    }
}
