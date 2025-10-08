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
        
    }
    
    
}
