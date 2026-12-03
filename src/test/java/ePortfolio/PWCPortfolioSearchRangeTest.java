package ePortfolio;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;

class PWCPortfolioSearchRangeTest {

    @BeforeEach
    void setUp() {
        Fixtures.reset();
    }

    @ParameterizedTest(name = "PWC searchRange #{index}: c5 = {0}, c6 = {1}, c7 = {2}")
    @CsvFileSource(resources = "/pwc/searchRange_pwc.csv", delimiter = ',', numLinesToSkip = 1)
    void searchRange_pairwise(String c5, String c6, String c7) {
        SearchRangeOracle.execute(c5, c6, c7);
    }
}