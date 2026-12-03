package ePortfolio;

import static org.junit.jupiter.api.Assertions.*;

final class SearchOracle {
    private SearchOracle() {
    }

    static void execute(String c2, String c11, String c8, String c9, String c7, String c12, String c13){
        Fixtures.forState(c7, c12);
        String row = "C2=" + c2 + " | C11=" + c11 + " | C8=" + c8 + " | C9=" + c9 + " | C7=" + c7 + " | C12=" + c12 + " | C13=" + c13;
        int sizeBefore = Portfolio.investments.size();

        String baseSymbol = Blocks.targetSymbol(c12, c13);
        String symbol = Blocks.formatSymbol(c2, baseSymbol);
        String keyword = Blocks.keyword(c11);
        String minPrice = Blocks.minPrice(c8);
        String maxPrice = Blocks.maxPrice(c9);

        String expected = expectedOutcome(c2, c8, c9);

        switch (expected){
            case "Null Pointer Exception":
                assertThrows(NullPointerException.class, () -> Portfolio.search(symbol, keyword, minPrice, maxPrice), row);
                break;
            case "Illegal Argument":
                assertThrows(IllegalArgumentException.class, () -> Portfolio.search(symbol, keyword, minPrice, maxPrice), row);
                break;
            case "OK":
                String result = assertDoesNotThrow(() -> Portfolio.search(symbol, keyword, minPrice, maxPrice), row);
                assertNotNull(result, row);
                assertEquals(sizeBefore, Portfolio.investments.size(), row); // search must not change portfolio
                break;
            default:
                fail("Unexpected outcome: " + expected + " for " + row);
        }

    }

    public static String expectedOutcome(String c2, String c8, String c9){
        if("Null".equals(c2)){
            return "Null Pointer Exception";
        } else if ("InnerWS".equals(c2) || Blocks.invalidPrice(c8) || Blocks.invalidPrice(c9)){
            return "Illegal Argument";
        } else {
            return "OK";
        }
    }
    
}
