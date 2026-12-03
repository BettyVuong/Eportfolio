package ePortfolio;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;

class PWCPortfolioReduceHashMapTest {

    @BeforeEach
    void setUp() {
        Fixtures.reset();
    }

    @ParameterizedTest(name = "PWC reduceHashMap #{index}: c6 = {0}, c7 = {1}")
    @CsvFileSource(resources = "/pwc/reduceHashMap_pwc.csv", delimiter = ',', numLinesToSkip = 1)
    void reduceHashMap_pairwise(String c6, String c7) {
        ReduceHashMapOracle.execute(c6, c7);
    }
}