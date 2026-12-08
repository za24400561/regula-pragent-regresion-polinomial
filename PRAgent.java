import jade.core.Agent;
import jade.core.behaviours.OneShotBehaviour;
import java.util.Locale;

public class PRAgent extends Agent {

    private double[] x = {1, 2, 3, 4, 5, 6, 7, 8};
    private double[] y = {2.1, 4.8, 9.2, 15.9, 25.1, 36.2, 49.0, 64.1};
    private int grado = 2;

    protected void setup() {
        System.out.println("Agente " + getLocalName() + " iniciado: Regresion Polinomial");

        addBehaviour(new OneShotBehaviour(this) {
            public void action() {
                double[] b = ajustar(x, y, grado);

                System.out.println("Grado del polinomio: " + grado);
                System.out.println("Coeficientes:");
                for (int i = 0; i < b.length; i++) {
                    System.out.println(String.format(Locale.US, "  b%d = %.6f", i, b[i]));
                }
                System.out.println("Ecuacion: " + ecuacion(b));
                System.out.println(String.format(Locale.US, "R^2 = %.6f", r2(b)));

                double xNuevo = 9;
                System.out.println(String.format(Locale.US,
                        "Prediccion para x = %.1f -> y = %.4f", xNuevo, evaluar(b, xNuevo)));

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
        StringBuilder sb = new StringBuilder("y = ");
        for (int i = 0; i < b.length; i++) {
            if (i > 0) sb.append(b[i] >= 0 ? " + " : " - ");
            double v = (i > 0) ? Math.abs(b[i]) : b[i];
            sb.append(String.format(Locale.US, "%.4f", v));
            if (i == 1) sb.append("x");
            if (i > 1) sb.append("x^").append(i);
        }
        return sb.toString();
    }

    protected void takeDown() {
        System.out.println("Agente " + getLocalName() + " finalizado.");
    }
}
