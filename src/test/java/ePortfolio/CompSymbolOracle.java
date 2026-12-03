package ePortfolio;

import static org.junit.jupiter.api.Assertions.*;

final class CompSymbolOracle {
    private CompSymbolOracle(){}

    // entry point for executing the oracle
    static void execute(String c2, String c7, String c12, String c13) {
        //create test fixture based on the state of c7 and c12
        Fixtures.forState(c7, c12);
        // get inputs for compSymbol
        String target = Blocks.targetSymbol(c12, c13);
        String symbol = Blocks.formatSymbol(c2, target);
        String row = "C2=" + c2 + " | C7=" + c7 + " | C12=" + c12 + " | C13=" + c13;

        Outcome expected = expectedOutcome(c2, c12);

        switch(expected){
            case NULL_POINTER:
                assertThrows(NullPointerException.class, () -> Portfolio.compSymbol(symbol, Portfolio.investments), row);
                break;
            case NOT_FOUND:
                assertEquals(-1, Portfolio.compSymbol(symbol, Portfolio.investments), row);
                break;
            case PASS:
                int i = 0;
                boolean found = false;
                for (i = 0; i < Portfolio.investments.size(); i++) {
                    if (Portfolio.investments.get(i).getSymbol().equals(target)) {
                        found = true;
                        break;
                    }
                }
                if (!found) {
                    i = -1;
                }

                assertEquals(i, Portfolio.compSymbol(symbol, Portfolio.investments), row);
                break;
            default:
                fail("Unexpected outcome: " + expected + " for " + row);
        }
    }

    // determine expected outcome based on input parameters
    static Outcome expectedOutcome(String c2, String c12) {
        boolean listEmpty = Portfolio.investments.isEmpty();
        if ("Null".equals(c2)) {
            if (listEmpty){
                return Outcome.NOT_FOUND;
            } else {
                return Outcome.NULL_POINTER;
            }
        } else if ("Zero".equals(c12)) {
            return Outcome.NOT_FOUND;
        }else if ("ValidUpper".equals(c2) || "ValidMixed".equals(c2)) {
            return Outcome.PASS;
        } else if ("Empty".equals(c2) || "LeadTrailWS".equals(c2) || "InnerWS".equals(c2)) {
            return Outcome.NOT_FOUND;
        } else {
            throw new IllegalArgumentException("Invalid c2 value: " + c2);
        }
    }

}
