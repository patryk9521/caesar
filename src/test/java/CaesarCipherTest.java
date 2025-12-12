import org.example.CaesarCipher;
import org.junit.Test;
import static org.junit.Assert.*;

public class CaesarCipherTest {

    @Test
    public void testBasic() {
        CaesarCipher c = new CaesarCipher();
        assertEquals("def", c.encrypt("abc", 3));
    }

    @Test
    public void testKeyGreaterThanAlphabet() {
        CaesarCipher c = new CaesarCipher();
        assertEquals("bcd", c.encrypt("xyz", 30));  // 30 % 26 = 4
    }

    @Test
    public void testWrapAround() {
        CaesarCipher c = new CaesarCipher();
        assertEquals("abc", c.encrypt("xyz", 3));
    }

    @Test
    public void testNegativeKey() {
        CaesarCipher c = new CaesarCipher();
        assertEquals("xyz", c.encrypt("abc", -3));
    }

    @Test
    public void testTextWithSpaces() {
        CaesarCipher c = new CaesarCipher();
        assertEquals("d e f", c.encrypt("a b c", 3));
    }
}
