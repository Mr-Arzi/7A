/**
 * Función Gamma para argumentos enteros y semienteros (n/2),
 * que es lo que necesita la distribución t.
 *   Gamma(1)   = 1
 *   Gamma(1/2) = sqrt(pi)
 *   Gamma(x)   = (x - 1) * Gamma(x - 1)
 */
public class Gamma {

    public static double gamma(double x) {
        if (x == 1.0) {
            return 1.0;
        }
        if (x == 0.5) {
            return Math.sqrt(Math.PI);
        }
        return (x - 1.0) * gamma(x - 1.0);
    }
}
