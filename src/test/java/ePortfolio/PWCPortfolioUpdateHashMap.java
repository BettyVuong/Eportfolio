package ePortfolio;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;

class PWCUpdateHashMapTest {

    @BeforeEach
    void setUp() {
        Fixtures.reset();
    }

    @ParameterizedTest(name = "PWC updateHashMap #{index}: c11 = {0}, c7 = {1}")
    @CsvFileSource(resources = "/pwc/update_hashmap_pwc.csv", delimiter = ',', numLinesToSkip = 1)
    void updateHashMap_pairwise(String c11, String c7) {
        UpdateHashMapOracle.execute(c11, c7);
    }
}