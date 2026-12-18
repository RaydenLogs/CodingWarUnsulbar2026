
import java.util.Scanner;

public class Soal8 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String romawi = in.next();

        System.out.println(cara1(romawi));
        System.out.println(cara2(romawi));
    }

    static int cara1(String teks){
        int total = 0, prev = 0;

        for (int i = teks.length() - 1; i >= 0; i--) {
            int cur = 0;
            switch (teks.charAt(i)) {
                case 'I': cur = 1; break;
                case 'V': cur = 5; break;
                case 'X': cur = 10; break;
                case 'L': cur = 50; break;
                case 'C': cur = 100; break;
                case 'D': cur = 500; break;
                case 'M': cur = 1000; break;
            }

            if (cur < prev) {
                total -= cur;
            } else {
                total += cur;
            }
            prev = cur;
        }
        return total;
    }

    // Simplify (method indexof)
    static int cara2(String teks){
        int[] nilai = {1, 5, 10, 50, 100, 500, 1000};
        int total = 0, prev = 0;

        for (int i = teks.length() - 1; i >= 0; i--) {
            int current = nilai["IVXLCDM".indexOf(teks.charAt(i))];
            total += current < prev ? -current : current;
            prev = current;
        }

        return total;
    }
}
