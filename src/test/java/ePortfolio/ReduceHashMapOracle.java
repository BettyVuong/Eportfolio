package ePortfolio;

import static org.junit.jupiter.api.Assertions.*;
import java.util.List;

final class ReduceHashMapOracle {
    private ReduceHashMapOracle(){}

    static void execute(String c6, String c7){
        Fixtures.forState(c7, "One");

        int index = Blocks.index(c6);
        String row = "C6=" + c6 + " | C7=" + c7;

        assertDoesNotThrow(() -> Portfolio.reduceHashMap(index, Portfolio.keyWords), row);

        switch (c6 + ", " + c7) {
            case "Middle, MoreThanOne":
                assertKey("apple", List.of(0), row);
                assertKey("america", List.of(), row);
                assertKey("bank", List.of(2), row);
                assertKey("montreal", List.of(2), row);
                break;
            case "First, MoreThanOne":
                assertKey("apple", List.of(), row);
                assertKey("america", List.of(1), row);
                assertKey("bank", List.of(1, 2), row);
                assertKey("montreal", List.of(2), row);
                break;
            case "Last, MoreThanOne":
                assertKey("apple", List.of(0), row);
                assertKey("america", List.of(2), row);
                assertKey("bank", List.of(2), row);
                assertKey("montreal", List.of(), row);
                break;
            case "OutOfBounds, MoreThanOne":
                assertKey("apple", List.of(0), row);
                assertKey("america", List.of(2), row);
                assertKey("bank", List.of(2, 3), row);
                assertKey("montreal", List.of(3), row);
                break;
            case "LengthOf1, One":
                assertKey("bank", List.of(), row);
                assertKey("america", List.of(), row);
                break;
            case "OutOfBounds, Zero":
                assertTrue(Portfolio.keyWords.isEmpty(), row);
                break;
            default:
                fail("Unexpected row: " + row);
        }
    }

    private static void assertKey(String key, List<Integer> expectedIndices, String row) {
        assertEquals(expectedIndices, Portfolio.keyWords.get(key), row + " | key: " + key);
    }
    
}
