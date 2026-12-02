package ePortfolio;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;

import static org.junit.jupiter.api.Assertions.*;

public class PWCPortfolioSellTest {
    @BeforeEach
    void setUp() {
        Fixtures.reset();
    }

    @ParameterizedTest(name = "PWC sell #{index}: {0} {1} {2} {3} {4} {5}")
    @CsvFileSource(resources = "/pwc/sell_pwc.csv", delimiter = ',', numLinesToSkip = 7)
    void sell_pairwise(
            String symbolBlock,
            String qtyBlock,
            String priceBlock,
            String countBlock,
            String posBlock,
            String matchBlock
    ) {
        Fixtures.forState(countBlock, matchBlock);
        int sizeBefore = Portfolio.investments.size();
        // Map all of the values from their block String valeues from IDM table
        String baseSymbol = Blocks.targetSymbol(matchBlock, posBlock);
        String symbol = Blocks.formatSymbol(symbolBlock, baseSymbol);
        String quantity = Blocks.quantity(qtyBlock);
        String price = Blocks.price(priceBlock);

        Investment targetBefore = Portfolio.investments.stream().filter(inv -> inv.getSymbol().equalsIgnoreCase(baseSymbol)).findFirst().orElse(null);
        int qtyBefore = 0;
        double bookValBefore = 0.0;
        if (targetBefore != null) {
            qtyBefore = targetBefore.getQuantity();
            bookValBefore = targetBefore.getBookVal();
        }

        

        String expected = expectedOutcome(symbolBlock, qtyBlock, priceBlock, countBlock, matchBlock,qtyBefore);

        switch (expected) {
            case "EMPTY":
                String emptyResult = assertDoesNotThrow(() -> Portfolio.sell(symbol, quantity, price));
                assertNotNull(emptyResult);
                assertEquals(0, Portfolio.investments.size());
                break;
            case "Null Pointer Exception":
                assertThrows(NullPointerException.class,() -> Portfolio.sell(symbol, quantity, price));
                break;
            case "Illegal Argument":
                assertThrows(IllegalArgumentException.class,() -> Portfolio.sell(symbol, quantity, price));
                break;
            case "OK":
                String result = assertDoesNotThrow(() -> Portfolio.sell(symbol, quantity, price));
                assertNotNull(result);
                if ("Zero".equals(matchBlock)) {
                    assertEquals(sizeBefore, Portfolio.investments.size());
                } else {
                    int soldQty = Integer.parseInt(quantity.trim());
                    if (soldQty == qtyBefore) {
                        assertEquals(sizeBefore - 1, Portfolio.investments.size());
                    } else {
                        assertEquals(sizeBefore, Portfolio.investments.size());
                        assertTrue(targetBefore.getQuantity() < qtyBefore);
                        assertEquals(qtyBefore - soldQty, targetBefore.getQuantity());
                        assertTrue(targetBefore.getBookVal() < bookValBefore);
                    }
                }
                break;
            
        }


    }

    public static String expectedOutcome(
            String symbolFmtBlock,
            String qtyBlock,
            String priceBlock,
            String countBlock,
            String matchBlock,
            int availableQty
    ) {
        if ("Zero".equals(countBlock)) {
            return "EMPTY";
        }

        if ("Null".equals(symbolFmtBlock)) {
            return "Null Pointer Exception";
        }

        boolean invalidSymbol = "Empty".equals(symbolFmtBlock)|| "SpaceInSym".equals(symbolFmtBlock);

        if (invalidSymbol) {
            return "Illegal Argument";
        }

        if ("Zero".equals(matchBlock)) {
            return "OK";
        }

        boolean validQtyFormat = "PosInt".equals(qtyBlock)|| "LeadTrailWS".equals(qtyBlock);

        boolean validPriceFormat = "PosDouble".equals(priceBlock)|| "PosInt".equals(priceBlock)|| "LeadTrailWS".equals(priceBlock)|| "MoreThan2DP".equals(priceBlock);

        if (!validQtyFormat || !validPriceFormat) {
            return "Illegal Argument";
        }

        int parsedQty = Integer.parseInt(Blocks.quantity(qtyBlock).trim());
        if (parsedQty > availableQty) {
            return "Illegal Argument";
        }

        return "OK";
    }

    
}
