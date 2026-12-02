package ePortfolio;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;

class BCCPortfolioValidQuantTest {
    @BeforeEach
    void setUp(){
        Fixtures.reset();
    }

    @ParameterizedTest(name = "BCC validQuant #{index}: C2={0} | C4={1} | C7={2}")
    @CsvFileSource(resources = "/bcc/validQuant_bcc.csv", numLinesToSkip = 1)
    void testValidQuant(String c2, String c4, String c7) {
        ValidQuantOracle.execute(c2, c4, c7);
    }
}
