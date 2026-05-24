import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class KoscTest {

    @Test
    void test1() {
        Kosc kosc = new Kosc(0);
        kosc.losuj();
        assertTrue(kosc.koscNum >= 1 && kosc.koscNum <= 6);
    }

    @Test
    void test2() {
        Kosc kosc = new Kosc(4);
        kosc.czyDostepna = false;
        kosc.losuj();
        assertEquals(4, kosc.koscNum);
    }
}