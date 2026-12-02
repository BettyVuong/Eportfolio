package ePortfolio;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.CsvFileSource;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;


class PWCPortfolioBuyTest {

    @BeforeEach
    void setUp() {
        Fixtures.reset();
    }

    @ParameterizedTest(name = "PWC buy #{index}: {0} {1} {2} {3} {4} {5} {6}")
    @CsvFileSource(resources = "/pwc/buy_pwc.csv", delimiter = ',', numLinesToSkip = 7)
    void buy_pairwise(
            // All of the blocks from the IDM
            String typeBlock, // Investment type
            String symbolBlock, // Investment symbol
            String nameBlock, // Full investment name
            String qtyBlock, // Quantity purchased
            String priceBlock, // Price / unit
            String countBlock, // Current investments
            String matchBlock // If the investment exists
    ) {

        // Set up the portfolio
        Fixtures.forState(countBlock, matchBlock);
        int sizeBefore = Portfolio.investments.size();

        // Map all of the values from their block String valeues from IDM table
        String baseSymbol = Blocks.targetSymbol(matchBlock, "First");
        String symbol = Blocks.formatSymbol(symbolBlock, baseSymbol);
        String type = Blocks.type(typeBlock);
        String name = Blocks.name(nameBlock);
        String quantity = Blocks.quantity(qtyBlock);
        String price = Blocks.price(priceBlock);


        // Find expected outcome for the combination for that TC
        String expected = expectedOutcome( typeBlock, symbolBlock, nameBlock, qtyBlock, priceBlock, countBlock, matchBlock);

        switch (expected) {
            case "Null Pointer Exception":
                assertThrows(
                        NullPointerException.class,
                        () -> Portfolio.buy(type, symbol, name, quantity, price)
                );
                break;
            case "Illegal Argument":
                assertThrows(
                        IllegalArgumentException.class,
                        () -> Portfolio.buy(type, symbol, name, quantity, price)
                );
                break;
            case "OK":
                String result = assertDoesNotThrow(
                        () -> Portfolio.buy(type, symbol, name, quantity, price)
                );
                assertNotNull(result);
                if ("Zero".equals(matchBlock)) { // should be for PIT mutation testing
                    assertEquals(sizeBefore + 1, Portfolio.investments.size());
                    Investment added = Portfolio.investments.get(Portfolio.investments.size() - 1);
                    assertEquals(baseSymbol, added.getSymbol());
                    assertTrue(added.getQuantity() > 0);
                    assertTrue(added.getPrice() > 0.0);
                    assertTrue(added.getBookVal() > 0.0);
                } else {
                    assertEquals(sizeBefore, Portfolio.investments.size());
                    Investment matched = Portfolio.investments.stream()
                            .filter(inv -> inv.getSymbol().equalsIgnoreCase(baseSymbol))
                            .findFirst()
                            .orElseThrow();
                    assertTrue(matched.getQuantity() > 0);
                    assertTrue(matched.getBookVal() > 0.0);
                }
                break;
        }
            
       
    }

    
    // Gets the block values for a TC and gives the expected outcome based on that combination
    public static String expectedOutcome(
            String typeBlock,
            String symbolBlock,
            String nameBlock,
            String qtyBlock,
            String priceBlock,
            String countBlock,
            String matchBlock
    ) {
        // If a null value is used should return a null pointer exception
        if ("Null".equals(symbolBlock)) {
            return "Null Pointer Exception";
        }

        // Any mutual fund or stock should havea symbol and will not have spaces within it
        boolean invalidSymbol = "Empty".equals(symbolBlock)|| "SpaceInSym".equals(symbolBlock) || "InnerWS".equals(symbolBlock);
        if (invalidSymbol){
            return "Illegal Argument";
        }

        // to match portfolio behaviour where buy would return early
        // for non stock invest
        boolean isExistingNonStock = !"Stock".equals(typeBlock)
        && ("One".equals(matchBlock) || "MoreThanOne".equals(matchBlock));
        if (isExistingNonStock) {
            return "OK";
        }

        boolean invalidName = "Empty".equals(nameBlock) || "SpacesOnly".equals(nameBlock);
        boolean invalidQty = !("PosInt".equals(qtyBlock));

        boolean invalidPrice = !("PosDouble".equals(priceBlock)|| "PosInt".equals(priceBlock)|| "LeadTrailWS".equals(priceBlock)|| "MoreThan2DP".equals(priceBlock));

        if (invalidQty || invalidPrice) {
            return "Illegal Argument";
        }

        return "OK";
    }



}



