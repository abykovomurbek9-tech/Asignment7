import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Task8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        ArrayList<Integer> list = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            list.add(sc.nextInt());
        }

        int minModified = Collections.min(list);
        int originalMin = minModified / 2;

        for (int i = 0; i < list.size(); i++) {
            int restored = list.get(i) - originalMin;
            System.out.print(restored + (i < list.size() - 1 ? " " : ""));
        }
    }
}