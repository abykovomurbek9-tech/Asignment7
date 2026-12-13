import java.util.ArrayList;
import java.util.Scanner;

public class Task7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        ArrayList<Integer> unique = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            int val = sc.nextInt();
            if (!unique.contains(val)) {
                unique.add(val);
            }
        }

        for (int i = 0; i < unique.size(); i++) {
            System.out.print(unique.get(i) + (i < unique.size() - 1 ? " " : ""));
        }
    }
}