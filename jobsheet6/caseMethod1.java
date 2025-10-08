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

        System.out.println("----- Mata Kuliah 1 : Algoritma dan Pemrograman-----");
        System.out.print("Nilai UTS\t: ");
        int uts = sc.nextInt();
        System.out.print("Nilai UAS\t: ");
        int uas = sc.nextInt();
        System.out.print("Nilai tugas\t: ");
        int tugas = sc.nextInt();
    }
}
