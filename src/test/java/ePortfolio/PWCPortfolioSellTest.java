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
        String baseSymbol;
        String pos = posBlock;
        if ("Zero".equals(countBlock) || "Zero".equals(matchBlock) || Portfolio.investments.isEmpty()) {
            baseSymbol = "NOMATCH";
        } else {
            
            if (!"First".equals(posBlock) && !"Middle".equals(posBlock) && !"Last".equals(posBlock) && !"LengthOf1".equals(posBlock)) {
                if (Portfolio.investments.size() == 1) {
                    pos = "LengthOf1";
                } else {
                    pos = "First";
                }
            }
            baseSymbol = Blocks.targetSymbol(matchBlock, pos);
        }
        String symbol = Blocks.formatSymbol(symbolBlock, baseSymbol);
        String quantity = Blocks.quantity(qtyBlock);
        String price = Blocks.price(priceBlock);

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
            boolean matchedTarget = targetBefore != null
                    && symbol != null
                    && symbol.trim().equalsIgnoreCase(targetBefore.getSymbol());
            if ("Zero".equals(matchBlock) || "NA".equals(matchBlock) || !matchedTarget) {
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

        if ("InnerWS".equals(symbolFmtBlock)) {
            return "Illegal Argument";
        }

        if ("Empty".equals(symbolFmtBlock)) {
            return "OK";
        }

        boolean validQty = "PosInt".equals(qtyBlock);
        boolean validPrice = "PosDouble".equals(priceBlock)|| "PosInt".equals(priceBlock)|| "Infinity".equals(priceBlock)|| "MoreThan2DP".equals(priceBlock);

        if (!validQty || !validPrice) {
            return "Illegal Argument";
        }

        if ("Zero".equals(matchBlock) || "NA".equals(matchBlock)) {
            return "OK";
        }

        int parsedQty = Integer.parseInt(Blocks.quantity(qtyBlock).trim());
        if (parsedQty > availableQty) {
            return "Illegal Argument";
        }

        return "OK";
    }

    
}
