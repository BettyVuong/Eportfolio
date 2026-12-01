package ePortfolio;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;

import static org.junit.jupiter.api.Assertions.*;

public class PWCPortfolioSellTest {
    @BeforeEach
    void resetState() {
        Portfolio.investments.clear();
        Portfolio.keyWords.clear();
        Portfolio.totalGainStr = "";
    }

    @ParameterizedTest(name = "[{index}] C2={0} | C4={1} | C5={2} | C7={3} | C8={4} | C12={5}")
    @CsvFileSource(resources = "/sell_pwc.csv", delimiter = ',')
    void sell_pairwise(
            String symbolBlock,
            String qtyBlock,
            String priceBlock,
            String countBlock,
            String seededTypeBlock,
            String matchBlock
    ) {
        seedPortfolio(countBlock, seededTypeBlock, matchBlock);

        String symbol = mapSymbol(symbolBlock);
        String quantity = mapQuantity(qtyBlock);
        String price = mapPrice(priceBlock);

        String expected = expectedOutcome(symbolBlock, qtyBlock, priceBlock, countBlock, matchBlock);

        switch (expected) {
            case "EMPTY":
                String emptyResult = assertDoesNotThrow(() -> Portfolio.sell(symbol, quantity, price));
                assertNotNull(emptyResult);
                break;
            case "Null Pointer Exception":
                assertThrows(NullPointerException.class,() -> Portfolio.sell(symbol, quantity, price));
                break;
            case "Illegal Argument":
                assertThrows(IllegalArgumentException.class,() -> Portfolio.sell(symbol, quantity, price));
                break;
            case "OK":
                String result = assertDoesNotThrow(() -> Portfolio.sell(symbol, quantity, price));
                assertNotNull(result);
                break;
        }


    }

    

    // Sets up portfolio based on the TC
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


    public static String expectedOutcome(
        String symbolBlock,
        String qtyBlock,
        String priceBlock,
        String countBlock,
        String matchBlock
    ){
        if ("Zero".equals(countBlock)){
            return "Empty";
        }

        if ("Null".equals(symbolBlock)) {
            return "Null Pointer Exception";
        }

        boolean invalidSymbol = "Empty".equals(symbolBlock) || "Whitespace in symbol".equals(symbolBlock);

        if (invalidSymbol) {
            return "Illegal Argument";
        }

        if ("Zero".equals(matchBlock)) {
            return "OK";
        }

        boolean invalidQty = !("Positive integer".equals(qtyBlock) || "Integer with whitespace".equals(qtyBlock));

        boolean invalidPrice = !("Positive double".equals(priceBlock) || "Positive integer".equals(priceBlock) || "Double with whitespace".equals(priceBlock) || "More than 2 decimal places".equals(priceBlock));

        if (invalidQty || invalidPrice) {
            return "Illegal Argument";
        }

        return "OK";
    }

    public static String mapSymbol(String block){
         switch(block){
            case "Empty":
                return "";
            case "Null":
                return null;
            case "Leading or trailing whitespace":
                return "  AAPL  ";
            case "Whitespace in symbol":
                return "AA PL";
            default:
                throw new IllegalArgumentException("Unknown C2 block: " + block);
        }
    }

    public static String mapQuantity(String block){
        switch (block){
            case "Empty":
                return "";
            case "Positive integer":
                return "2";
            case "Negative integer":
                return "-3";
            case "Zero":
                return "0";
            case "Decimal":
                return "19.0";
            case "Non-numeric":
                return "J";
            case "Integer with whitespace":
                return "    2  ";
            case "Integer overflow":
                return "2147483649";
            default:
                throw new IllegalArgumentException("Unknown C4 block: " + block);
        }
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

    
}
