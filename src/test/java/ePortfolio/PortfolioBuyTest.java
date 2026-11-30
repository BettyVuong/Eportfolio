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
//pruned a bunch of infeasible rows row the number of investments was 1 but matched more than one investment
// could still prune more where there are zero investments but one or more matches
class PortfolioBuyTest {

    @BeforeEach
    void resetState() {
        Portfolio.investments.clear();
        Portfolio.keyWords.clear();
        Portfolio.totalGainStr = "";
    }

    @ParameterizedTest(name = "[TC {0}] C1={1} | C2={2} | C4={4} | C5={5} | C7={6} | C12={7}")
    @CsvFileSource(resources = "/buy_pwc.tsv", delimiter = '\t')
    void buy_pairwise(
            String tc,
            String typeBlock,
            String symbolBlock,
            String nameBlock,
            String qtyBlock,
            String priceBlock,
            String countBlock,
            String matchBlock
    ) {

        seedPortfolio(countBlock, matchBlock);

        String type = mapType(typeBlock);
        String symbol = mapSymbol(symbolBlock);
        String name = mapName(nameBlock);
        String quantity = mapQuantity(qtyBlock);
        String price = mapPrice(priceBlock);

        if ("Null".equals(symbolBlock)) {
            assertThrows(
                    NullPointerException.class,
                    () -> Portfolio.buy(type, symbol, name, quantity, price),
                    () -> "Expected NullPointerException for TC " + tc
            );
        } else if (expectsIllegalArgument(symbolBlock, qtyBlock, priceBlock)) {
            assertThrows(
                    IllegalArgumentException.class,
                    () -> Portfolio.buy(type, symbol, name, quantity, price),
                    () -> "Expected IllegalArgumentException for TC " + tc
            );
        } else {
            String result = assertDoesNotThrow(
                    () -> Portfolio.buy(type, symbol, name, quantity, price),
                    () -> "Unexpected exception for TC " + tc
            );
            assertNotNull(result, "Expected non-null return message for TC " + tc);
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

    public static String mapType(String block){
        switch(block){
            case "Stock":
                return "Stock";
            case "Mutual Fund":
                return "Mutual Fund";
            case "Other":
                return "Bond";
            default:
                throw new IllegalArgumentException("Unknown C1 block: " + block);
        }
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

    public static String mapName(String block){
        switch (block){
            case "Empty":
                return "";
            case "Spaces only":
                return "   ";
            case "One word":
                return "Apple";
            case "Multiple words":
                return "Google inc.";
            case "One word trailing or leading whitespace":
                return "   Spotify ";
            case "Multiple words with trailing or leading space":
                return " Amazon inc. ";
            default:
                throw new IllegalArgumentException("Unknown C3 block: " + block);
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

    public static boolean expectsIllegalArgument(
          //  String typeBlock,
            String symbolBlock,
            String qtyBlock,
            String priceBlock
    ) {
       // boolean invalidType = "Other".equals(typeBlock);
        boolean invalidSymbol = "Empty".equals(symbolBlock)
                || "Whitespace in symbol".equals(symbolBlock);
        boolean invalidQty = !("Positive integer".equals(qtyBlock)
                || "Integer with whitespace".equals(qtyBlock));
        boolean invalidPrice = !("Positive double".equals(priceBlock)
                || "Positive integer".equals(priceBlock)
                || "Double with whitespace".equals(priceBlock))
                || "Too large (infinity)".equals(priceBlock)
                || "NaN".equals(priceBlock);

        return  invalidSymbol || invalidQty || invalidPrice;
    }


}



