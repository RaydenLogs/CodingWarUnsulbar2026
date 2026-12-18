
import java.util.Scanner;

public class Soal5 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String text = in.next(), res = "";
        for (int i = 0; i < text.length(); i++) {
            res += text.charAt(in.nextInt());
        }
        System.out.println(res);
    }
}
