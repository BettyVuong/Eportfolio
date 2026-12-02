package ePortfolio;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;

import static org.junit.jupiter.api.Assertions.*;

public class PWCPortfolioSearchTest {
    @BeforeEach
    void setUp() {
        Fixtures.reset();
    }

    @ParameterizedTest(name = "PWC search #{index}: {0} {1} {2} {3} {4}")
    @CsvFileSource(resources = "/pwc/search_pwc.csv", delimiter = ',', numLinesToSkip = 7)
    void search_pairwise(
        String symbolBlock,
        String keywordBlock, // The original function calls it keywords but functions as a name characteristic
        String minPriceBlock,
        String maxPriceBlock,
        String countBlock,
        String matchBlock,
        String locationBlock
    ){
        Fixtures.forState(countBlock, matchBlock);
        int sizeBefore = Portfolio.investments.size();

        String symbol = Blocks.formatSymbol(symbolBlock,"AAPL");// Double check this call
        String keyword = Blocks.keyword(keywordBlock);
        String minPrice = Blocks.minPrice(minPriceBlock);
        String maxPrice = Blocks.maxPrice(maxPriceBlock);

        String expected = expectedOutcome(symbolBlock,keywordBlock, minPriceBlock, maxPriceBlock, countBlock, matchBlock);

        switch (expected) {
            case "EMPTY":
                String emptyResult = assertDoesNotThrow(
                        () -> Portfolio.search(symbol,keyword, minPrice, maxPrice)
                );
                assertNotNull(emptyResult);
                assertEquals(0, Portfolio.investments.size());
                break;
            case "Null Pointer Exception":
                assertThrows(
                        NullPointerException.class,
                        () -> Portfolio.search(symbol,keyword, minPrice, maxPrice)
                );
                break;
            case "Illegal Argument":
                assertThrows(IllegalArgumentException.class,() -> Portfolio.search(symbol, keyword, minPrice, maxPrice));
                break;
            case "OK":
                String result = assertDoesNotThrow(
                        () -> Portfolio.search(symbol,keyword, minPrice, maxPrice)
                );
                assertNotNull(result);
                assertEquals(sizeBefore, Portfolio.investments.size());
                // if ("OneWord".equals(keywordBlock) || "OneWordLeadTrailWS".equals(keywordBlock)) {
                //     if ("One".equals(countBlock) || "MoreThanOne".equals(countBlock)) {
                //         assertFalse(result.isBlank());
                //     }
                // }
                break;
        }


        
    }

    private static boolean isValidBoundBlock(String block) {
        if (block == null || block.isEmpty() || "Empty".equals(block)) {
            return true;
        }
        switch (block) {
            case "PosDouble":
            case "PosInt":
            case "MoreThan2DP":
            case "DoubleWithWS":
            case "Infinity":
            case "NaN":
                return true;
            default:
                return false;
        }
    }

    public static String expectedOutcome(
            String symbolBlock,
            String keywordBlock,
            String minPriceBlock,
            String maxPriceBlock,
            String countBlock,
            String matchBlock
    ) {

        if ("Null".equals(symbolBlock) || "Null".equals(keywordBlock) || "Null".equals(minPriceBlock)|| "Null".equals(maxPriceBlock)) {
            return "Null Pointer Exception";
        }

        if ("InnerWS".equals(symbolBlock)) {
            return "Illegal Argument";
        }

        boolean minIsInfinity = "Infinity".equals(minPriceBlock);
        boolean maxIsFiniteBound = "PosDouble".equals(maxPriceBlock)
                || "PosInt".equals(maxPriceBlock)
                || "MoreThan2DP".equals(maxPriceBlock)
                || "DoubleWithWS".equals(maxPriceBlock);
        if (minIsInfinity && maxIsFiniteBound) {
            return "Illegal Argument";
        }
    

        boolean validKeyword = "Empty".equals(keywordBlock)|| "OneWord".equals(keywordBlock)|| "MultiWord".equals(keywordBlock)|| "SpacesOnly".equals(keywordBlock)|| "MultiWordLeadTrailWS".equals(keywordBlock)|| "OneWordLeadTrailWS".equals(keywordBlock);

        if (!validKeyword) {
            return "Illegal Argument";
        }
        boolean minEmpty = "Empty".equals(minPriceBlock);
        boolean maxEmpty = "Empty".equals(maxPriceBlock);
        if (minEmpty ^ maxEmpty) {
            return "Illegal Argument";
        }
        

        if (!isValidBoundBlock(minPriceBlock) || !isValidBoundBlock(maxPriceBlock)) {
            return "Illegal Argument";
        }

        if ("Zero".equals(countBlock)) {
            return "EMPTY";
        }

        return "OK";
    }
    

}
