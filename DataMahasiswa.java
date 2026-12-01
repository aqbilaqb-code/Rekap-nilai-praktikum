import java.util.Scanner;

public class DataMahasiswa {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int jumlahMahasiswa = 0;
        int jumlahLulus = 0;
        double totalNilai = 0;
        double nilaiTertinggi = -1;
        String namaTertinggi = "";

        String lanjut = "IYA";

        System.out.println("==============================================");
        System.out.println("           REKAP NILAI PRAKTIKUM");
        System.out.println("==============================================");

        for (; lanjut.equalsIgnoreCase("IYA"); ) {
            System.out.print("\nNama mahasiswa ke-" + (jumlahMahasiswa + 1) + " : ");
            String nama = input.nextLine();

            int tugas = 0;
            int kuis = 0;
            int uts = 0;

            for (;;) {
                System.out.print("Nilai tugas : ");
                tugas = input.nextInt();
                if (tugas >= 0 && tugas <= 100) {
                    break;
                }
                System.out.println("Nilai harus 0 sampai 100.");
            }
            for (;;) {
                System.out.print("Nilai kuis : ");
                kuis = input.nextInt();
                if (kuis >= 0 && kuis <= 100) {
                    break;
                }
                System.out.println("Nilai harus 0 sampai 100.");
            }
            for (;;) {
                System.out.print("Nilai UTS : ");
                uts = input.nextInt();
                if (uts >= 0 && uts <= 100) {
                    break;
                }
                System.out.println("Nilai harus 0 sampai 100.");
            }
            System.out.print("[Bonus asistensi? IYA/TIDAK] ");
            String asistensi = input.next();
            input.nextLine();

            double nilaiAkhir = tugas * 0.3 + kuis * 0.3 + uts * 0.4;
            double bonus = 0;

            if (asistensi.equalsIgnoreCase("IYA")) {
                bonus = 4.5;
            }
            nilaiAkhir = nilaiAkhir + bonus;
            String grade;
            if (nilaiAkhir >= 85) {
                grade = "A";
            } else if (nilaiAkhir >= 75) {
                grade = "B";
            } else if (nilaiAkhir >= 60) {
                grade = "C";
            } else if (nilaiAkhir >= 50) {
                grade = "D";
            } else {
                grade = "E";
            }
            String status;
            if (nilaiAkhir >= 50) {
                status = "LULUS";
                jumlahLulus++;
            } else {
                status = "TIDAK LULUS";
            }
            System.out.printf("Bonus asistensi : %.1f%n", bonus);
            System.out.printf("Nilai akhir     : %.1f | Grade %s | %s%n",
                    nilaiAkhir, grade, status);

            jumlahMahasiswa++;
            totalNilai = totalNilai + nilaiAkhir;
            if (nilaiAkhir > nilaiTertinggi) {
                nilaiTertinggi = nilaiAkhir;
                namaTertinggi = nama;
            }
            System.out.print("Lanjut input data mahasiswa? (IYA/TIDAK) : ");
            lanjut = input.nextLine();
        }
        if (jumlahMahasiswa > 0) {
            double rataRata = totalNilai / jumlahMahasiswa;
            System.out.println("\n----------------------------------------------");
            System.out.println("                 REKAP KELAS");
            System.out.println("----------------------------------------------");
            System.out.println("Jumlah mahasiswa : " + jumlahMahasiswa);
            System.out.printf("Rata-rata kelas  : %.1f%n", rataRata);
            System.out.printf("Nilai tertinggi  : %s (%.1f)%n",
                    namaTertinggi, nilaiTertinggi);
            System.out.println("Jumlah lulus     : " + jumlahLulus
                    + " dari " + jumlahMahasiswa);
            System.out.println("----------------------------------------------");
        } else {
            System.out.println("\nBelum ada data mahasiswa.");
        }
        input.close();
    }
}