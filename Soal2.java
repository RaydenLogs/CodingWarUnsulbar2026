
import java.util.Scanner;

public class Soal2 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int N = in.nextInt();
        int arr[] = new int[N];

        for (int i = 0; i < arr.length-1; i++) {
            arr[i] = in.nextInt();
            if (arr[i]<1 && arr[i]>arr.length) {
                System.out.println("diluar rentang jumlah bola, input ulang!");
                i--;
            }
        }

        for (int i = 0; i < N; i++) {
            if (i+1 != arr[i]) {
                System.out.println(i+1);
                break;
            }
        }
    }
}
