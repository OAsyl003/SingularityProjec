import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.Comparator;
import java.util.Collections;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        List<Integer> list = new ArrayList<Integer>();
        int a = sc.nextInt();
        for(int i = 0; i < a; i++){
            list.add(sc.nextInt());
        }
        Collections.sort(list, Comparator.comparing());
        String listS = list.toString();

        System.out.println(listS);

    }
}