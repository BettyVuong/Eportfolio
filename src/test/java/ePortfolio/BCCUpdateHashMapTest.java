package ePortfolio;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;

public class BCCUpdateHashMapTest{

    @BeforeEach
    void setUp(){
        Fixtures.reset();
    }

    @ParameterizedTest(name = "BCC updateHashMap #{index}: C6={0} | C7={1}")
    @CsvFileSource(resources = "/bcc/updateHashMap_bcc.csv", numLinesToSkip = 1)
    void testUpdateHashMap(String c6, String c7) {
        UpdateHashMapOracle.execute(c6, c7);
    }
    
}

