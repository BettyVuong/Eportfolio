package ePortfolio;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;

import static org.junit.jupiter.api.Assertions.*;


public class PWCPortfolioGainTest {
    @BeforeEach
    void resetState() {
        Portfolio.investments.clear();
        Portfolio.keyWords.clear();
        Portfolio.totalGainStr = "";
    }

    @ParameterizedTest(name = "[{index}] C7={0} | C5={1}")
    @CsvFileSource(resources = "/sell_pwc.csv", delimiter = ',')
    void gain_pairwise(
        String priceBlock,
        String countBlock
    ){
        seedPortfolio(countBlock, seededTypeBlock, matchBlock);

        String price = mapPrice(priceBlock);

        String expected = expectedOutcome(priceBlock, countBlock);

        switch(expected){
            
        }


    }

    public static String expectedOutcome(String priceBlock, String countBlock){
        if ("Zero".equals(countBlock)) {
        return "EMPTY";
        }

        if (!isValidPriceBlock(priceBlock)) {
            return "Illegal Argument";
        }

        return "OK";


        return "OK";
    }

    public static String mapPrice(String block){
        switch (block){
            case "Empty":
                return "";
            case "Positive double":
                return "2.0";
            case "Negative double":
                return "-7.0";
            case "Positive integer":
                return "11";
            case "Zero":
                return "0";
            case "Non-numeric":
                return "J";
            case "Too large (infinity)": //double check this one but for now
                return "Infinity";
            case "NaN":
                return "NaN";
            case "Double with whitespace":
                return "  2.0";
            case "More than 2 decimal places":
                return "1.23456";
            default:
                throw new IllegalArgumentException("Unknown C5 block: " + block);

        }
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
