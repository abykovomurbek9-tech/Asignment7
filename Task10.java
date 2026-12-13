import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Task10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        ArrayList<String> words = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            words.add(sc.next());
        }

        words.removeIf(w -> w.length() < 4);
        Collections.sort(words);

        for (int i = 0; i < words.size(); i++) {
            System.out.print(words.get(i) + (i < words.size() - 1 ? " " : ""));
        }
    }
}