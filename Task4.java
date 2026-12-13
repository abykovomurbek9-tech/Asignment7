import java.util.ArrayList;
import java.util.Locale;
import java.util.Scanner;

public class Task4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in).useLocale(Locale.US);
        int n = sc.nextInt();
        ArrayList<Double> list = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            list.add(sc.nextDouble());
        }

        int count = 0;
        double sum = 0.0;
        for (double num : list) {
            if (num < 0) {
                count++;
                sum += num;
            }
        }

        System.out.printf(Locale.US, "%d %.2f%n", count, sum);
    }
}