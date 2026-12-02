package ePortfolio;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;
import org.junit.jupiter.api.Disabled;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class ManualTests {//They all follow pretty much the same idea as the first few
    

    //Input: [“”, “”, “”, “”, “”], [ “”, AAPL, Apple, 2, 1.0], [ Stock, “”, Apple, 2, 1.0], [ Stock, AAPL, “”, 2, 1.0], [ Stock, AAPL, Apple, “”, 1.0], [ Stock, AAPL, Apple, 2, “”]
    // Output: “Input is not valid”
    // @Disabled("Failing baseline test - skipped for PIT run")
    @Test
    void buyEmptyFields(){
        Fixtures.reset();
        // Check each case, input should not be valid in any
        // Double check if the output is a string message or actualy illegal arg
        // should throw illegal arg
        assertThrows(IllegalArgumentException.class, () -> Portfolio.buy("", "", "", "", ""));
        assertThrows(IllegalArgumentException.class, () -> Portfolio.buy("", "AAPL", "Apple", "2", "1.0"));
        assertThrows(IllegalArgumentException.class, () -> Portfolio.buy("Stock", "", "Apple", "2", "1.0"));
        assertThrows(IllegalArgumentException.class, () -> Portfolio.buy("Stock", "AAPL", "", "2", "1.0"));
        assertThrows(IllegalArgumentException.class, () -> Portfolio.buy("Stock", "AAPL", "Apple", "", "1.0"));
        assertThrows(IllegalArgumentException.class, () -> Portfolio.buy("Stock", "AAPL", "Apple", "2", ""));
    }

    //Input: [ Stock, AaPL, Apple, 2, 100.0]
    //Output: “Action completed. AAPL: Apple Quantity: 2 shares Price $100.0 Book Value: $200.0”
    @Test
    void buyMixedCaseSymbol(){
        Fixtures.reset();
        // Run the manual test case and check if it throws an error which it should not
        String result = assertDoesNotThrow(() -> Portfolio.buy("Stock", "AaPL", "Apple", "2", "100.0"));

        // Check if it completed correctly
        assertTrue(result.startsWith("Action completed"));
        // Should have purchased 1 investment
        assertEquals(1, Portfolio.investments.size());

        // Check investment values
        Investment added = Portfolio.investments.get(0);
        assertEquals("AAPL", added.getSymbol());
        assertEquals("Apple", added.getName());
        assertEquals(2, added.getQuantity());
        assertEquals(100.0, added.getPrice(), 1e-6);
        // assertEquals(200.0, added.getBookVal(), 1e-6);
    }


    //Input: [Stock, SSTEX, State Street Bond, 4, 30.0]
    // Output: “This symbol exists, but not for the investment type you are trying to buy. Please enter a valid Symbol”
    // @Disabled("Failing baseline test - skipped for PIT run")
    @Test 
    void buyStockAsMF(){
        Fixtures.reset();

        String result = assertDoesNotThrow(() -> Portfolio.buy("Stock", "SSTEX", "State Street Bond", "4", "30.0"));
        assertTrue(result.startsWith("This symbol exists"));
        assertEquals(1, Portfolio.investments.size());

        // Check investment values
        Investment added = Portfolio.investments.get(0);
        assertEquals("SSTEX", added.getSymbol());
        assertEquals("State Street Bond", added.getName());
        assertEquals(4, added.getQuantity());
        assertEquals(30.0, added.getPrice(), 1e-6);
    }


    // Input: [Stock, NVDA, Nvidia, 10, 100.0]
    // Output: “Action completed. NVDA: Nvidia Quantity: 10 shares Price: $100.0 Book Value: $1000.00”
    @Test
    void buyNewStock(){
        Fixtures.reset();

        String result = assertDoesNotThrow(() -> Portfolio.buy("Stock", "NVDA", "Nvidia", "10", "100.0"));
        assertTrue(result.startsWith("Action completed"));
        assertEquals(1, Portfolio.investments.size());

        // Check investment values
        Investment added = Portfolio.investments.get(0);
        assertEquals("NVDA", added.getSymbol());
        assertEquals("Nvidia", added.getName());
        assertEquals(10, added.getQuantity());
        assertEquals(100.0, added.getPrice(), 1e-6);
        // assertEquals(1000.0, added.getBookVal(), 1e-6);

    }


    // Input: [Stock, NVDA, Nvidia, 10, 105]
    // Output: “Action completed. NVDA: Nvidia Quantity: 10 shares Price: $105.0 Book Value: $1050.00”
    // @Disabled("Failing baseline test - skipped for PIT run")
    @Test
    void buyWithInt(){
        Fixtures.reset();

        String result = assertDoesNotThrow(() -> Portfolio.buy("Stock", "NVDA", "Nvidia", "10", "105"));
        assertTrue(result.startsWith("Action completed"));
        assertEquals(1, Portfolio.investments.size());

        // Check investment values
        Investment added = Portfolio.investments.get(0);
        assertEquals("NVDA", added.getSymbol());
        assertEquals("Nvidia", added.getName());
        assertEquals(10, added.getQuantity());
        assertEquals(100.0, added.getPrice(), 1e-6);
        // assertEquals(1000.0, added.getBookVal(), 1e-6);
        

    }


    // Input: [Stock, NVDA, Nvidia, 10, -100.0]
    // Output: “Price is less than or equal to zero.”
    // @Disabled("Failing baseline test - skipped for PIT run")
    @Test
    void buyNegativePrice(){
        Fixtures.reset();

        String result = assertDoesNotThrow(() -> Portfolio.buy("Stock", "NVDA", "Nvidia", "10", "-100.0"));
        assertTrue(result.startsWith("Price is less than or equal to zero"));
        assertEquals(1, Portfolio.investments.size());

        // Check investment values
        // Investment added = Portfolio.investments.get(0);
        // assertEquals("NVDA", added.getSymbol());
        // assertEquals("Nvidia", added.getName());
        // assertEquals(10, added.getQuantity());
        // assertEquals(100.0, added.getPrice(), 1e-6);
        // assertEquals(1000.0, added.getBookVal(), 1e-6);
    }


    // Input: buy [Stock, NVDA, Nvidia, 10, 105] then search [“”, Nvidia, “”, “”]
    // Output: “NVDA: Nvidia Quantity: 10 shares Price: $105.0 Book Value: $1050.00”
    // @Disabled("Failing baseline test - skipped for PIT run")
    @Test
    void buyAndSearch(){
        Fixtures.reset();

        String result = assertDoesNotThrow(() -> Portfolio.buy("Stock", "NVDA", "Nvidia", "10", "105.0"));
        assertEquals(1, Portfolio.investments.size());
        String searchResult = assertDoesNotThrow(() -> Portfolio.search("", "Nvidia", "", ""));
        assertNotNull(searchResult);
        assertTrue(searchResult.startsWith("NVDA"));
    }


    // Input: [AAPL, 2, 100.0]
    // Output: “There are no investments in your portfolio to sell, start buying investments to sell them!”
    @Test
    void sellEmpty(){
        Fixtures.reset();

        String result = assertDoesNotThrow(() -> Portfolio.sell("AAPL", "2", "100.0"));
        assertTrue(result.startsWith("There are no investments in your portfolio to sell"));


    }


    // Input: [AAPL, 10, 150.0]
    // Output: “Investment: AAPL Payment: 
    @Test
    void sellPortion(){
        Fixtures.reset();

        String buyResult = assertDoesNotThrow(() -> Portfolio.buy("Stock", "AAPL", "Apple", "20", "99.5"));
        assertNotNull(buyResult);
        String result = assertDoesNotThrow(() -> Portfolio.sell("AAPL", "10", "150.0"));
        assertTrue(result.startsWith("Investment: AAPL"));

    }

    //Input: [GOOG, 3, 180.0]
    // Output: "The investment you want to sell doesn't exist in your portfolio, please enter an investment you own."
    @Test
    void sellNonExistent(){
        Fixtures.reset();

        String buyResult = assertDoesNotThrow(() -> Portfolio.buy("Stock", "AAPL", "Apple", "20", "99.5"));
        assertNotNull(buyResult);
        String result = assertDoesNotThrow(() -> Portfolio.sell("GOOG", "3", "180.0"));
        assertTrue(result.startsWith("The investment you want to sell"));

    }

    //Input: [AAPL, 600, 200.0]
    // Output: "Quantity entered is greater than the quantity you own."
    // @Disabled("Failing baseline test - skipped for PIT run")
    @Test
    void sellMoreThanOwned(){
        Fixtures.reset();
        String buyResult = assertDoesNotThrow(() -> Portfolio.buy("Stock", "AAPL", "Apple", "20", "99.5"));
        assertNotNull(buyResult);
        String result = assertDoesNotThrow(() -> Portfolio.sell("AAPL", "600", "200.0"));
        assertTrue(result.startsWith("Quantity entered is greater than"));

    }


    //Input: [AAPL, 20, -100.0]
    // Output: "Price is less than or equal to zero."
    // @Disabled("Failing baseline test - skipped for PIT run")
    @Test
    void sellNegativePrice(){
        Fixtures.reset();
        String buyResult = assertDoesNotThrow(() -> Portfolio.buy("Stock", "AAPL", "Apple", "20", "99.5"));
        assertNotNull(buyResult);
        String result = assertDoesNotThrow(() -> Portfolio.sell("AAPL", "20", "-100.0"));
        assertTrue(result.startsWith("Price is less than or equal to zero"));
    }


    //Input: [AAPL, -20, 100.0]
    //Output: "Quantity is less than or equal to zero."
    // @Disabled("Failing baseline test - skipped for PIT run")
    @Test
    void sellNegativeQuantity(){
        Fixtures.reset();
        String buyResult = assertDoesNotThrow(() -> Portfolio.buy("Stock", "AAPL", "Apple", "10", "99.5"));
        assertNotNull(buyResult);
        String result = assertDoesNotThrow(() -> Portfolio.sell("AAPL", "-20", "100.0"));
        assertTrue(result.startsWith("Price is less than or equal to zero"));

    }

    // Input: sell [AAPL, 30, 250.0] then search [AAPL, “”, “”, “”]
    // Output: sell: “Investment: AAPL Payment: $7500.00 Gain: $1500”, search: “”
    @Test
    void searchPrevOwned(){
        Fixtures.reset();
        String buyResult = assertDoesNotThrow(() -> Portfolio.buy("Stock", "AAPL", "Apple", "30", "250.0"));
        assertNotNull(buyResult);
        String result = assertDoesNotThrow(() -> Portfolio.sell("AAPL", "30", "300.0"));
        assertTrue(result.startsWith("Investment: AAPL"));
        String searchResult = assertDoesNotThrow(() -> Portfolio.search("", "AAPL", "", ""));
        assertNotNull(searchResult);
        assertEquals("", searchResult);
    }


    //Input: [340.09, 0]
    // Output: "AAPL: apple inc Quantity: 30 shares Price: $340.09 Book Value: $6009.99"
    // @Disabled("Failing baseline test - skipped for PIT run")
    @Test
    void updateInvestmentPriceAtIndexZero() {
        Fixtures.reset();
        assertDoesNotThrow(() -> Portfolio.buy("Stock", "AAPL", "apple inc", "30", "200.0"));
        Portfolio portfolio = new Portfolio();
        // Portfolio.investments.update("6009.99",0);

        String result = assertDoesNotThrow(() -> portfolio.update("340.9", 0));

        assertNotNull(result);

        // Can potentially check all values
        assertEquals(1, Portfolio.investments.size());
        Investment inv = Portfolio.investments.get(0);
        assertEquals(6009.99, inv.getPrice(), 1e-6);
    }


    //Input: [0, 0], [-1, 0]
    //Output: "Price is less than or equal to zero."
    @Test
    void updateNegativePrice(){
        Fixtures.reset();
        String buyResult = assertDoesNotThrow(() -> Portfolio.buy("Stock", "AAPL", "Apple", "20", "99.5"));
        assertNotNull(buyResult);
        Portfolio portfolio = new Portfolio();

        assertThrows(IllegalArgumentException.class, () -> portfolio.update("0", 0));
        assertThrows(IllegalArgumentException.class, () -> portfolio.update("-1", 0));


    }
    
    // Input [200, 0]
    // Output: "AAPL: Apple Quantity: 30 shares Price: $200.00 Book Value: $6000.00"
    @Test
    void updateSamePrice(){
        Fixtures.reset();
        String buyResult = assertDoesNotThrow(() -> Portfolio.buy("Stock", "AAPL", "Apple", "20", "200"));
        assertNotNull(buyResult);
        Portfolio portfolio = new Portfolio();
        Investment inv = Portfolio.investments.get(0);
        double expectedBookVal = inv.getBookVal();
        String result = assertDoesNotThrow(() -> portfolio.update("200", 0));

        assertNotNull(result);
        assertEquals(expectedBookVal, inv.getBookVal(), 1e-6);
        assertTrue(result.contains("AAPL"));
    

    }

    //Input: []
    // Output: gain(): “$0.0”
    @Test
    void gainEmptyPortfolio(){
        Fixtures.reset();

        assertTrue(Portfolio.investments.isEmpty());

        String message = assertDoesNotThrow(Portfolio::gain);

        assertEquals("", message);
        assertEquals("$0.0", Portfolio.totalGainStr);
    }

    // Input: [“”, “”, “”, “”]
    // Output: "AAPL: Apple Quantity: 30 shares Price: $200.00 Book Value: $6000.00, SSTEX: State Street Bond Quantity: 50, Price: $60.00, BAC: Bank of America Quantity: 100, Price: $150 Book Value: $1500.00, BMO: Bank of Montreal Quantity: 70, Price: $130 Book Value: $9100.00”
    @Test
    void searchAllFieldsEmpty(){
        Fixtures.reset();

        assertDoesNotThrow(() -> {
            Portfolio.buy("Stock", "AAPL", "Apple", "30", "200.0");
            Portfolio.buy("MutualFund", "SSTEX", "State Street Bond", "50", "60.0");
            Portfolio.buy("Stock", "BAC", "Bank of America", "100", "150.0");
            Portfolio.buy("Stock", "BMO", "Bank of Montreal", "70", "130.0");
        });

        assertEquals(4, Portfolio.investments.size());

        String result = assertDoesNotThrow(() -> Portfolio.search("", "", "", ""));

        assertNotNull(result);
        assertTrue(result.contains("AAPL"));
        assertTrue(result.contains("SSTEX"));
        assertTrue(result.contains("BAC"));
        assertTrue(result.contains("BMO"));
    }

    // Input: [ApPL, “”, “”, “”], [“”, “Bank of america”, “”, “”]
    // Output: "AAPL: Apple Quantity: 30 shares Price: $200.00 Book Value: $6000.00", “BAC: Bank of America Quantity: 100, Price: $150 Book Value: $1500.00”
    // @Disabled("Failing baseline test - skipped for PIT run")
    @Test
    void searchMixCase(){
        Fixtures.reset();

        assertDoesNotThrow(() -> {
            Portfolio.buy("Stock", "AAPL", "Apple", "30", "200.0");
            Portfolio.buy("Stock", "BAC", "Bank of America", "100", "150.0");
        });

        String symbolResult = assertDoesNotThrow(() -> Portfolio.search("ApPL", "", "", ""));
        assertNotNull(symbolResult);
        assertTrue(symbolResult.contains("AAPL"));
        assertTrue(symbolResult.contains("Apple"));
        assertFalse(symbolResult.contains("BAC"));

        String keywordResult = assertDoesNotThrow(() -> Portfolio.search("", "Bank of america", "", ""));
        assertNotNull(keywordResult);
        assertTrue(keywordResult.contains("BAC"));
        assertTrue(keywordResult.contains("Bank of America"));
        assertFalse(keywordResult.contains("AAPL"));
    }


    //Input: [APPL, “”, “”, “”]
    // Output: AAPL: Apple Quantity: 30 shares Price: $200.00 Book Value: $6000.00"
    @Test
    void searchBySymbol(){
        Fixtures.reset();

        assertDoesNotThrow(() -> {Portfolio.buy("Stock", "AAPL", "Apple", "30", "200.0");Portfolio.buy("Stock", "BAC", "Bank of America", "100", "150.0");});

        String result = assertDoesNotThrow(() -> Portfolio.search("AAPL", "", "", ""));

        assertNotNull(result);
        assertTrue(result.contains("AAPL"));
        assertTrue(result.contains("Apple"));
        assertFalse(result.contains("BAC"));
    }


    //Input: [“”, “Bank”, “”, “”]
    // Output: “BAC: Bank of America Quantity: 100, Price: $150 Book Value: $1500.00”
    @Test
    void searchByKeyword(){
        Fixtures.reset();

        assertDoesNotThrow(() -> {
            Portfolio.buy("Stock", "AAPL", "Apple", "30", "200.0");
            Portfolio.buy("Stock", "BAC", "Bank of America", "100", "150.0");
        });

        String result = assertDoesNotThrow(() -> Portfolio.search("", "Bank", "", ""));

        assertNotNull(result);
        assertTrue(result.contains("BAC"));
        assertTrue(result.contains("Bank of America"));
        assertFalse(result.contains("AAPL"));
    }

    //Input: [“”, “”, 100, “”]
    // Output: "AAPL: Apple Quantity: 30 shares Price: $200.00 Book Value: $6000.00, BAC: Bank of America Quantity: 100, Price: $150 Book Value: $1500.00, BMO: Bank of Montreal Quantity: 70, Price: $130 Book 
    // @Disabled("Failing baseline test - skipped for PIT run")
    @Test
    void searchByPriceRange(){
        Fixtures.reset();

        assertDoesNotThrow(() -> {
            Portfolio.buy("Stock", "AAPL", "Apple", "30", "200.0");
            Portfolio.buy("MutualFund", "SSTEX", "State Street Bond", "50", "60.0");
            Portfolio.buy("Stock", "BAC", "Bank of America", "100", "150.0");
            Portfolio.buy("Stock", "BMO", "Bank of Montreal", "70", "130.0");
        });

        String result = assertDoesNotThrow(() -> Portfolio.search("", "", "100", ""));

        assertNotNull(result);
        assertTrue(result.contains("AAPL"));
        assertTrue(result.contains("BAC"));
        assertTrue(result.contains("BMO"));
        assertFalse(result.contains("SSTEX"));

        int posAapl = result.indexOf("AAPL");
        int posBac = result.indexOf("BAC");
        int posBmo = result.indexOf("BMO");
        assertTrue(posAapl >= 0 && posAapl < posBac && posBac < posBmo);
    }


    // Input: [“”, “”, 50, 140], [“”, “”, 80, 80], [“”, “”, “”, 180]
    // Output: "SSTEX: State Street Bond Quantity: 50, Price: $60.00, BMO: Bank of Montreal Quantity: 70, Price: $130 Book Value: $9100.00”, “SSTEX: State Street Bond Quantity: 50, Price: $60.00”, “AAPL: Apple Quantity: 30 shares Price: $200.00 Book Value: $6000.00”
    // @Disabled("Failing baseline test - skipped for PIT run")
    @Test
    void searchDiffRanges(){
        Fixtures.reset();

        assertDoesNotThrow(() -> {
            Portfolio.buy("Stock", "AAPL", "Apple", "30", "200.0");
            Portfolio.buy("MutualFund", "SSTEX", "State Street Bond", "50", "60.0");
            Portfolio.buy("Stock", "BAC", "Bank of America", "100", "150.0");
            Portfolio.buy("Stock", "BMO", "Bank of Montreal", "70", "130.0");
        });

        // 1. Min 50, Max 140 -> range "50-140"
        String minMaxResult = assertDoesNotThrow(() -> Portfolio.search("", "", "50", "140"));
        assertNotNull(minMaxResult);
        assertTrue(minMaxResult.contains("SSTEX"));
        assertTrue(minMaxResult.contains("BMO"));

        // 2. Min 80, Max 80 -> range "80-80"
        String equalBoundsResult = assertDoesNotThrow(() -> Portfolio.search("", "", "80", "80"));
        assertNotNull(equalBoundsResult);
        assertTrue(equalBoundsResult.contains("AAPL"));
        assertTrue(equalBoundsResult.contains("BAC"));
        assertTrue(equalBoundsResult.contains("BMO"));

        // 3. Max only 180 -> range "-180" (price <= 180.0)
        String maxOnlyResult = assertDoesNotThrow(() -> Portfolio.search("", "", "", "180"));
        assertNotNull(maxOnlyResult);
        assertTrue(maxOnlyResult.contains("SSTEX"));
        assertTrue(maxOnlyResult.contains("BAC"));
        assertTrue(maxOnlyResult.contains("BMO"));
        assertFalse(maxOnlyResult.contains("AAPL"));
    }

    //Input: [AAPL, “”, 100, “”], [“”, “bank”, 100, “”]
    // Output: “AAPL: Apple Quantity: 30 shares Price: $200.00 Book Value: $6000.00”, “BAC: Bank of America Quantity: 100, Price: $150 Book Value: $1500.00, BMO: Bank of Montreal Quantity: 70, Price: $130 Book Value: $9100.00”
    // @Disabled("Failing baseline test - skipped for PIT run")
    @Test
    void searchMultipleFilters(){
        Fixtures.reset();
        assertDoesNotThrow(() -> {
            Portfolio.buy("Stock", "AAPL", "Apple", "30", "200.0");
            Portfolio.buy("MutualFund", "SSTEX", "State Street Bond", "50", "60.0");
            Portfolio.buy("Stock", "BAC", "Bank of America", "100", "150.0");
            Portfolio.buy("Stock", "BMO", "Bank of Montreal", "70", "130.0");
        });

        // 1. Symbol + price range
        String symbolAndRangeResult = assertDoesNotThrow(() -> Portfolio.search("AAPL", "", "100", ""));
        assertNotNull(symbolAndRangeResult);
        assertTrue(symbolAndRangeResult.contains("AAPL"));
        assertFalse(symbolAndRangeResult.contains("BAC"));
        assertFalse(symbolAndRangeResult.contains("BMO"));

        // 2. Keywords + price range
        String keywordAndRangeResult = assertDoesNotThrow(() -> Portfolio.search("", "bank", "100", ""));
        assertNotNull(keywordAndRangeResult);
        assertTrue(keywordAndRangeResult.contains("BAC"));
        assertTrue(keywordAndRangeResult.contains("BMO"));
        assertFalse(keywordAndRangeResult.contains("AAPL"));
        assertFalse(keywordAndRangeResult.contains("SSTEX"));

    }

    // Input: [SS TEX, “”, “”, “”]
    // Output: "Invalid symbol input."
    @Test
    void mutliWordSymbol(){
        Fixtures.reset();

        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,() -> Portfolio.search("SS TEX", "", "", ""));

        assertEquals("Invalid symbol input.", ex.getMessage());
    }

    //Input: sell: [BMO, 70, 130] then search: [“”, “bank”, “”, “”]
    // Output: “BAC: Bank of America Quantity: 100, Price: $150 Book Value: $1500.00”
    @Test
    void searchKeywordAfterSell(){
        Fixtures.reset();

        assertDoesNotThrow(() -> {
            Portfolio.buy("Stock", "BAC", "Bank of America", "100", "150.0");
            Portfolio.buy("Stock", "BMO", "Bank of Montreal", "70", "130.0");
        });

        String sellResult = assertDoesNotThrow(() -> Portfolio.sell("BMO", "70", "130"));
        assertNotNull(sellResult);
        assertEquals(1, Portfolio.investments.size());
        assertEquals("BAC", Portfolio.investments.get(0).getSymbol());

        String searchResult = assertDoesNotThrow(() -> Portfolio.search("", "bank", "", ""));
        assertNotNull(searchResult);
        assertTrue(searchResult.contains("BAC"));
        assertTrue(searchResult.contains("Bank of America"));
        assertFalse(searchResult.contains("BMO"));
        assertFalse(searchResult.contains("Bank of Montreal"));

    }

    //Input: buy [Stock, NVDA, Nvidia, 10, 105] then search: [“”, nvidia, “”, “”]
    // Output: “NVDA: Nvidia Quantity: 10 shares Price: $105.0 Book Value: $1050.00”
    // *same as the last test case for buy
    // @Disabled("Failing baseline test - skipped for PIT run")
    @Test
    void searchNewPurchase(){
        Fixtures.reset();

        String buyResult = assertDoesNotThrow(() -> Portfolio.buy("Stock", "NVDA", "Nvidia", "10", "105"));
        assertNotNull(buyResult);
        assertTrue(buyResult.startsWith("Action completed."));
        assertEquals(1, Portfolio.investments.size());

        String searchResult = assertDoesNotThrow(() -> Portfolio.search("", "nvidia", "", ""));
        assertNotNull(searchResult);
        assertTrue(searchResult.startsWith("NVDA"));
        assertTrue(searchResult.contains("Nvidia"));
        assertTrue(searchResult.contains("10"));
        assertTrue(searchResult.contains("105.0"));
    }

}
