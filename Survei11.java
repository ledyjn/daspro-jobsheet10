import java.util.Scanner;

public class Survei11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] survei = new int[10][6];

        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 6; j++) {
                System.out.print("Responden ke-" + (i + 1) + ", Pertanyaan ke-" + (j + 1) + ": ");
                survei[i][j] = sc.nextInt();
            }
        }

        for (int i = 0; i < 10; i++) {
            double total = 0;
            for (int j = 0; j < 6; j++) {
                total = total + survei[i][j];
            }
            double rataResponden = total / 6;
            System.out.println("Rata-rata responden ke-" + (i + 1) + " = " + rataResponden);
        }

        for (int j = 0; j < 6; j++) {
            double total = 0;
            for (int i = 0; i < 10; i++) {
                total = total + survei[i][j];
            }
            double rataPertanyaan = total / 10;
            System.out.println("Rata-rata pertanyaan ke-" + (j + 1) + " = " + rataPertanyaan);
        }

        sc.close();
    }
}