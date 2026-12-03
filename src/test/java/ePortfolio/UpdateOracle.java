package ePortfolio;

import static org.junit.jupiter.api.Assertions.*;

public class UpdateOracle {
    private UpdateOracle() {}

    static void execute(String c5, String c6, String c7){
        Fixtures.forState(c7, "One");
        String row = "C5=" + c5 + " | C6=" + c6 + " | C7=" + c7;
        int sizeBefore = Portfolio.investments.size();
        int index = Blocks.index(c6);
        String mappedPrice = Blocks.price(c5);

        Investment targetBefore = null;
        double oldPrice = 0.0;
        double oldBookVal = 0.0;
        if (index >= 0 && index < sizeBefore) {
            targetBefore = Portfolio.investments.get(index);
            oldPrice = targetBefore.getPrice();
            oldBookVal = targetBefore.getBookVal();
        }

        Portfolio portfolio = new Portfolio();
        String expected = expectedOutcome(index,sizeBefore,c5);

        switch(expected){
            case "Index Out Of Bounds":
                assertThrows(IndexOutOfBoundsException.class,() -> portfolio.update(mappedPrice, index));
                break;
            case "Illegal Argument":
                assertThrows(IllegalArgumentException.class,() -> portfolio.update(mappedPrice, index));
                break;
            case "OK":
                String result = assertDoesNotThrow(() -> portfolio.update(mappedPrice, index), row);
                assertNotNull(result, row);
                assertEquals(sizeBefore, Portfolio.investments.size(), row);
                Investment targetAfter = Portfolio.investments.get(index);
                assertEquals(Double.parseDouble(mappedPrice.trim()), targetAfter.getPrice(), 0.0001, row + " new price");
                assertEquals(oldBookVal, targetAfter.getBookVal(), 0.0001, row + " book value change");
                assertTrue(result.contains(targetAfter.getSymbol()), row + " message");
                break;
            default:
                fail("Unexpected outcome: " + expected + " for " + row);
        
           
        }
    }

    static String expectedOutcome(int index, int existingCount, String priceBlock) {
        if (existingCount == 0 || index < 0 || index >= existingCount) {
            return "Index Out Of Bounds";
        }

        boolean throwsInPriceInput = "Empty".equals(priceBlock)|| "NonNumeric".equals(priceBlock) || "Infinity".equals(priceBlock) || "NaN".equals(priceBlock);
        if (throwsInPriceInput) {
            return "Illegal Argument";
        }

        boolean throwsInSetPrice = "NegDouble".equals(priceBlock)|| "Zero".equals(priceBlock);
        if (throwsInSetPrice) {
            return "Illegal Argument";
        }
        return "OK";
    }
    
}
