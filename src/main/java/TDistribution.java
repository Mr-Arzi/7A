/**
 * Distribución t de Student: densidad, integral numérica (Simpson)
 * y búsqueda inversa del valor t para un área dada.
 */
public class TDistribution {

    private static final int NUM_SEG = 10000;   // debe ser par
    private static final double TOLERANCE = 1e-12;

    /** Densidad de la distribución t con 'dof' grados de libertad en u. */
    public static double density(double u, int dof) {
        double num = Gamma.gamma((dof + 1) / 2.0);
        double den = Math.sqrt(dof * Math.PI) * Gamma.gamma(dof / 2.0);
        return (num / den) * Math.pow(1.0 + (u * u) / dof, -(dof + 1) / 2.0);
    }

    /** Integral de la densidad de 0 a x (regla de Simpson). */
    public static double integrate(double x, int dof) {
        double w = x / NUM_SEG;
        double sum = density(0, dof) + density(x, dof);
        for (int i = 1; i < NUM_SEG; i++) {
            double xi = i * w;
            sum += (i % 2 == 1 ? 4.0 : 2.0) * density(xi, dof);
        }
        return sum * w / 3.0;
    }

    /** Encuentra x tal que integrate(x, dof) = p (bisección). */
    public static double inverse(double p, int dof) {
        double low = 0.0;
        double high = 1000.0;
        for (int i = 0; i < 200; i++) {
            double mid = (low + high) / 2.0;
            if (integrate(mid, dof) < p) {
                low = mid;
            } else {
                high = mid;
            }
            if (high - low < TOLERANCE) {
                break;
            }
        }
        return (low + high) / 2.0;
    }
}
