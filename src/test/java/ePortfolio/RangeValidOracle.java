package ePortfolio;

import static org.junit.jupiter.api.Assertions.*;

final class RangeValidOracle {

    private RangeValidOracle(){}

    // entry point for executing the oracle
static void execute(String c8, String c9) {
    String min = Blocks.minPrice(c8);
    String max = Blocks.maxPrice(c9);
    String row = "C8=" + c8 + " | C9=" + c9;

    Outcome expected = expectedOutcome(c8, c9);

    switch(expected){
        case ILLEGAL_ARGUMENT:
            assertThrows(IllegalArgumentException.class, () -> Portfolio.rangeValid(min, max), row);
            break;
        case PASS:
            assertDoesNotThrow(() -> Portfolio.rangeValid(min, max), row);
            break;
        default:
            fail("Unexpected outcome: " + expected + " for " + row);
    }

}

    static Outcome expectedOutcome(String c8, String c9) {
        if (Blocks.invalidPrice(c8) || Blocks.invalidPrice(c9)) {
            // NegDouble, Zero, Infinity, NaN, NonNumeric
            return Outcome.ILLEGAL_ARGUMENT;
        } else {
            //  PosDouble, PosInt, Empty, DoubleWithWS, MoreThan2DP
            return Outcome.PASS;
        }
    }
    
}
