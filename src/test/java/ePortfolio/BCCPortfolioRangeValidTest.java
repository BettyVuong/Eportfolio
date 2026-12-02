package ePortfolio;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;

class BCCPortfolioRangeValidTest {

    @BeforeEach
    void setUp(){
        Fixtures.reset();
    }

    @ParameterizedTest(name = "BCC rangeValid #{index}: C8={0} | C9={1}")
    @CsvFileSource(resources = "/bcc/rangeValid_bcc.csv", numLinesToSkip = 1)
    void testRangeValid(String c8, String c9) {
        RangeValidOracle.execute(c8, c9);
    }

}