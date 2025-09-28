package closest.algoritm;

import metrics.algoritm.Metrics;
import java.util.Arrays;
import java.util.Comparator;

public class PairClosest {

    // === Публичный API ===
    public static double closestPair(Point[] points, Metrics m) {
        // сортируем точки по x
        Point[] pts = points.clone();
        Arrays.sort(pts, Comparator.comparingDouble(p -> p.x));

        // вспомогательный массив для merge по y
        Point[] aux = new Point[pts.length];
        return closestPairRec(pts, 0, pts.length - 1, aux, m);
    }

    // === Рекурсивный helper ===
    private static double closestPairRec(Point[] pts, int left, int right, Point[] aux, Metrics m) {
        if (right - left <= 3) {
            return bruteForce(pts, left, right, m);
        }

        int mid = (left + right) / 2;
        double dLeft = closestPairRec(pts, left, mid, aux, m);
        double dRight = closestPairRec(pts, mid + 1, right, aux, m);
        double d = Math.min(dLeft, dRight);

        // слияние по y
        mergeByY(pts, left, mid, right, aux);

        // проверяем "полосу"
        return Math.min(d, stripClosest(pts, left, right, mid, d, m));
    }

    // === Brute-force для маленьких массивов ===
    private static double bruteForce(Point[] pts, int left, int right, Metrics m) {
        double minDist = Double.POSITIVE_INFINITY;
        for (int i = left; i <= right; i++) {
            for (int j = i + 1; j <= right; j++) {
                m.incComparisons();
                minDist = Math.min(minDist, pts[i].distance(pts[j]));
            }
        }
        return minDist;
    }

    // === Merge по y ===
    private static void mergeByY(Point[] pts, int left, int mid, int right, Point[] aux) {
        int i = left, j = mid + 1, k = left;
        while (i <= mid && j <= right) {
            if (pts[i].y <= pts[j].y) {
                aux[k++] = pts[i++];
            } else {
                aux[k++] = pts[j++];
            }
        }
        while (i <= mid) aux[k++] = pts[i++];
        while (j <= right) aux[k++] = pts[j++];
        for (i = left; i <= right; i++) {
            pts[i] = aux[i];
        }
    }

    // === Проверка точек в "полосе" (strip) ===
    private static double stripClosest(Point[] pts, int left, int right, int mid, double d, Metrics m) {
        Point midPoint = pts[mid];
        Point[] strip = new Point[right - left + 1];
        int sz = 0;

        for (int i = left; i <= right; i++) {
            if (Math.abs(pts[i].x - midPoint.x) < d) {
                strip[sz++] = pts[i];
            }
        }

        // проверяем соседей (до 7)
        double minDist = d;
        for (int i = 0; i < sz; i++) {
            for (int j = i + 1; j < sz && (strip[j].y - strip[i].y) < minDist; j++) {
                m.incComparisons();
                minDist = Math.min(minDist, strip[i].distance(strip[j]));
            }
        }
        return minDist;
    }
}
