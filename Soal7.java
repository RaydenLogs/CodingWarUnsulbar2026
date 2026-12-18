import java.util.Scanner;

public class Soal7 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int teratai = in.nextInt(), bisaDitempuh = 0;
        boolean lompat = true;

        for (int i = 0; i < teratai; i++) {
            int efek = in.nextInt();
            if (i > bisaDitempuh) lompat = false;
            else if (i + efek > bisaDitempuh) bisaDitempuh = i + efek;
        }

        System.out.println(lompat);
    }
}