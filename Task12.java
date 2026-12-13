import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Task12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        ArrayList<Integer> odds = new ArrayList<>();
        ArrayList<Integer> evens = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            int val = sc.nextInt();
            if (val % 2 != 0) {
                odds.add(val);
            } else {
                evens.add(val);
            }
        }

        Collections.sort(odds);
        evens.sort(Collections.reverseOrder());

        odds.addAll(evens);

        for (int i = 0; i < odds.size(); i++) {
            System.out.print(odds.get(i) + (i < odds.size() - 1 ? " " : ""));
        }
    }
}