import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class RegressionTest {

    @Test
    void test1ProxyVsTamano() {
        Regression reg = new Regression(Main.EST_PROXY, Main.ACT_SIZE);
        double yk = reg.predict(386);
        double range = reg.range70(386);

        assertEquals(0.954496574, reg.r, 1e-6);
        assertEquals(0.91106371, reg.r2, 1e-6);
        assertEquals(1.77517E-05, reg.tailArea, 1e-8);
        assertEquals(-22.55253275, reg.beta0, 1e-4);
        assertEquals(1.727932426, reg.beta1, 1e-6);
        assertEquals(644.4293838, yk, 1e-3);
        assertEquals(230.0017197, range, 1e-3);
        assertEquals(874.4311035, yk + range, 1e-3);
        assertEquals(414.427664, yk - range, 1e-3);
    }

    @Test
    void test2ProxyVsHoras() {
        Regression reg = new Regression(Main.EST_PROXY, Main.ACT_HOURS);
        double yk = reg.predict(386);
        double range = reg.range70(386);

        assertEquals(0.933306898, reg.r, 1e-6);
        assertEquals(0.871061766, reg.r2, 1e-6);
        assertEquals(7.98203E-05, reg.tailArea, 1e-8);
        assertEquals(-4.038881575, reg.beta0, 1e-4);
        assertEquals(0.16812665, reg.beta1, 1e-6);
        assertEquals(60.85800528, yk, 1e-3);
        assertEquals(27.55764748, range, 1e-3);
        assertEquals(88.41565276, yk + range, 1e-3);
        assertEquals(33.3003578, yk - range, 1e-3);
    }
}