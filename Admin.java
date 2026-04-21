public class Admin extends User {

    public Admin(String nama, String nim) {
        super(nama, nim);
    }

    public void tambahBuku(Perpustakaan p, Buku b) {
        p.tambahBuku(b);
    }
}