package ePortfolio;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;

class PWCPortfolioRangeValidTest {

    @BeforeEach
    void setUp() {
        Fixtures.reset();
    }

    @ParameterizedTest(name = "PWC rangeValid #{index}: c8 = {0}, c9 = {1}")
    @CsvFileSource(resources = "/pwc/rangeValid_pwc.csv", delimiter = ',', numLinesToSkip = 1)
    void rangeValid_pairwise(String c8, String c9) {
        RangeValidOracle.execute(c8, c9);
    }
}