package ePortfolio;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;
public class PWCPortfolioValidQuant {
    @BeforeEach
    void setUp() {
        Fixtures.reset();
    }

    @ParameterizedTest(name = "PWC validQuant #{index}: c2 = {0}, c4 = {1}, c7 = {2}")
    @CsvFileSource(resources = "/pwc/valid_quant_pwc.csv", delimiter = ',', numLinesToSkip = 1)
    void validQuant_pairwise(
        String c2, 
        String c4, 
        String c7) {
        ValidQuantOracle.execute(c2, c4, c7);
    }
}
