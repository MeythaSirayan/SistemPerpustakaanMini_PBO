public class Buku {
    private int id;
    private String judul;
    private String penulis;
    private int stok;

    public Buku(int id, String judul, String penulis, int stok) {
        this.id = id;
        this.judul = judul;
        this.penulis = penulis;
        this.stok = stok;
    }

    public int getId() {
        return id;
    }

    public String getJudul() {
        return judul;
    }

    public String getPenulis() {
        return penulis;
    }

    public int getStok() {
        return stok;
    }

    public void kurangiStok() {
        stok--;
    }

    public void tambahStok() {
        stok++;
    }

    public void tampilBuku() {
        System.out.println(id + ". " + judul + " | " + penulis + " | Stok: " + stok);
    }
}