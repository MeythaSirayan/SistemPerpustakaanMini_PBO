import java.util.ArrayList;

public class Perpustakaan {

    private ArrayList<Buku> daftarBuku;

    public Perpustakaan() {
        daftarBuku = new ArrayList<>();
    }

    public void tambahBuku(Buku buku) {
        daftarBuku.add(buku);
    }

    public void tampilSemuaBuku() {

        System.out.println("\n==============================================");
        System.out.println("              DAFTAR BUKU");
        System.out.println("==============================================");
        System.out.println("ID\tJudul\t\tPenulis\t\tStok");
        System.out.println("----------------------------------------------");

        for (Buku b : daftarBuku) {
            System.out.println(
                b.getId() + "\t" +
                b.getJudul() + "\t\t" +
                b.getPenulis() + "\t\t" +
                b.getStok()
            );
        }

        System.out.println("==============================================");
    }

    // Overloading
    public Buku cariBuku(int id) {
        for (Buku b : daftarBuku) {
            if (b.getId() == id) {
                return b;
            }
        }
        return null;
    }

    public Buku cariBuku(String judul) {
        for (Buku b : daftarBuku) {
            if (b.getJudul().equalsIgnoreCase(judul)) {
                return b;
            }
        }
        return null;
    }
}