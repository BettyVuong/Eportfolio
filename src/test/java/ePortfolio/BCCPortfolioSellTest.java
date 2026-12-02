package ePortfolio;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;



public class BCCPortfolioSellTest {
     @BeforeEach
    void setUp() {
        Fixtures.reset();
    }

    @ParameterizedTest(name = "BCC sell #{index}: {0} {1} {2} {3} {4} {5}")
    @CsvFileSource(resources = "/bcc/sell_bcc.csv", delimiter = ',', numLinesToSkip = 1)
    void sell_pairwise(
            String c2,
            String c4,
            String c5,
            String c7,
            String c12,
            String c13
    ) {
        SellOracle.execute(c2, c4, c5, c7, c12, c13);
    }
}
