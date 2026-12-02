package ePortfolio;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;

import static org.junit.jupiter.api.Assertions.*;

public class ManualTests {
    

    //Input: [“”, “”, “”, “”, “”], [ “”, AAPL, Apple, 2, 1.0], [ Stock, “”, Apple, 2, 1.0], [ Stock, AAPL, “”, 2, 1.0], [ Stock, AAPL, Apple, “”, 1.0], [ Stock, AAPL, Apple, 2, “”]
    // Output: “Input is not valid”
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
        String result = assertDoesNotThrow(() -> Portfolio.buy("AAPL", "10", "150.0"));
        assertTrue(result.startsWith("Investment: AAPL"));

    }

    //Input: [GOOG, 3, 180.0]
    // Output: "The investment you want to sell doesn't exist in your portfolio, please enter an investment you own."
    @Test
    void sellNonExistent(){
        Fixtures.reset();

        String buyResult = assertDoesNotThrow(() -> Portfolio.buy("Stock", "AAPL", "Apple", "20", "99.5"));
        assertNotNull(buyResult);
        String result = assertDoesNotThrow(() -> Portfolio.buy("GOOG", "3", "180.0"));
        assertTrue(result.startsWith("The investment you want to sell"));

    }

    //Input: [AAPL, 600, 200.0]
    // Output: "Quantity entered is greater than the quantity you own."
    @Test
    void sellMoreThanOwned(){
        Fixtures.reset();
        String buyResult = assertDoesNotThrow(() -> Portfolio.buy("Stock", "AAPL", "Apple", "20", "99.5"));
        assertNotNull(buyResult);
        String result = assertDoesNotThrow(() -> Portfolio.buy("AAPL", "600", "200.0"));
        assertTrue(result.startsWith("Quantity entered is greater than"));

    }


    //Input: [AAPL, 20, -100.0]
    // Output: "Price is less than or equal to zero."
    @Test
    void sellNegativePrice(){
        Fixtures.reset();
        String buyResult = assertDoesNotThrow(() -> Portfolio.buy("Stock", "AAPL", "Apple", "20", "99.5"));
        assertNotNull(buyResult);
        String result = assertDoesNotThrow(() -> Portfolio.buy("AAPL", "20", "-100.0"));
        assertTrue(result.startsWith("Price is less than or equal to zero"));
    }


    //Input: [AAPL, -20, 100.0]
    //Output: "Quantity is less than or equal to zero."
    @Test
    void sellNegativeQuantity(){
        Fixtures.reset();
        String buyResult = assertDoesNotThrow(() -> Portfolio.buy("Stock", "AAPL", "Apple", "10", "99.5"));
        assertNotNull(buyResult);
        String result = assertDoesNotThrow(() -> Portfolio.buy("AAPL", "-20", "100.0"));
        assertTrue(result.startsWith("Price is less than or equal to zero"));

    }

    // Input: sell [AAPL, 30, 250.0] then search [AAPL, “”, “”, “”]
    // Output: sell: “Investment: AAPL Payment: $7500.00 Gain: $1500”, search: “”
    @Test
    void searchPrevOwned(){
        Fixtures.reset();
        String buyResult = assertDoesNotThrow(() -> Portfolio.buy("Stock", "AAPL", "Apple", "30", "250.0"));
        assertNotNull(buyResult);
        String result = assertDoesNotThrow(() -> Portfolio.buy("AAPL", "30", "300.0"));
        assertTrue(result.startsWith("Investment: AAPL"));
        String searchResult = assertDoesNotThrow(() -> Portfolio.search("", "AAPL", "", ""));
        assertNotNull(searchResult);
        assertTrue(searchResult.equals(""));
    }


    //Input: [340.09, 0]
    // Output: "AAPL: apple inc Quantity: 30 shares Price: $340.09 Book Value: $6009.99"
    @Test
    void updateInvestmentPriceAtIndexZero() {
        Fixtures.reset();
        assertDoesNotThrow(() -> Portfolio.buy("Stock", "AAPL", "apple inc", "30", "200.0"));
        Portfolio.investments.update(("6009.99",0);

        String result = assertDoesNotThrow(() -> Portfolio.update(0, 340.09));

        assertNotNull(result);

        // Can potentially check all values
        assertEquals(1, Portfolio.investments.size());
        Investment inv = Portfolio.investments.get(0);
        assertEquals(6009.99, inv.getBookVal(), 1e-6);
    }


    //Input: [0, 0], [-1, 0]
    //Output: "Price is less than or equal to zero."
    @Test
    void updateNegativePrice(){
        Fixtures.reset();
        String buyResult = assertDoesNotThrow(() -> Portfolio.buy("Stock", "AAPL", "Apple", "20", "99.5"));
        assertNotNull(buyResult);
        String result = assertDoesNotThrow( ()->Portfolio.investments.update("0",0));
        assertTrue(result.startsWith("Price is less than or equal to zero"));
        String result = assertDoesNotThrow( ()->Portfolio.investments.update("-1",0));
        assertTrue(result.startsWith("Price is less than or equal to zero"));


    }
    
    // Input [200, 0]
    // Output: "AAPL: Apple Quantity: 30 shares Price: $200.00 Book Value: $6000.00"
    @Test
    void updateSamePrice(){
        Fixtures.reset();
        String buyResult = assertDoesNotThrow(() -> Portfolio.buy("Stock", "AAPL", "Apple", "20", "200"));
        assertNotNull(buyResult);

        result = assertDoesNotThrow(()->Portfolio.update("200",0));
        Investment inv = Portfolio.investments.get(0);
        assertEquals(expectedBookVal, inv.getBookVal(), 1e-6);
        assertTrue(result.startsWith("AAPL: Apple Quantity"));//maybe bad check

    

    }

    //Input: []
    / Output: gain(): “$0.0”
    @Test
    void gainEmptyPortfolio(){
        Fixtures.reset();

        assertTrue(Portfolio.investments.isEmpty());

        String message = assertDoesNotThrow(Portfolio::gain);

        assertEquals("", message);
        assertEquals("$0.0", Portfolio.totalGainStr);
    }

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
}
