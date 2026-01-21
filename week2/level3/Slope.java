import java.util.Scanner;

public class Geometry {

    public static double euclideanDistance(double x1, double y1,
                                           double x2, double y2) {

        double dx = Math.pow(x2 - x1, 2);
        double dy = Math.pow(y2 - y1, 2);

        return Math.sqrt(dx + dy);
    }

    public static double[] lineEquation(double x1, double y1,
                                        double x2, double y2) {

        if (x2 == x1) {
            throw new IllegalArgumentException(
                "Slope is undefined for vertical lines"
            );
        }

        double m = (y2 - y1) / (x2 - x1);
        double b = y1 - m * x1;

        return new double[]{m, b};
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter x1: ");
        double x1 = sc.nextDouble();

        System.out.print("Enter y1: ");
        double y1 = sc.nextDouble();

        System.out.print("Enter x2: ");
        double x2 = sc.nextDouble();

        System.out.print("Enter y2: ");
        double y2 = sc.nextDouble();

        double distance = euclideanDistance(x1, y1, x2, y2);
        System.out.println("Euclidean Distance = " + distance);

        try {
            double[] line = lineEquation(x1, y1, x2, y2);
            System.out.println("Equation of line: y = "
                    + line[0] + "x + " + line[1]);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        sc.close();
    }
}
