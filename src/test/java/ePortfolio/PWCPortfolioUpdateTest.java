package ePortfolio;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;

import static org.junit.jupiter.api.Assertions.*;


public class PWCPortfolioUpdateTest {
    @BeforeEach
    void setUp() {
        Fixtures.reset();
    }

    @ParameterizedTest(name = "PWC update #{index}: {0} {1} {2}")
    @CsvFileSource(resources = "/pwc/update_pwc.csv", delimiter = ',', numLinesToSkip = 1)
    void updatePairwise(
        String c5,
        String c6,
        String c7
    ){
        UpdateOracle.execute(c5, c6, c7);
    }
}
