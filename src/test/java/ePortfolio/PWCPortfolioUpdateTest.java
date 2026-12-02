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

    @ParameterizedTest(name = "PWC update #{index}: {0} {1} {2} {3}")
    @CsvFileSource(resources = "/pwc/update_pwc.csv", delimiter = ',', numLinesToSkip = 7)
    void updatePairwise(
        String priceBlock,
        String indexBlock,
        String countBlock,
        String matchBlock
    ){
        Fixtures.forState(countBlock, matchBlock);
        int sizeBefore = Portfolio.investments.size();

        Blocks.index(indexBlock);

        String mappedPrice = Blocks.price(priceBlock);
        int targetIndex = mapUpdateIndex(indexBlock, sizeBefore);



        Investment targetBefore = null;
        double oldPrice = 0.0;
        double oldBookVal = 0.0;
        if (targetIndex >= 0 && targetIndex < sizeBefore) {
            targetBefore = Portfolio.investments.get(targetIndex);
            oldPrice = targetBefore.getPrice();
            oldBookVal = targetBefore.getBookVal();
        }

       

        switch(expected){
            case "Index Out Of Bounds":
                assertThrows(
                        IndexOutOfBoundsException.class,
                        () -> Portfolio.update(mappedPrice, targetIndex)
                );
                break;
            case "Illegal Argument":
                assertThrows(
                        IllegalArgumentException.class,
                        () -> Portfolio.update(mappedPrice, targetIndex)
                );
                break;
            case "OK":
                String result = assertDoesNotThrow(
                        () -> Portfolio.update(mappedPrice, targetIndex)
                );
                assertNotNull(result);
                assertEquals(sizeBefore, Portfolio.investments.size());
                assertNotNull(targetBefore);
                assertTrue(targetBefore.getPrice() > 0.0);
                if (targetBefore.getPrice() != oldPrice) {
                    assertNotEquals(oldBookVal, targetBefore.getBookVal());
                }
                break;
        
           
        }

    }

    

    

    public static String expectedOutcome(int index, int existingCount, String priceBlock) {
        if (existingCount == 0 || index < 0 || index >= existingCount) {
            return "Index Out Of Bounds";
        }

        boolean validPrice = "PosDouble".equals(priceBlock)|| "PosInt".equals(priceBlock)|| "LeadTrailWS".equals(priceBlock)|| "MoreThan2DP".equals(priceBlock);

        if (!validPrice) {
            return "Illegal Argument";
        }

        return "OK";
    }


}
