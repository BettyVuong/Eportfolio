package ePortfolio;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;




public class PWCPortfolioGainTest {
    @BeforeEach
    void setUp() {
        Fixtures.reset();
    }

    @ParameterizedTest(name = "PWC gain #{index}: c5 = {0} c7 = {1}")
    @CsvFileSource(resources = "/pwc/gain_pwc.csv", delimiter = ',', numLinesToSkip = 1)
    void gain_pairwise(
        String c5,
        String c7
    ){
        GainOracle.execute(c5, c7);   
    }

}
