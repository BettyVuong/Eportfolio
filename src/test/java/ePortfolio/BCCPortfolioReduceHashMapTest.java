package ePortfolio;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;

class BCCPortfolioReduceHashMapTest {

    @BeforeEach
    void setUp(){
        Fixtures.reset();
    }

    @ParameterizedTest(name = "BCC reduceHashMap #{index}: C6={0} | C7={1}")
    @CsvFileSource(resources = "/bcc/reduceHashMap_bcc.csv", numLinesToSkip = 1)
    void testReduceHashMap(String c6, String c7) {
        ReduceHashMapOracle.execute(c6, c7);
    }
    
}
