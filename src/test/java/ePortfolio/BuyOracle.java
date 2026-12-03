package ePortfolio;

import static org.junit.jupiter.api.Assertions.*;

final class BuyOracle {
    private BuyOracle() {
    }

    static void execute(String c1, String c2, String c3, String c4, String c5, String c7, String c12){
        Fixtures.forState(c7,c12);
        String row = "C1=" + c1 + " | C2=" + c2 + " | C3=" + c3 + " | C4=" + c4 + " | C5=" + c5 + " | C7=" + c7 + " | C12=" + c12;
        int sizeBefore = Portfolio.investments.size();

        String baseSymbol = Blocks.targetSymbol(c12, "Middle");
        String symbol = Blocks.formatSymbol(c2, baseSymbol);
        String quantity = Blocks.quantity(c4);
        String price = Blocks.price(c5);
        String name = Blocks.name(c3);
        String type = Blocks.type(c1);

        // find existing investment
        Investment matchInv = null;
        for(Investment i : Portfolio.investments){
            if(i.getSymbol().equalsIgnoreCase(baseSymbol)){
                matchInv = i;
                break;
            }
        }

        int qtyBefore = 0;
        double bookValBefore = 0.0;
        if(matchInv != null){
            qtyBefore = matchInv.getQuantity();
            bookValBefore = matchInv.getBookVal();
        }

        String expected = expectedOutcome(c1, c2, c3, c4, c5, c7, c12, matchInv);

        switch (expected) {
            case "Null Pointer Exception":
                assertThrows(
                        NullPointerException.class,
                        () -> Portfolio.buy(type, symbol, name, quantity, price)
                , row);
                break;
            case "Illegal Argument":
                assertThrows(
                        IllegalArgumentException.class,
                        () -> Portfolio.buy(type, symbol, name, quantity, price)
                , row);
                assertEquals(sizeBefore, Portfolio.investments.size(), row);
                break;
            case "Type Mismatch":
                String mismatchResult = assertDoesNotThrow(
                        () -> Portfolio.buy(type, symbol, name, quantity, price), row);
                assertTrue(mismatchResult.contains("not for the investment type"), row + " message");
                assertEquals(sizeBefore, Portfolio.investments.size(), row);
                assertEquals(qtyBefore, matchInv.getQuantity(), row + " quantity");
                break;
            case "OK":
                String result = assertDoesNotThrow(() -> Portfolio.buy(type, symbol, name, quantity, price), row);
                assertTrue(result.startsWith("Action completed"), row + " message");

                int qty = Integer.parseInt(quantity.trim());
                double priceVal = Double.parseDouble(price.trim());
                double bookVal = qty * priceVal;
                if("Stock".equals(c1)){
                    bookVal += Fixtures.STOCK_COMMISSION;
                }

                if(matchInv == null){
                    assertEquals(sizeBefore + 1, Portfolio.investments.size(), row);
                    Investment added = Portfolio.investments.get(sizeBefore);
                    assertEquals(baseSymbol, added.getSymbol(), row + " symbol");
                    assertEquals(qty, added.getQuantity(), row + " quantity");
                    assertEquals(priceVal, added.getPrice(), 0.0001, row + " price");
                    assertEquals(bookVal, added.getBookVal(), 0.001, row + " book value");
                    assertTrue(Portfolio.keyWords.get("tesla").contains(sizeBefore), row + " keyword mapping");
                } else {
                    assertEquals(sizeBefore, Portfolio.investments.size(), row);
                    assertEquals(qtyBefore + qty, matchInv.getQuantity(), row + " quantity");
                    assertEquals(priceVal, matchInv.getPrice(), 0.0001, row + " price");
                    assertEquals(bookValBefore + bookVal, matchInv.getBookVal(), 0.01, row + " book value");
                }
                break;
            default:
                fail("Unexpected outcome: " + expected + " for " + row);
        }
    }

    public static String expectedOutcome(
            String c1,
            String c2,
            String c3,
            String c4,
            String c5,
            String c7,
            String c12,
            Investment matchInv
    ) {
        if("Null".equals(c2)){
            return "Null Pointer Exception";
        } else if("Other".equals(c1)|| "InnerWS".equals(c2) || "Empty".equals(c2)){
            return "Illegal Argument";
        } else if (matchInv != null && !matchInv.getType().equalsIgnoreCase(Blocks.type(c1))){
            return "Type Mismatch";
        } else if("Empty".equals(c5) || Blocks.invalidPrice(c5) || Blocks.invalidQty(c4)){
            return "Illegal Argument";
        } else if(matchInv == null && ("Empty".equals(c3) || "SpacesOnly".equals(c3))){
            return "Illegal Argument";
        }
        else {
            return "OK";
        }
    }
    
}
