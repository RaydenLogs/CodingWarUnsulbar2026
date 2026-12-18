
import java.util.Scanner;

public class Soal2 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int N = in.nextInt(), total = 0, Default = 0;
        for (int i = 1; i < N; i++) total += in.nextInt();
        for (int i = 1; i <= N; i++) Default += i;
        System.out.println(Default-total);
    }
}
