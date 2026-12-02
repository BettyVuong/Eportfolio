package ePortfolio;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;

import static org.junit.jupiter.api.Assertions.*;


public class PWCPortfolioUpdateTest {
    @BeforeEach
    void setUp() {
        Fixtures.reset();
    }

    @ParameterizedTest(name = "PWC update #{index}: {0} {1} {2}")
    @CsvFileSource(resources = "/pwc/update_pwc.csv", delimiter = ',', numLinesToSkip = 7)
    void updatePairwise(
        String priceBlock,
        String indexBlock,
        String countBlock
    ){
        Fixtures.forState(countBlock, "First");
        int sizeBefore = Portfolio.investments.size();

        int index = Blocks.index(indexBlock);

        String mappedPrice = Blocks.price(priceBlock);



        Investment targetBefore = null;
        double oldPrice = 0.0;
        double oldBookVal = 0.0;
        if (index >= 0 && index < sizeBefore) {
            targetBefore = Portfolio.investments.get(index);
            oldPrice = targetBefore.getPrice();
            oldBookVal = targetBefore.getBookVal();
        }

        Portfolio portfolio = new Portfolio();
        String expected = expectedOutcome(index,sizeBefore,priceBlock);

        switch(expected){
            case "Index Out Of Bounds":
                assertThrows(IndexOutOfBoundsException.class,() -> portfolio.update(mappedPrice, index));
                break;
            case "Illegal Argument":
                assertThrows(IllegalArgumentException.class,() -> portfolio.update(mappedPrice, index));
                break;
            case "OK":
                String result = assertDoesNotThrow(() -> portfolio.update(mappedPrice, index));
                assertNotNull(result);
                assertEquals(sizeBefore, portfolio.investments.size());
                assertNotNull(targetBefore);
                if (!Double.isNaN(targetBefore.getPrice())) {
                    assertTrue(targetBefore.getPrice() > 0.0);
                }                
                // if (targetBefore.getPrice() != oldPrice) {
                //     assertNotEquals(oldBookVal, targetBefore.getBookVal());
                // }
                break;
        
           
        }

    }

    

    

    public static String expectedOutcome(int index, int existingCount, String priceBlock) {
        if (existingCount == 0 || index < 0 || index >= existingCount) {
            return "Index Out Of Bounds";
        }

        boolean throwsInPriceInput = "Empty".equals(priceBlock)|| "NonNumeric".equals(priceBlock);
        if (throwsInPriceInput) {
            return "Illegal Argument";
        }

        boolean throwsInSetPrice = "NegDouble".equals(priceBlock)|| "Zero".equals(priceBlock);
        if (throwsInSetPrice) {
            return "Illegal Argument";
        }

        boolean validPrice = "PosDouble".equals(priceBlock)|| "PosInt".equals(priceBlock)|| "DoubleWithWS".equals(priceBlock)|| "MoreThan2DP".equals(priceBlock);

        // if (!validPrice) {
        //     return "Illegal Argument";
        // }

        return "OK";
    }


}
