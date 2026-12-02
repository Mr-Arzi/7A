/**
 * Correlación, significancia, regresión lineal y intervalo de predicción.
 */
public class Regression {

    public final double[] x;
    public final double[] y;
    public final int n;

    public double r;
    public double r2;
    public double tailArea;
    public double beta0;
    public double beta1;

    public Regression(double[] x, double[] y) {
        if (x.length != y.length || x.length < 3) {
            throw new IllegalArgumentException("Se necesitan al menos 3 pares de datos");
        }
        this.x = x;
        this.y = y;
        this.n = x.length;
        calcRegression();
        calcCorrelation();
        calcSignificance();
    }

    private static double avg(double[] a) {
        double s = 0;
        for (double v : a) {
            s += v;
        }
        return s / a.length;
    }

    private void calcRegression() {
        double xAvg = avg(x);
        double yAvg = avg(y);
        double sumXY = 0;
        double sumXX = 0;
        for (int i = 0; i < n; i++) {
            sumXY += x[i] * y[i];
            sumXX += x[i] * x[i];
        }
        beta1 = (sumXY - n * xAvg * yAvg) / (sumXX - n * xAvg * xAvg);
        beta0 = yAvg - beta1 * xAvg;
    }

    private void calcCorrelation() {
        double sumX = 0, sumY = 0, sumXY = 0, sumXX = 0, sumYY = 0;
        for (int i = 0; i < n; i++) {
            sumX += x[i];
            sumY += y[i];
            sumXY += x[i] * y[i];
            sumXX += x[i] * x[i];
            sumYY += y[i] * y[i];
        }
        double num = n * sumXY - sumX * sumY;
        double den = Math.sqrt((n * sumXX - sumX * sumX) * (n * sumYY - sumY * sumY));
        r = num / den;
        r2 = r * r;
    }

    private void calcSignificance() {
        double t = Math.abs(r) * Math.sqrt(n - 2) / Math.sqrt(1 - r2);
        double p = TDistribution.integrate(t, n - 2);
        tailArea = 1 - 2 * p;
    }

    /** yk = beta0 + beta1 * xk */
    public double predict(double xk) {
        return beta0 + beta1 * xk;
    }

    /** Desviación estándar de la regresión (sigma). */
    public double sigma() {
        double sum = 0;
        for (int i = 0; i < n; i++) {
            double e = y[i] - beta0 - beta1 * x[i];
            sum += e * e;
        }
        return Math.sqrt(sum / (n - 2));
    }

    /** Range del intervalo de predicción al 70%. */
    public double range70(double xk) {
        double xAvg = avg(x);
        double sumSq = 0;
        for (int i = 0; i < n; i++) {
            sumSq += (x[i] - xAvg) * (x[i] - xAvg);
        }
        double t = TDistribution.inverse(0.35, n - 2);
        double root = Math.sqrt(1.0 + 1.0 / n + ((xk - xAvg) * (xk - xAvg)) / sumSq);
        return t * sigma() * root;
    }
}
