import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Task9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> list = new ArrayList<>();

        while (sc.hasNextInt()) {
            int num = sc.nextInt();
            if (num == 0) break;
            if (num > 0) {
                list.add(num);
            }
        }

        Collections.reverse(list);

        for (int i = 0; i < list.size(); i++) {
            System.out.print(list.get(i) + (i < list.size() - 1 ? " " : ""));
        }
    }
}