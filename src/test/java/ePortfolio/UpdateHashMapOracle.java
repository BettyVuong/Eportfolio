package ePortfolio;

import static org.junit.jupiter.api.Assertions.*;
import java.util.List;

final class UpdateHashMapOracle {
    private UpdateHashMapOracle(){}

    static void execute(String c11, String c7){
        Fixtures.forState(c7, "One");
        if(!"NA".equals(c11)){
            Fixtures.setNameAt(0, Blocks.keyword(c11));
        }
        Portfolio.keyWords.clear();
        String row = "C11=" + c11 + " | C7=" + c7;

        assertDoesNotThrow(() -> Portfolio.updateHashMap(Portfolio.keyWords, Portfolio.investments), row);

        String combination = c11 + ", " + c7;
        if (combination.equals("OneWord, MoreThanOne") || combination.equals("OneWordLeadTrailWS, MoreThanOne")) {
            assertKey("america", List.of(2), row);
            assertKey("bank", List.of(0, 2, 3), row);
            assertNull(Portfolio.keyWords.get("apple"), row);
        } else if (combination.equals("MultiWord, MoreThanOne") || combination.equals("MultiWordLeadTrailWS, MoreThanOne")){
            assertKey("america", List.of(0, 2), row);
            assertKey("bank", List.of(0, 2, 3), row);
            assertNull(Portfolio.keyWords.get("apple"), row);
        } else if (combination.equals("Empty, MoreThanOne") || combination.equals("SpacesOnly, MoreThanOne")) {
            assertKey("america", List.of(2), row);
            assertKey("bank", List.of(2, 3), row);
        }else if(combination.equals("OneWord, One")){
            assertKey("bank", List.of(0), row);
            assertNull(Portfolio.keyWords.get("america"), row);
        } else if(combination.equals("NA, Zero")){
            assertTrue(Portfolio.keyWords.isEmpty(), row);
        } else {
            fail("Unexpected combination: " + combination + " for " + row);
        }

        assertFalse(Portfolio.keyWords.containsKey(""), row + " | map should not contain an empty string key");
    }

    private static void assertKey(String key, List<Integer> expectedIndices, String row) {
        assertEquals(expectedIndices, Portfolio.keyWords.get(key), row + " | key: " + key);
    }
    
}
