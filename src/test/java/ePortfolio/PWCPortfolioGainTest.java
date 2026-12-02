package ePortfolio;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;

import static org.junit.jupiter.api.Assertions.*;


public class PWCPortfolioGainTest {
    @BeforeEach
    void setUp() {
        Fixtures.reset();
    }


    @ParameterizedTest(name = "PWC gain #{index}: {0} {1}")
    @CsvFileSource(resources = "/pwc/gain_pwc.csv", delimiter = ',', numLinesToSkip = 7)
    void gain_pairwise(
        String priceBlock,
        String countBlock
    ){
        Fixtures.forState(countBlock, matchBlock);
        int sizeBefore = Portfolio.investments.size();

        double expectedGainTotal = 0.0;
        for (Investment inv : Portfolio.investments) {
            double marketValue = inv.getQuantity() * inv.getPrice();
            if (inv instanceof Stock) {
                marketValue = marketValue - Fixtures.STOCK_COMMISSION;
            }
            expectedGainTotal = expectedGainTotal + (marketValue - inv.getBookVal());
        }

        String expected = expectedOutcome(countBlock, matchBlock);

        
        switch(expected){
            case "EMPTY":
                String emptyResult = assertDoesNotThrow(() -> Portfolio.getGain());
                assertNotNull(emptyResult);
                assertEquals(0, Portfolio.investments.size());
                break;
            case "Illegal Argument":
                assertThrows(
                        IllegalArgumentException.class,
                        () -> Portfolio.getGain()
                );
                break;
            case "OK":
                String result = assertDoesNotThrow(() -> Portfolio.getGain());
                assertNotNull(result);
                assertEquals(sizeBefore, Portfolio.investments.size());
                assertFalse(result.isBlank());
                if (expectedGainTotal > 0.0) {
                    assertNotEquals("0.00", result.trim());
                }
                break;
        }


    }

    public static String expectedOutcome(String priceBlock, String countBlock){
        if ("Zero".equals(countBlock)) {
            return "EMPTY";
        }
        return "OK";
    }

}
