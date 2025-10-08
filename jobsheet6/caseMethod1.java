package jobsheet6;
import java.util.Scanner;

public class caseMethod1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("----- INPUT DATA MAHASISWA -----");
        System.out.print("Masukkan nama mahasiswa\t: ");
        String nama = sc.nextLine();
        System.out.print("Masukkan NIM mahasiswa\t: ");
        long nim = sc.nextLong();

        System.out.println("----- Mata Kuliah 1 : Algoritma dan Pemrograman -----");
        System.out.print("Nilai UTS\t: ");
        int uts1 = sc.nextInt();
        System.out.print("Nilai UAS\t: ");
        int uas1 = sc.nextInt();
        System.out.print("Nilai tugas\t: ");
        int tugas1 = sc.nextInt();

        System.out.println("----- Mata Kuliah 2 : Struktur Data-----");
        System.out.print("Nilai UTS\t: ");
        int uts2 = sc.nextInt();
        System.out.print("Nilai UAS\t: ");
        int uas2 = sc.nextInt();
        System.out.print("Nilai tugas\t: ");
        int tugas2 = sc.nextInt();

        double nilaiAkhir1 = (uts1*0.3)+(uas1*0.4)+(tugas1*0.3);
        double nilaiAkhir2 = (uts2*0.3)+(uas2*0.4)+(tugas2*0.3);
        
        System.out.println("\n===== HASIL PENILAIAN AKADEMIK =====");
        System.out.println("Nama\t: "+nama);
        System.out.println("NIM\t: "+nim);
    }
    
    public static String statusMatkul(double nilaiAkhir) {
        if (nilaiAkhir>=60) {
            return "LULUS";
        } else {
            return "TIDAK LULUS";
        }
    }

    public static String nilaiHuruf(double nilaiAkhir) {
        if (nilaiAkhir>80 && nilaiAkhir<=100) {
            return "A";
        } else if (nilaiAkhir>73 && nilaiAkhir<=80) {
            return "B+";
        } else if (nilaiAkhir>65 && nilaiAkhir<=73) {
            return "B";
        } else if (nilaiAkhir>60 && nilaiAkhir<=65) {
            return "C+";
        } else if (nilaiAkhir>50 && nilaiAkhir<=60) {
            return "C";
        } else if (nilaiAkhir>39 && nilaiAkhir<=50) {
            return "D";
        } else {
            return "E";
        }
    }
    
}
