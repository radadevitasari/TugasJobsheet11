import java.util.Scanner;

public class Tugas19 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int jumlahResponden = 10;
        int jumlahPertanyaan = 6;

        int[][] survey = new int[jumlahResponden][jumlahPertanyaan];

        System.out.println("INPUT NILAI SURVEI (1-5)");
        for (int i = 0; i < jumlahResponden; i++) {
            System.out.println("Responden " + (i + 1));
            for (int j = 0; j < jumlahPertanyaan; j++) {
                System.out.print("Pertanyaan " + (j + 1) + " = ");
                survey[i][j] = input.nextInt();
            }
            System.out.println();
        }
        
        System.out.println("\n==============================================================");
        System.out.println("                    TABEL HASIL SURVEI");
        System.out.println("==============================================================");
        System.out.print("Responden |");

        for (int j = 0; j < jumlahPertanyaan; j++) {
            System.out.printf("  P%-3d", j + 1);
        }
        System.out.println("  |  Rata-rata");
        System.out.println("--------------------------------------------------------------");

        for (int i = 0; i < jumlahResponden; i++) {
            System.out.printf("   %-6d |", (i + 1));
            double total = 0;
            for (int j = 0; j < jumlahPertanyaan; j++) {
                System.out.printf("   %-2d ", survey[i][j]);
                total += survey[i][j];
            }
            double rata = total / jumlahPertanyaan;
            System.out.printf(" |   %.2f\n", rata);
        }
        System.out.println("--------------------------------------------------------------");
        System.out.println("\nRATA-RATA PER PERTANYAAN:");
        for (int j = 0; j < jumlahPertanyaan; j++) {
            double total = 0;
            for (int i = 0; i < jumlahResponden; i++) {
                total += survey[i][j];
            }
            double rata = total / jumlahResponden;
            System.out.printf("P%d = %.2f\n", (j + 1), rata);
        }
        double totalKeseluruhan = 0;
        for (int i = 0; i < jumlahResponden; i++) {
            for (int j = 0; j < jumlahPertanyaan; j++) {
                totalKeseluruhan += survey[i][j];
            }
        }

        double rataTotal = totalKeseluruhan / (jumlahResponden * jumlahPertanyaan);
        System.out.println("\nRata-rata keseluruhan = " + String.format("%.2f", rataTotal));
        input.close();
    }
}
    
