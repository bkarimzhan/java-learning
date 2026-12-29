package kz.learning.ledger.kata;

public class Numbers {
    public static int max(int a, int b, int c) {
        if ((a > b) && (a > c))
            return a;
        if ((b > a) && (b > c))
            return b;
        return c;
    }
}
