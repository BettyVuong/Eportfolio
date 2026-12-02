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
        String nameBlock,
        String lowBlock,
        String highBlock,
        String countBlock,
        String matchBlock,
        String locationBlock
    ){
        Fixtures.forState(countBlock, matchBlock);
        int sizeBefore = Portfolio.investments.size();

        String keyword = Blocks.keyword(keywordBlock);
        String minPrice = Blocks.minPrice(minPriceBlock);
        String maxPrice = Blocks.maxPrice(maxPriceBlock);

        String expected = expectedOutcome(
                keywordBlock, minPriceBlock, maxPriceBlock, countBlock, matchBlock
        );

        switch (expected) {
            case "EMPTY":
                String emptyResult = assertDoesNotThrow(
                        () -> Portfolio.search(keyword, minPrice, maxPrice)
                );
                assertNotNull(emptyResult);
                assertEquals(0, Portfolio.investments.size());
                break;
            case "Null Pointer Exception":
                assertThrows(
                        NullPointerException.class,
                        () -> Portfolio.search(keyword, minPrice, maxPrice)
                );
                break;
            case "Illegal Argument":
                assertThrows(
                        IllegalArgumentException.class,
                        () -> Portfolio.search(keyword, minPrice, maxPrice)
                );
                break;
            case "OK":
                String result = assertDoesNotThrow(
                        () -> Portfolio.search(keyword, minPrice, maxPrice)
                );
                assertNotNull(result);
                assertEquals(sizeBefore, Portfolio.investments.size());
                if ("OneWord".equals(keywordBlock) || "OneWordLeadTrailWS".equals(keywordBlock)) {
                    if ("One".equals(countBlock) || "MoreThanOne".equals(countBlock)) {
                        assertFalse(result.isBlank());
                    }
                }
                break;
        }


        
    }

    private static boolean isValidBoundBlock(String block) {
        if (block == null || block.isEmpty()) {
            return true;
        }
        switch (block) {
            case "PosDouble":
            case "PosInt":
            case "MoreThan2DP":
            case "DoubleWithWS":
                return true;
            default:
                return false;
        }
    }

    public static String expectedOutcome(
            String keywordBlock,
            String minPriceBlock,
            String maxPriceBlock,
            String countBlock,
            String matchBlock
    ) {
        if ("Zero".equals(countBlock)) {
            return "EMPTY";
        }

        if ("Null".equals(keywordBlock)) {
            return "Null Pointer Exception";
        }

        boolean validKeyword = "Empty".equals(keywordBlock)|| "OneWord".equals(keywordBlock)|| "MultiWord".equals(keywordBlock)|| "SpacesOnly".equals(keywordBlock)|| "MultiWordLeadTrailWS".equals(keywordBlock)|| "OneWordLeadTrailWS".equals(keywordBlock);

        if (!validKeyword) {
            return "Illegal Argument";
        }

        if (!isValidBoundBlock(minPriceBlock) || !isValidBoundBlock(maxPriceBlock)) {
            return "Illegal Argument";
        }

        return "OK";
    }
    

}
