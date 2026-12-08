import jade.core.Agent;
import jade.core.behaviours.OneShotBehaviour;
import java.util.Locale;

public class PRAgent extends Agent {

  
    private double[] x = {25, 40, 55, 65, 80, 100, 115};
    private double[] y = {60, 68, 74, 78, 88, 95, 96};

    private int gradoMax = 3;  
    private int gradoOptimo = 3; 
    private double xNuevo = 65;   

    protected void setup() {
        System.out.println("Agente " + getLocalName() + " iniciado: Regresion Polinomial");

        addBehaviour(new OneShotBehaviour(this) {
            public void action() {
                int n = x.length;
                System.out.println("\n=== Comparacion de modelos (n = " + n + ") ===");

                double[] bOptimo = null;
                for (int g = 1; g <= gradoMax; g++) {
                    double[] b = ajustar(x, y, g);
                    double r2 = r2(b);
                    double r2aj = 1 - (1 - r2) * (n - 1.0) / (n - g - 1.0);
                    double f = (r2 / g) / ((1 - r2) / (n - g - 1.0));
                    double p = pValorF(f, g, n - g - 1);

                    System.out.println("\nModelo de grado " + g);
                    System.out.println("  " + ecuacion(b));
                    System.out.println(String.format(Locale.US,
                        "  R^2 = %.4f   R^2 ajustado = %.4f   F = %.2f   p-value = %.6f",
                        r2, r2aj, f, p));
                    if (g == gradoOptimo) bOptimo = b;
                }

                System.out.println("\n=== Prediccion con el modelo de grado " + gradoOptimo + " ===");
                System.out.println(String.format(Locale.US,
                    "Lote X = %.1f -> Eficiencia estimada = %.2f %%", xNuevo, evaluar(bOptimo, xNuevo)));
                if (xNuevo < x[0] || xNuevo > x[x.length - 1]) {
                    System.out.println("AVISO: X fuera del rango [25, 115]; la prediccion no es confiable.");
                }

                System.out.println("\n=== Residuos del modelo de grado " + gradoOptimo + " ===");
                double suma = 0;
                for (int i = 0; i < x.length; i++) {
                    double e = y[i] - evaluar(bOptimo, x[i]);
                    suma += e;
                    System.out.println(String.format(Locale.US,
                        "  X = %5.1f   Y = %5.1f   Y_hat = %7.3f   e = %8.4f", x[i], y[i], evaluar(bOptimo, x[i]), e));
                }
                System.out.println(String.format(Locale.US, "Promedio de residuos = %.6f (debe ser ~0)", suma / x.length));

                doDelete();
            }
        });
    }

 
    private double[] ajustar(double[] x, double[] y, int grado) {
        int m = grado + 1;
        double[][] A = new double[m][m + 1];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < m; j++) {
                double s = 0;
                for (double xi : x) s += Math.pow(xi, i + j);
                A[i][j] = s;
            }
            double s = 0;
            for (int k = 0; k < x.length; k++) s += y[k] * Math.pow(x[k], i);
            A[i][m] = s;
        }
        return gauss(A, m);
    }

    private double[] gauss(double[][] A, int n) {
        for (int p = 0; p < n; p++) {
            int max = p;
            for (int i = p + 1; i < n; i++)
                if (Math.abs(A[i][p]) > Math.abs(A[max][p])) max = i;
            double[] t = A[p]; A[p] = A[max]; A[max] = t;
            for (int i = p + 1; i < n; i++) {
                double f = A[i][p] / A[p][p];
                for (int j = p; j <= n; j++) A[i][j] -= f * A[p][j];
            }
        }
        double[] b = new double[n];
        for (int i = n - 1; i >= 0; i--) {
            double s = 0;
            for (int j = i + 1; j < n; j++) s += A[i][j] * b[j];
            b[i] = (A[i][n] - s) / A[i][i];
        }
        return b;
    }

    private double evaluar(double[] b, double xv) {
        double r = 0;
        for (int i = 0; i < b.length; i++) r += b[i] * Math.pow(xv, i);
        return r;
    }

    private double r2(double[] b) {
        double media = 0;
        for (double v : y) media += v;
        media /= y.length;
        double ssRes = 0, ssTot = 0;
        for (int i = 0; i < x.length; i++) {
            double e = y[i] - evaluar(b, x[i]);
            ssRes += e * e;
            ssTot += (y[i] - media) * (y[i] - media);
        }
        return 1 - ssRes / ssTot;
    }

    private String ecuacion(double[] b) {
        StringBuilder sb = new StringBuilder("Y = ");
        for (int i = 0; i < b.length; i++) {
            if (i > 0) sb.append(b[i] >= 0 ? " + " : " - ");
            double v = (i > 0) ? Math.abs(b[i]) : b[i];
            sb.append(String.format(Locale.US, "%.6f", v));
            if (i == 1) sb.append("X");
            if (i > 1) sb.append("X^").append(i);
        }
        return sb.toString();
    }

  
    private double pValorF(double f, int d1, int d2) {
        return betaI(d2 / 2.0, d1 / 2.0, d2 / (d2 + d1 * f));
    }

    private double lnGamma(double xx) {
        double[] c = {76.18009172947146, -86.50532032941677, 24.01409824083091,
                      -1.231739572450155, 0.1208650973866179e-2, -0.5395239384953e-5};
        double y = xx, tmp = xx + 5.5;
        tmp -= (xx + 0.5) * Math.log(tmp);
        double ser = 1.000000000190015;
        for (double cj : c) ser += cj / ++y;
        return -tmp + Math.log(2.5066282746310005 * ser / xx);
    }

    private double betaI(double a, double b, double xv) {
        if (xv <= 0) return 0;
        if (xv >= 1) return 1;
        double bt = Math.exp(lnGamma(a + b) - lnGamma(a) - lnGamma(b)
                + a * Math.log(xv) + b * Math.log(1 - xv));
        if (xv < (a + 1) / (a + b + 2)) return bt * betaCf(a, b, xv) / a;
        return 1 - bt * betaCf(b, a, 1 - xv) / b;
    }

    private double betaCf(double a, double b, double xv) {
        double tiny = 1e-300;
        double qab = a + b, qap = a + 1, qam = a - 1;
        double c = 1, d = 1 - qab * xv / qap;
        if (Math.abs(d) < tiny) d = tiny;
        d = 1 / d;
        double h = d;
        for (int m = 1; m <= 200; m++) {
            int m2 = 2 * m;
            double aa = m * (b - m) * xv / ((qam + m2) * (a + m2));
            d = 1 + aa * d; if (Math.abs(d) < tiny) d = tiny;
            c = 1 + aa / c; if (Math.abs(c) < tiny) c = tiny;
            d = 1 / d;
            h *= d * c;
            aa = -(a + m) * (qab + m) * xv / ((a + m2) * (qap + m2));
            d = 1 + aa * d; if (Math.abs(d) < tiny) d = tiny;
            c = 1 + aa / c; if (Math.abs(c) < tiny) c = tiny;
            d = 1 / d;
            double del = d * c;
            h *= del;
            if (Math.abs(del - 1) < 3e-12) break;
        }
        return h;
    }

    protected void takeDown() {
        System.out.println("\nAgente " + getLocalName() + " finalizado.");
    }
}
