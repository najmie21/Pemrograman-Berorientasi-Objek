import java.util.Scanner; 

class Buku {
    private String judul;
    private String pengarang;
    private int tahunTerbit;
    private int idBuku;
    private boolean isTersedia;

    public Buku(String judul, String pengarang, int tahunTerbit, int idBuku) {
        this.judul = judul;
        this.pengarang = pengarang;
        this.tahunTerbit = tahunTerbit;
        this.idBuku = idBuku;
        this.isTersedia = true;
    }

    public String getJudul() { return judul; }
    public int getIdBuku() { return idBuku; }
    public boolean isTersedia() { return isTersedia; }
    public void setStatus(boolean status) { this.isTersedia = status; }

    public void tampil() {
        System.out.println("ID: " + idBuku + " | Judul: " + judul + 
            " | Pengarang: " + pengarang + " | Tahun: " + tahunTerbit +
            " | Status: " + (isTersedia ? "Tersedia" : "Dipinjam"));
    }
}

class Anggota {
    protected String nama;
    protected String nim;
    protected int totalPinjam = 0;
    protected final int LIMIT = 2; 
    public Anggota(String nama, String nim) {
        this.nama = nama;
        this.nim = nim;
    }
}

class Mahasiswa extends Anggota {
    public Mahasiswa(String nama, String nim) {
        super(nama, nim);
    }

    public void cariBuku(Buku[] daftar, String judul) {
        boolean found = false;
        for (Buku b : daftar) {
            if (b.getJudul().equalsIgnoreCase(judul)) {
                b.tampil();
                found = true;
            }
        }
        if (!found) System.out.println("Buku tidak ditemukan.");
    }

    public void pinjamBuku(Buku buku) {
        if (totalPinjam >= LIMIT) {
            System.out.println("Gagal! Sudah mencapai batas maksimal (" + LIMIT + " buku).");
            return;
        }
        if (buku.isTersedia()) {
            buku.setStatus(false);
            totalPinjam++;
            System.out.println("Berhasil pinjam: " + buku.getJudul());
        } else {
            System.out.println("Buku '" + buku.getJudul() + "' sedang dipinjam.");
        }
    }

    

    public void kembalikanBuku(Buku[] daftar, String judul, int hari) {
        for (Buku b : daftar) {
            if (b.getJudul().equalsIgnoreCase(judul)) {
                if (totalPinjam > 0) totalPinjam--;
                b.setStatus(true);
                int denda = hari * 7000;
                System.out.println("Buku '" + b.getJudul() + "' berhasil dikembalikan via Judul.");
                if (hari > 0) System.out.println("Total Denda: Rp" + denda);
                else System.out.println("Tepat waktu, tidak ada denda.");
                return;
            }
        }
        System.out.println("Buku dengan judul tersebut tidak ditemukan.");
    }

    public void kembalikanBuku(Buku[] daftar, int id, int hari) {
        for (Buku b : daftar) {
            if (b.getIdBuku() == id) {
                if (totalPinjam > 0) totalPinjam--;
                b.setStatus(true);
                int denda = hari * 7000;
                System.out.println("Buku '" + b.getJudul() + "' berhasil dikembalikan via ID.");
                if (hari > 0) System.out.println("Total Denda: Rp" + denda);
                else System.out.println("Tepat waktu, tidak ada denda.");
                return;
            }
        }
        System.out.println("Buku dengan ID tersebut tidak ditemukan.");
    }

    
}

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Buku[] daftar = {
            new Buku("OOP Java", "Deitel", 2021, 101),
            new Buku("Basis Data", "Silberschatz", 2019, 102),
            new Buku("Jaringan Komputer", "Diva", 2020, 103),
            new Buku("Algoritma", "Cormen", 2018, 104),
            new Buku("Statistika", "Deon", 2024, 105),
            new Buku("Pemrograman", "John Doe", 2023, 106),
            new Buku("Struktur Data", "Jane Lay", 2022, 107)
        };

        System.out.println("=== DATA ANGGOTA ===");
        System.out.print("Masukkan Nama: ");
        String nama = input.nextLine();
        System.out.print("Masukkan NIM: ");
        String nim = input.nextLine();
        Mahasiswa mhs = new Mahasiswa(nama, nim);

        int pilihan;
        do {
            System.out.println("\n=== MENU PERPUSTAKAAN ===");
            System.out.println("1. Tampilkan Daftar Buku");
            System.out.println("2. Cari Buku");
            System.out.println("3. Pinjam Buku");
            System.out.println("4. Kembalikan Buku");
            System.out.println("0. Keluar");
            System.out.print("Pilih: ");
            pilihan = input.nextInt();
            input.nextLine(); 

            switch (pilihan) {
                case 1:
                    for (Buku b : daftar) b.tampil();
                    break;
                case 2:
                    System.out.print("Judul buku dicari: ");
                    String JudulDiCari = input.nextLine();
                    mhs.cariBuku(daftar, JudulDiCari);
                    break;
                case 3:
                    System.out.print("Judul buku ingin dipinjam: ");
                    String JudulDiPinjam = input.nextLine();
                    boolean ketemu = false;
                    for (Buku b : daftar) {
                        if(b.getJudul().equalsIgnoreCase(JudulDiPinjam)) {
                            mhs.pinjamBuku(b);
                            ketemu = true;
                            break;
                        }
                    }
                    if(!ketemu) System.out.println("Buku tidak ditemukan.");
                    break;
                case 4:
                    System.out.println("Pengembalian berdasarkan:");
                    System.out.println("1. Judul");
                    System.out.println("2. ID");
                    System.out.print("Pilih cara pengembalian: ");
                    int cara = input.nextInt(); input.nextLine();

                    System.out.print("Jumlah hari terlambat: ");
                    int HariTerlambat = input.nextInt(); input.nextLine();
                    if (cara == 1) {
                        System.out.print("Masukkan Judul: ");
                        String judul = input.nextLine();
                        mhs.kembalikanBuku(daftar, judul, HariTerlambat);
                    } else {
                        System.out.print("Masukkan ID: ");
                        int id = input.nextInt();
                        mhs.kembalikanBuku(daftar, id, HariTerlambat);
                    }
                    break;
            }
        } while (pilihan != 0);
    }
}