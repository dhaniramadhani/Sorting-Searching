import java.util.Scanner;

public class Mahasiswa24Demo {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        MahasiswaBerprestasi24 list = new MahasiswaBerprestasi24();

        System.out.print("Masukkan jumlah mahasiswa: ");
        int jumlah = sc.nextInt();
        sc.nextLine();

        for(int i = 0; i < jumlah; i++){
            System.out.println("\nData Mahasiswa ke-" + (i+1));

            System.out.print("NIM   : ");
            String nim = sc.nextLine();

            System.out.print("Nama  : ");
            String nama = sc.nextLine();

            System.out.print("Kelas : ");
            String kelas = sc.nextLine();

            System.out.print("IPK   : ");
            double ipk = sc.nextDouble();
            sc.nextLine();

            Mahasiswa24 m = new Mahasiswa24(nim, nama, kelas, ipk);
            list.tambah(m);
        }
       System.out.println("\n=== Data Awal ===");
        list.tampil();


        System.out.println("\n=== Pencarian Sequential ===");
        System.out.print("Masukkan IPK yang dicari: ");
        double cari = sc.nextDouble();

        int posisi = list.sequentialSearch(cari);
        list.tampilPosisi(cari, posisi);
        list.tampilDataSearch(cari, posisi);

    
        list.bubbleSort();
        System.out.println("\n=== Data Setelah Bubble Sort (DESC) ===");
        list.tampil();

       
        list.selectionSort();
        System.out.println("\n=== Data Setelah Selection Sort (ASC) ===");
        list.tampil();

       
        System.out.println("\n=== Pencarian Binary Search ===");
        System.out.print("Masukkan IPK yang dicari: ");
        double cari2 = sc.nextDouble();

        int posisi2 = list.findBinarySearch(cari2, 0, list.idx - 1);
        list.tampilPosisi(cari2, posisi2);
        list.tampilDataSearch(cari2, posisi2);

        
        list.insertionSortDESC();
        System.out.println("\n=== Data Setelah Insertion Sort (DESC) ===");
        list.tampil();
    }
    
}