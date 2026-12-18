
import java.util.Scanner;

public class Soal4 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String text = in.nextLine();

        System.out.println("method 1: "+cariKata(text));
        System.out.println("method 2: "+cariKata2(text));
    }

    static int cariKata(String Text) {
        String result = Text, tmp = "";
        for (int i = 0; i < Text.length(); i++) {
            if (Text.charAt(i) == ' ') {
                if (!tmp.isEmpty() && result.length() > tmp.length()) {
                    result = tmp;
                }
                tmp = "";
            } else {
                tmp += Text.charAt(i);
            }
        }
        if (!tmp.isEmpty() && result.length() > tmp.length()) {
            result = tmp;
        }
        return result.length();
    }

    //Simplify (method split)
    static int cariKata2(String kalimat) {
        int min = Integer.MAX_VALUE;
        for (String kata : kalimat.split(" ")) {
            if (!kata.isEmpty() && kata.length() < min) min = kata.length();
        }
        return min;
    }
}
