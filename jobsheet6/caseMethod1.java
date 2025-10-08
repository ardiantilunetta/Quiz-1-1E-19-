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
    }
}
