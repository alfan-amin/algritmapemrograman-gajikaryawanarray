import java.util.Scanner;

public class GajiKaryawanArray {
    public static void main(String[] args){
        try (Scanner input = new Scanner(System.in)){

            double[] gaji = {5000000, 6500000, 9500000};
            double[] persenLembur = {0.30, 0.32, 0.34, 0.36, 0.38};

            char golongan;
            int jamLembur;
            int indexGaji = -1;
            int indexLembur = -1;

            double gajiPokok;
            double gajiLembur;
            double jumlahPenghasilan;

            System.out.println("Masukkan Golngan Karyawan (A/B/C) : ");
            golongan = input.next().charAt(0);

            System.out.println("Masukkan Jam Lembur : ");
            jamLembur = input.nextInt();

            // Menentukan index gaji berdasarkan golongan
            if (golongan == 'A' || golongan == 'a') {
                indexGaji = 0;
            } else if (golongan == 'B' || golongan == 'b') {
                indexGaji = 1;
            } else if (golongan == 'C' || golongan == 'c') {
                indexGaji = 2;
            } else {
                System.out.println("Golongan tidak valid !");
                return;
            }

            // Menentukan index persen lembur berdasarkan jam lembur
            if (jamLembur == 1) {
                indexLembur = 0;
            }else if (jamLembur == 2) {
                indexLembur = 1;
            }else if (jamLembur == 3) {
                indexLembur = 2;
            }else if (jamLembur == 4) {
                indexLembur = 3;
            }else if (jamLembur >= 5) {
                indexLembur = 4;
            }else {
                indexLembur = -1;
            }

            // Mengambil gaji pokok dari array gaji
            gajiPokok = gaji[indexGaji];

            //Menghitung gaji lembur
            if (indexLembur == -1) {
                gajiLembur = 0;
            }else {
                gajiLembur = jamLembur * persenLembur[indexLembur] * gajiPokok;
            }

            //Menghitung jumlah penghasilan
            jumlahPenghasilan = gajiPokok + gajiLembur;

            System.out.println();
            System.out.printf("Gaji Pokok         : Rp. %,.0f%n", gajiPokok);
            System.out.printf("Gaji Lembur        : Rp. %,.0f%n", gajiLembur);
            System.out.printf("Jumlah Penghasilan : Rp. %,.0f%n", jumlahPenghasilan);
        }
    }
    
}
