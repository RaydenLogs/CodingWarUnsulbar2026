import java.util.Scanner;

public class Soal3 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String text = in.nextLine(), result = "";
        boolean caps = false;

        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (c == '*') caps = !caps;
            else if (c == '<') {
                if (!result.isEmpty()) result = result.substring(0, result.length() - 1);
            } else {
                result += caps ? Character.toUpperCase(c) : c;
            }
        }

        System.out.println(result.isEmpty() ? "KOSONG" : result);
    }
}
