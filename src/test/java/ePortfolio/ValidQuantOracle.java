package ePortfolio;

import static org.junit.jupiter.api.Assertions.*;

final class ValidQuantOracle {
    private ValidQuantOracle(){}

    static void execute(String c2, String c4, String c7){
        Fixtures.forState(c7, "One");
        String symbol = Blocks.formatSymbol(c2, "BAC");
        int index;
        if ("MoreThanOne".equals(c7)){
            index = 2;
        } else {
            index = 0;
        }
        String quantity = Blocks.quantity(c4);
        String row = "C2=" + c2 + " | C4=" + c4 + " | C7=" + c7;

        Outcome expected = expectedOutcome(c4, c7);

        switch(expected){
            case ILLEGAL_ARGUMENT:
                assertThrows(IllegalArgumentException.class, () -> Portfolio.validQuant(symbol, index, quantity, Portfolio.investments), row);
                break;
            case INDEX_OUT_OF_BOUNDS:
                assertThrows(IndexOutOfBoundsException.class, () -> Portfolio.validQuant(symbol, index, quantity, Portfolio.investments), row);
                break;
            case PASS:
                assertEquals(10, Portfolio.validQuant(symbol, index, quantity, Portfolio.investments), row);
                break;
            default:
                fail("Unexpected outcome: " + expected + " for " + row);
        }

    }

    static Outcome expectedOutcome(String c4, String c7) {
        if (Blocks.invalidQty(c4)) {
            // NegInt, Zero, NonNumeric, Empty, Decimal, IntOverflow
            return Outcome.ILLEGAL_ARGUMENT;
        } else if ("Zero".equals(c7)) {
            return Outcome.INDEX_OUT_OF_BOUNDS;
        } else {
            // PosInt, IntWithWS
            return Outcome.PASS;
        }
    }
    
}
