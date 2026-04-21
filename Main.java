import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        Perpustakaan p = new Perpustakaan();
        Admin admin = new Admin("Petugas", "001");

        admin.tambahBuku(p, new Buku(1, "Bumi Manusia", "Pramodya Ananta Toer", 5));
        admin.tambahBuku(p, new Buku(2, "Perempuan yang Menangis Kepada Bulan Hitam", "Dian Purnomo", 3));
        admin.tambahBuku(p, new Buku(3, "Sunset Bersama Rosie", "Tere Liye", 4));
        admin.tambahBuku(p, new Buku(4, "The Alchemist", "Paulo Coelho", 4));
        admin.tambahBuku(p, new Buku(5, "Laut Bercerita", "Leila S Chudori", 4));
        admin.tambahBuku(p, new Buku(6, "Gadis Pantai", "Pramodya Ananta Toer", 4));
        

        System.out.print("Nama : ");
        String nama = input.nextLine();

        System.out.print("NIM : ");
        String nim = input.nextLine();

        System.out.print("Member (Biasa/Silver/Gold/Platinum): ");
        String level = input.nextLine();

        Mahasiswa m = new Mahasiswa(nama, nim, level);

        int pilih;

        do {
            System.out.println("\n=== MENU ===");
            System.out.println("1. Info");
            System.out.println("2. Lihat Buku");
            System.out.println("3. Pinjam Buku");
            System.out.println("4. Kembalikan Buku");
            System.out.println("5. Pinjaman");
            System.out.println("0. Keluar");
            System.out.print("Pilih : ");
            pilih = input.nextInt();

            if (pilih == 1) {
                m.tampilStatus();

            } else if (pilih == 2) {
                p.tampilSemuaBuku();

            } else if (pilih == 3) {
                System.out.print("ID Buku : ");
                int id = input.nextInt();

                Buku b = p.cariBuku(id);

                if (b != null) {
                    m.pinjamBuku(b);
                }

            } else if (pilih == 4) {
                System.out.print("ID Buku : ");
                int id = input.nextInt();

                System.out.print("Telat Hari : ");
                int telat = input.nextInt();

                Buku b = p.cariBuku(id);

                if (b != null) {
                    m.kembalikanBuku(b, telat);
                }

            } else if (pilih == 5) {
                m.lihatPinjaman();
            }

        } while (pilih != 0);

        input.close();
    }
}