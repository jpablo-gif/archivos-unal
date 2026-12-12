import java.awt.Point;
import java.util.ArrayList;

public class Triangle extends Shape {
    private ArrayList<Point> forma = new ArrayList<>(3);

    public Triangle(int position, ArrayList<Point> forma) {
        super(position);
        int contador = 0;
        for (Point p : forma) {
            if (p.x == 0 && p.y == 0) {
                contador++;
                if (contador > 1) {
                    throw new IllegalArgumentException("no pueden haber mas de dos puntos (0,0)");
                }
            }
        }
        this.forma = forma;
    }

    @Override
    public void resize(double factor) {
        if (factor < 0) {
            throw new IllegalArgumentException("factor invalido");
        }

        for (int i = 0; i < forma.size(); i++) {
            Point p = forma.get(i);
            int newX = (int) Math.round(p.x * factor);
            int newY = (int) Math.round(p.y * factor);
            forma.set(i, new Point(newX, newY));
        }
    }

    @Override
    public double area() {
        // Fórmula del determinante para área de triángulo con 3 puntos
        Point p0 = forma.get(0);
        Point p1 = forma.get(1);
        Point p2 = forma.get(2);

        return Math.abs((p0.x * (p1.y - p2.y) +
                         p1.x * (p2.y - p0.y) +
                         p2.x * (p0.y - p1.y)) / 2.0);
    }

    @Override
    public String toString() {
        return super.toString() + " puntos: " + forma;
    }
}