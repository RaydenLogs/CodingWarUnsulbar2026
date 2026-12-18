
import java.util.Scanner;

public class Soal1 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int kantong[] = {in.nextInt(), in.nextInt(), in.nextInt(), in.nextInt()};
        int jefri = 0, nichol = 0;

        int dipilih = 0, lastInndex = 0;

        for (int i = 0; i < kantong.length; i++) {
            for (int j = 0; j < kantong.length; j++) {
                if (dipilih < kantong[j]) {
                    dipilih = kantong[j];
                    lastInndex = j;
                }
            }

            kantong[lastInndex] = 0;

            if (jefri < nichol) {
                jefri += dipilih;
                System.out.println("jefri mendapat " + dipilih + ", total : "+jefri);
            } else {
                nichol += dipilih;
                System.out.println("nichol mendapat " + dipilih + ", total : "+nichol);
            }

            dipilih = 0;
        }
        System.out.println("selisih: "+(jefri < nichol ? nichol - jefri : jefri - nichol));
    }
}
