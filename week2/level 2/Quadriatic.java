import java.util.Arrays;

public class Quadratic {

    public static double[] findRoots(double a, double b, double c) {
        double delta = Math.pow(b, 2) - 4 * a * c;

        if (delta < 0) return new double[0];
        if (delta == 0) return new double[]{-b / (2 * a)};

        double sqrtDelta = Math.sqrt(delta);
        return new double[]{
            (-b + sqrtDelta) / (2 * a),
            (-b - sqrtDelta) / (2 * a)
        };
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(findRoots(1, -5, 6)));
    }
}
