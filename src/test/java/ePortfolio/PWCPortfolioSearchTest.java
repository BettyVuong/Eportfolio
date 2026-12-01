package ePortfolio;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;

import static org.junit.jupiter.api.Assertions.*;

public class PWCPortfolioSearchTest {
    @BeforeEach
    void resetState() {
        Portfolio.investments.clear();
        Portfolio.keyWords.clear();
        Portfolio.totalGainStr = "";
    }

    @ParameterizedTest(name = "[{index}] C2={0} | C3={1} | C8={2} | C9={3} | C7={4} | C12={5} | C13={6}")
    @CsvFileSource(resources = "/search_pwc.csv", delimiter = ',')
    void search_pairwise(
        String symbolBlock,
        String nameBlock,
        String lowBlock,
        String highBlock,
        String countBlock,
        String matchBlock,
        String locationBlock
    ){

        seedPortfolio(countBlock, seededTypeBlock, matchBlock);

        
    }

    public static void seedPortfolio(String countBlock, String matchBlock) {
        int existingCount;
        switch (countBlock) {
            case "Zero":
                existingCount = 0;
                break;
            case "One":
                existingCount = 1;
                break;
            case "More than One":
                existingCount = 2;
                break;
            default:
                 throw new IllegalArgumentException("Unknown C7 block: " + countBlock);
        };

        int matches;
        switch (matchBlock){
            case "Zero":
                matches = 0;
                break;
            case "One":
                matches = 1;
                break;
            case "More than One":
                matches = 2;
                break;
            default:
                throw new IllegalArgumentException("Unknown C12 block: " + matchBlock);
        }

        for (int i = 0; i < existingCount ; i ++){
            String sym;
            if (i < matches){
                sym = "AAPL";
            }else{
                sym = "MSFT" + i;
                
            }
            Stock s = new Stock();
            s.setType("stock");
            s.setSymbol(sym);
            s.setName("Sample " + sym);
            s.setQuantity(10);
            s.setPrice(50.0);
            s.calculateBookVal(10, 50.0);
            Portfolio.investments.add(s);
        }
        return;
    }
}
