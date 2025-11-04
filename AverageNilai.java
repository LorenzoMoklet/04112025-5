import java.util.Scanner;
public class AverageNilai {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan jumlah nilai yang akan dihitung: ");
        int jumlahNilai = input.nextInt();

        double total = 0;

        for (int i = 1; i <= jumlahNilai; i++) {
            System.out.print("Masukkan nilai ke-" + i + ": ");
            double nilai = input.nextDouble();
            total += nilai;
        }

        double rataRata = total / jumlahNilai;
        System.out.println("Rata-rata nilai adalah: " + rataRata);

        input.close();
    }
    
}
