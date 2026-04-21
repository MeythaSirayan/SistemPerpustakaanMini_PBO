import java.util.ArrayList;

public class Mahasiswa extends User {

    private int maxPinjam;
    private ArrayList<Buku> pinjaman;
    private Member member;

    public Mahasiswa(String nama, String nim, String level) {
        super(nama, nim);
        pinjaman = new ArrayList<>();
        member = new Member(level);
        maxPinjam = hitungMaxPinjam();
    }

    private int hitungMaxPinjam() {
        char akhir = nim.charAt(nim.length() - 1);

        if (akhir >= '0' && akhir <= '3') {
            return 2;
        } else if (akhir >= '4' && akhir <= '6') {
            return 3;
        } else {
            return 5;
        }
    }

    public void tampilStatus() {
        tampilInfo();
        System.out.println("Member            : " + member.getLevel());
        System.out.println("Maksimal Pinjam   : " + maxPinjam + " buku");
        System.out.println("Sedang Dipinjam   : " + pinjaman.size() + " buku");
    }

    public void pinjamBuku(Buku buku) {

        if (pinjaman.size() >= maxPinjam) {
            System.out.println("Maaf, batas pinjam Anda sudah penuh.");
            System.out.println("Limit sesuai NIM : " + maxPinjam + " buku");
            return;
        }

        if (buku.getStok() > 0) {
            pinjaman.add(buku);
            buku.kurangiStok();

            System.out.println("Buku berhasil dipinjam.");
            System.out.println("Total pinjaman sekarang : " + pinjaman.size());
            System.out.println("Sisa slot pinjam        : " + (maxPinjam - pinjaman.size()));

        } else {
            System.out.println("Stok buku habis.");
        }
    }

    public void kembalikanBuku(Buku buku, int telat) {

        if (pinjaman.remove(buku)) {
            buku.tambahStok();

            double denda = telat * 5000;
            double diskon = denda * member.getDiskon();
            double bayar = denda - diskon;

            System.out.println("Buku berhasil dikembalikan.");
            System.out.println("Denda   : Rp" + denda);
            System.out.println("Diskon  : Rp" + diskon);
            System.out.println("Bayar   : Rp" + bayar);

        } else {
            System.out.println("Buku tidak sedang dipinjam.");
        }
    }

    public void lihatPinjaman() {
        System.out.println("=== Daftar Buku Dipinjam ===");

        if (pinjaman.isEmpty()) {
            System.out.println("Tidak ada buku.");
        } else {
            for (Buku b : pinjaman) {
                System.out.println("- " + b.getJudul());
            }
        }
    }
}