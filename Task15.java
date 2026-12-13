import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.StringTokenizer;

public class Task15 {
    static class Point {
        long x;
        int index;

        Point(long x, int index) {
            this.x = x;
            this.index = index;
        }
    }

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine().trim());
        ArrayList<Point> points = new ArrayList<>(n);

        StringTokenizer st = new StringTokenizer(br.readLine());
        for (int i = 1; i <= n; i++) {
            points.add(new Point(Long.parseLong(st.nextToken()), i));
        }

        points.sort(Comparator.comparingLong(p -> p.x));

        long minDiff = Long.MAX_VALUE;
        int idx1 = -1, idx2 = -1;

        for (int i = 0; i < n - 1; i++) {
            long diff = points.get(i + 1).x - points.get(i).x;
            if (diff < minDiff) {
                minDiff = diff;
                idx1 = points.get(i).index;
                idx2 = points.get(i + 1).index;
            }
        }

        System.out.println(minDiff);
        System.out.println(idx1 + " " + idx2);
    }
}