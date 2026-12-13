import java.util.ArrayList;
import java.util.Scanner;

public class Task2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        ArrayList<String> words = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            words.add(sc.next());
        }

        int count = 0;
        for (String w : words) {
            if (w.startsWith("A")) {
                count++;
            }
        }

        System.out.println(count);
    }
}