public class Main {
    public static void main(String[] args) {
        
        int[] arr = {2, 4, 1, 6, 2, 6, 8, 7};
        int k = 2;
        int result = DeterministicSelect.select(arr, k);
        System.out.println(k + "-th smallest: " + result);

        Point[] points = {
                new Point(2, 3),
                new Point(1, 3),
                new Point(4, 5),
                new Point(2, 1),
                new Point(7, 6),
                new Point(3, 9)
        };
        double dist = ClosestPair.closest(points);
        System.out.println("Closest pair distance:  " + dist);
    }
}
