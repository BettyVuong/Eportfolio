package ePortfolio;

import static org.junit.jupiter.api.Assertions.*;

final class SearchRangeOracle {
    private SearchRangeOracle(){}

    static void execute(String c5, String c6, String c7){
        Fixtures.forState(c7, "One");

        // inputs
        String range = Blocks.minPrice(c5)+ "-" + Blocks.maxPrice(c5);
        int index = Blocks.index(c6);
        String row = "C5=" + c5 + " | C6=" + c6 + " | C7=" + c7 + " | range=" + range;

        Outcome expected = expectedOutcome(c5, c6);
        
        switch(expected){
            case INDEX_OUT_OF_BOUNDS:
                assertThrows(IndexOutOfBoundsException.class, () -> Portfolio.searchRange(range, index, Portfolio.investments), row);
                break;
            case ILLEGAL_ARGUMENT:
                assertThrows(IllegalArgumentException.class, () -> Portfolio.searchRange(range, index, Portfolio.investments), row);
                break;
            case PASS:
                assertEquals(expectedMatch(c5, index), Portfolio.searchRange(range, index, Portfolio.investments), row);
                break;
            default:
                fail("Unexpected outcome: " + expected + " for " + row);
        }
    }

    static Outcome expectedOutcome(String c5, String c6) {
        if ("OutOfBounds".equals(c6)) {
            return Outcome.INDEX_OUT_OF_BOUNDS;
        } else if (Blocks.invalidPrice(c5)) {
            //NegDouble, Zero, Infinity, NaN, NonNumeric
            return Outcome.ILLEGAL_ARGUMENT;
        } else {
            // PosDouble, PosInt, Empty, DoubleWithWS, MoreThan2DP
            return Outcome.PASS;
        }
    }

    static boolean expectedMatch(String c5, int index) {
        if("Empty".equals(c5)){
            return true;
        } else {
            double price = Portfolio.investments.get(index).getPrice();
            return 50.0 <= price && price <= 150.0;
        }
    }
}
