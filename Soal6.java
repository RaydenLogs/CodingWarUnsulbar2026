import java.util.Scanner;

public class Soal6 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int N = in.nextInt(), M = in.nextInt();
        int tim = 1, skor = Integer.MIN_VALUE;

        for (int i = 1; i <= N; i++) {
            int total = 0, min = Integer.MAX_VALUE, max = Integer.MIN_VALUE;
            for (int j = 0; j < M; j++) {
                int newSkor = in.nextInt();
                total += newSkor;
                if (min > newSkor) min = newSkor;
                if (max < newSkor) max = newSkor;
            }
            total -= (min + max);
            if (total > skor) {
                tim = i;
                skor = total;
            }
        }

        System.out.println(tim + " " + skor);
    }
}