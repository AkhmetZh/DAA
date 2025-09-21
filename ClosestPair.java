import java.util.*;

class Point {
    double x, y;
    Point(double x, double y) { this.x = x; this.y = y; }
}

public class ClosestPair {
    public static double closest(Point[] points) {
        Point[] sortedX = points.clone();
        Arrays.sort(sortedX, Comparator.comparingDouble(p -> p.x));
        return closestRec(sortedX);
    }

    private static double closestRec(Point[] pts) {
        int n = pts.length;
        if (n <= 3) return brute(pts);

        int mid = n / 2;
        Point midPoint = pts[mid];

        double dLeft = closestRec(Arrays.copyOfRange(pts, 0, mid));
        double dRight = closestRec(Arrays.copyOfRange(pts, mid, n));
        double d = Math.min(dLeft, dRight);

        List<Point> strip = new ArrayList<>();
        for (Point p : pts) {
            if (Math.abs(p.x - midPoint.x) < d) strip.add(p);
        }

        strip.sort(Comparator.comparingDouble(p -> p.y));

        for (int i = 0; i < strip.size(); i++) {
            for (int j = i + 1; j < strip.size() && (strip.get(j).y - strip.get(i).y) < d; j++) {
                d = Math.min(d, distance(strip.get(i), strip.get(j)));
            }
        }
        return d;
    }

    private static double brute(Point[] pts) {
        double min = Double.MAX_VALUE;
        for (int i = 0; i < pts.length; i++)
            for (int j = i + 1; j < pts.length; j++)
                min = Math.min(min, distance(pts[i], pts[j]));
        return min;
    }

    private static double distance(Point a, Point b) {
        double dx = a.x - b.x, dy = a.y - b.y;
        return Math.sqrt(dx * dx + dy * dy);
    }
}
