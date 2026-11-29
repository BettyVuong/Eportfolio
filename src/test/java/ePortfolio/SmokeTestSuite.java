package ePortfolio;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class SmokeTestSuite {
    @Test
    void smokeTestPrice() {
        assertEquals(10.0, Portfolio.priceInput("10.0"), 0.0001);
    }
    
}
