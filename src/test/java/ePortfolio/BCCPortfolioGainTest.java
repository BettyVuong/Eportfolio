package ePortfolio;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;

public class BCCPortfolioGainTest {
    @BeforeEach
    void setUp() {
        Fixtures.reset();
    }

    @ParameterizedTest(name = "BCC gain #{index}: c5 = {0} c7 = {1}")
    @CsvFileSource(resources = "/bcc/gain_bcc.csv", delimiter = ',', numLinesToSkip = 1)
    void gain_pairwise(
        String c5,
        String c7
    ){
        GainOracle.execute(c5, c7);   
    }
}
