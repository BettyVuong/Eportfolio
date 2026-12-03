package ePortfolio;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;

class BCCPortfolioSearchRangeTest {
    @BeforeEach
    void setUp(){
        Fixtures.reset();
    }

    @ParameterizedTest (name = "BCC searchRange #{index}: C5={0} | C6={1} | C7={2}")
    @CsvFileSource(resources = "/bcc/searchRange_bcc.csv", numLinesToSkip = 1)
    void testSearchRange(String c5, String c6, String c7) {
        SearchRangeOracle.execute(c5, c6, c7);
    }
}
