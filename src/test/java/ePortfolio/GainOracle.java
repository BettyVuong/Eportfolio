package ePortfolio;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assumptions.assumeTrue;

final class GainOracle {
    private GainOracle() {}

    static final double STOCK_FEE = 9.99;
    static final double MUTUAL_FUND_FEE = 45.00;

    static void execute(String c5, String c7){
        Fixtures.forState(c7, "NA");
        String row = "C5=" + c5 + " | C7=" + c7;

        String expected = expectedOutcome(c5,c7);

        if ("OK".equals(expected) && !"NA".equals(c5)){
            Fixtures.setPriceAt(0, Double.parseDouble(Blocks.price(c5).trim()));
        }

        int sizeBefore = Portfolio.investments.size();

        double expectedGainTotal = 0.0;
        for (Investment inv : Portfolio.investments) {
            double marketValue = inv.getQuantity() * inv.getPrice();
            if (inv instanceof Stock) {
                marketValue = marketValue - STOCK_FEE;
            } else{
                marketValue = marketValue - MUTUAL_FUND_FEE;
            }
            expectedGainTotal = expectedGainTotal + (marketValue - inv.getBookVal());
        }
        
        switch(expected){
            case "EMPTY":
                String emptyResult = assertDoesNotThrow(() -> Portfolio.gain(), row);
                assertNotNull(emptyResult, row);
                assertEquals(0, Portfolio.investments.size(), row);
                assertEquals("$0.0", Portfolio.totalGainStr, row);
                break;
            case "Infeasible":
                assumeTrue(false, row + " | price block cannot be stored");
                break;
            case "OK":
                String result = assertDoesNotThrow(() -> Portfolio.gain(), row);
                assertNotNull(result, row);
                assertEquals(sizeBefore, Portfolio.investments.size(), row);
                assertFalse(result.isBlank(), row);
                double actualGainTotal = Double.parseDouble(Portfolio.totalGainStr.substring(1));
                assertEquals(expectedGainTotal, actualGainTotal, 0.02, row + " total gain");
                for (Investment i : Portfolio.investments) {
                    assertTrue(result.contains(i.getSymbol()), row + " | result is missing: " + i.getSymbol());
                }
                break;
            default:
                fail("Unexpected outcome: " + expected + " for " + row);
        }
    }

    public static String expectedOutcome(String priceBlock, String countBlock){
        if ("Zero".equals(countBlock)) {
            return "EMPTY";
        }
        else if ("Empty".equals(priceBlock) || "NonNumeric".equals(priceBlock) || "NegDouble".equals(priceBlock) || "Zero".equals(priceBlock)) {
            return "Infeasible";
        } else {
            return "OK";
        }
    }
    
}
