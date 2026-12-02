package ePortfolio;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;

class PWCPortfolioBuyTest {

    @BeforeEach
    void setUp() {
        Fixtures.reset();
    }

    @ParameterizedTest(name = "PWC buy #{index}: {0} {1} {2} {3} {4} {5} {6}")
    @CsvFileSource(resources = "/pwc/buy_pwc.csv", delimiter = ',', numLinesToSkip = 1)
    void buy_pairwise(
            // All of the blocks from the IDM
            String c1, // Investment type
            String c2, // Investment symbol
            String c3, // Full investment name
            String c4, // Quantity purchased
            String c5, // Price / unit
            String c7, // Current investments
            String c12 // num of investments matching the symbol
    ) {
        BuyOracle.execute(c1, c2, c3, c4, c5, c7, c12);
    }

}



