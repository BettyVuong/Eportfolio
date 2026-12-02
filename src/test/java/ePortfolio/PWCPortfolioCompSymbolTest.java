package ePortfolio;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.CsvFileSource;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;


public class PWCPortfolioCompSymbolTest {
    @BeforeEach
    void setUp() {
        Fixtures.reset();
    }

    @ParameterizedTest(name = "PWC compSymbol #{index}: C2={0} | C7={1} | C12={2} | C13={3}")
    @CsvFileSource(resources = "/pwc/compSymbol_pwc.csv", delimiter = ',', numLinesToSkip = 7)
    void testCompSymbol(String c2, String c7, String c12, String c13) {
        CompSymbolOracle.execute(c2, c7, c12, c13);
    }
}
