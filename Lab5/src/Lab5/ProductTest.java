
package Lab5;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class ProductTest {

    @Test
    void inStockTest() {

        Product product = new Product(100, 5.26f);

        assertTrue(product.inStock());

    }

    @Test
    @DisplayName("The first test")
    void test1() {

        Product product = new Product(10, 5.26f);

        assertTrue(product.inStock());

    }

    @ParameterizedTest
    @ValueSource(ints = {0})
    void outOfStockTest(int quantity) {

        Product product = new Product(quantity, 5.26f);

        assertFalse(product.inStock());

    }

    @Test
    void stockValueTest() {

        Product product = new Product(100, 5.26f);

        assertEquals(526.0f, product.getStockValue(), 0.001f);

    }

}
