import java.util.ArrayList;
import java.util.Scanner;

public class Task3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();

        ArrayList<Integer> list1 = new ArrayList<>();
        ArrayList<Integer> list2 = new ArrayList<>();

        for (int i = 0; i < n; i++) list1.add(sc.nextInt());
        for (int i = 0; i < m; i++) list2.add(sc.nextInt());

        list1.addAll(list2);

        for (int i = 0; i < list1.size(); i++) {
            System.out.print(list1.get(i) + (i < list1.size() - 1 ? " " : ""));
        }
    }
}