package ePortfolio;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;

class PWCPortfolioSearchTest {
    @BeforeEach
    void setUp() {
        Fixtures.reset();
    }

    @ParameterizedTest(name = "PWC search #{index}: {0} {1} {2} {3} {4}")
    @CsvFileSource(resources = "/pwc/search_pwc.csv", delimiter = ',', numLinesToSkip = 1)
    void search_pairwise(
        String c2,
        String c11, // The original function calls it keywords but functions as a name characteristic
        String c8,
        String c9,
        String c7,
        String c12,
        String c13
    ){
        SearchOracle.execute(c2, c11, c8, c9, c7, c12, c13);
    }
}
