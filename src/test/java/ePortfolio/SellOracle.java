package ePortfolio;

import static org.junit.jupiter.api.Assertions.*;

final class SellOracle {
    private SellOracle() {
    }

    static void execute(String c2, String c4, String c5, String c7, String c12, String c13){
        Fixtures.forState(c7, c12);
        String row = "C2=" + c2 + " | C4=" + c4 + " | C5=" + c5 + " | C7=" + c7 + " | C12=" + c12 + " | C13=" + c13;
        int sizeBefore = Portfolio.investments.size();

        String baseSymbol = Blocks.targetSymbol(c12, c13);
        String symbol = Blocks.formatSymbol(c2, baseSymbol);
        String quantity = Blocks.quantity(c4);
        String price = Blocks.price(c5);

        Investment targetBefore = null;
        for (Investment inv : Portfolio.investments) {
            if (inv.getSymbol().equalsIgnoreCase(baseSymbol)) {
                targetBefore = inv;
                break;
            }
        }

        int qtyBefore = 0;
        double bookValBefore = 0.0;
        if (targetBefore != null) {
            qtyBefore = targetBefore.getQuantity();
            bookValBefore = targetBefore.getBookVal();
        }

        String expected = expectedOutcome(c2, c4, c5, c7, c12, qtyBefore);

        switch (expected) {
            case "EMPTY":
                String emptyResult = assertDoesNotThrow(() -> Portfolio.sell(symbol, quantity, price), row);
                assertNotNull(emptyResult, row);
                assertEquals(0, Portfolio.investments.size(), row);
                break;
            case "Null Pointer Exception":
                assertThrows(NullPointerException.class,() -> Portfolio.sell(symbol, quantity, price), row);
                break;
            case "Illegal Argument":
                assertThrows(IllegalArgumentException.class,() -> Portfolio.sell(symbol, quantity, price), row);
                assertEquals(sizeBefore, Portfolio.investments.size(), row);
                break;
            case "Not Found":
                String notFoundResult = assertDoesNotThrow(() -> Portfolio.sell(symbol, quantity, price), row);
                assertTrue(notFoundResult.contains("doesn't exist"), row + " message");
                assertEquals(sizeBefore, Portfolio.investments.size(), row);
                break;
            case "OK":
                String result = assertDoesNotThrow(() -> Portfolio.sell(symbol, quantity, price), row);
                assertNotNull(targetBefore, row);
                assertTrue(result.contains(targetBefore.getSymbol()), row + " message");
                int soldQty = Integer.parseInt(quantity.trim());
                if (soldQty == qtyBefore) {
                    assertEquals(sizeBefore - 1, Portfolio.investments.size(), row + " completely sell a investment");
                } else {
                    assertEquals(sizeBefore, Portfolio.investments.size(), row);
                    assertEquals(qtyBefore - soldQty, targetBefore.getQuantity(), row + " remaining investment qty");
                    double expectedBookVal = bookValBefore * (1 - ((double) soldQty / qtyBefore));
                    assertEquals(expectedBookVal, targetBefore.getBookVal(), 0.0001, row + " remaining book value");
                }
                break;
            default:
                fail("Unexpected outcome: " + expected + " for " + row);
        }
    }

    public static String expectedOutcome(
            String c2,
            String c4,
            String c5,
            String c7,
            String c12,
            int availableQty
    ) {
        if ("Zero".equals(c7)) {
            return "EMPTY";
        } else if ("Null".equals(c2)) {
            return "Null Pointer Exception";
        } else if ("InnerWS".equals(c2)) {
            return "Illegal Argument";
        } else if ("Empty".equals(c2) || "Zero".equals(c12)) {
            return "Not Found";
        } else if (Blocks.invalidQty(c4)){
            return "Illegal Argument";
        } else if (Integer.parseInt(Blocks.quantity(c4).trim()) > availableQty) {
            return "Illegal Argument";
        } else if ("Empty".equals(c5) || Blocks.invalidPrice(c5)) {
            return "Illegal Argument";
        } else {
            return "OK";
        }
    }

}
