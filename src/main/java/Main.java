/**
 * Programa 7: correlación, significancia, regresión y intervalo de predicción.
 */
public class Main {

    // Tabla 1 (programas 1 a 10)
    static final double[] EST_PROXY   = {130, 650, 99, 150, 128, 302, 95, 945, 368, 961};
    static final double[] ACT_SIZE    = {186, 699, 132, 272, 291, 331, 199, 1890, 788, 1601};
    static final double[] ACT_HOURS   = {15.0, 69.9, 6.5, 22.4, 28.4, 65.9, 19.4, 198.7, 38.8, 138.2};

    static void runTest(String name, double[] x, double[] y, double xk) {
        Regression reg = new Regression(x, y);
        double yk = reg.predict(xk);
        double range = reg.range70(xk);

        System.out.println("=== " + name + " ===");
        System.out.printf("r         = %.9f%n", reg.r);
        System.out.printf("r^2       = %.9f%n", reg.r2);
        System.out.printf("tail area = %.5E%n", reg.tailArea);
        System.out.printf("beta0     = %.9f%n", reg.beta0);
        System.out.printf("beta1     = %.9f%n", reg.beta1);
        System.out.printf("yk        = %.7f%n", yk);
        System.out.printf("Range     = %.7f%n", range);
        System.out.printf("UPI (70%%) = %.7f%n", yk + range);
        System.out.printf("LPI (70%%) = %.7f%n", yk - range);
        System.out.println();
    }

    static double[] slice(double[] a, int from, int to) {
        double[] r = new double[to - from + 1];
        System.arraycopy(a, from, r, 0, r.length);
        return r;
    }

    public static void main(String[] args) {
        // Test 1 y 2: los 10 programas, xk = 386
        runTest("Test 1: proxy vs tamano real", EST_PROXY, ACT_SIZE, 386);
        runTest("Test 2: proxy vs horas reales", EST_PROXY, ACT_HOURS, 386);

        // Test 3 y 4: programas 3-6 (índices 2..5), xk = proxy del programa 7.
        // REEMPLAZAR estos arreglos con TUS datos si son distintos a la Tabla 1.
        double[] x36 = slice(EST_PROXY, 2, 5);
        double[] size36 = slice(ACT_SIZE, 2, 5);
        double[] hours36 = slice(ACT_HOURS, 2, 5);
        double xk7 = EST_PROXY[6];

        runTest("Test 3: proxy vs tamano real (prog 3-6)", x36, size36, xk7);
        runTest("Test 4: proxy vs horas reales (prog 3-6)", x36, hours36, xk7);
    }
}
