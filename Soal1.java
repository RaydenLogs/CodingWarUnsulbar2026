
import java.util.Scanner;
public class Soal1 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int kantong[] = {in.nextInt(),in.nextInt(),in.nextInt(),in.nextInt()};
        int jefri = 0, nichol = 0;

        cara1(kantong, jefri, nichol);
        cara2(kantong);
        //Cara 3 (penyederhanaan cara ke 2)
        System.out.println("Hasil cara 3: "+((kantong[0]+kantong[1]+kantong[2]+kantong[3]) % 2 == 0 ? 0 : 1));
    }

    static void cara1(int arr[], int a, int b){
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i]; j++) {
                if (a<b) {
                    a++;
                }else{
                    b++;
                }
            }
        }
        System.out.println("Hasil cara 1: "+(a>b ? a-b : b-a));
    }
    
    static void cara2(int arr[]) {
        int total = 0;
        for (int i = 0; i < arr.length; i++) {
            total =+ arr[i];
        }
        System.out.println("Hasil cara 2: "+(total % 2 == 0 ? 0 : 1));
    }
}
