public class matakuliahMain18 {
     public static void main(String[] args) {

        dosen18 dosen1 = new dosen18("12536265", "agus", 2010, "S2", "Informatika");
        dosen18 dosen2 = new dosen18("12732258", "sari", 2020, "S3", "Basis Data");

        matakuliah18 mk = new matakuliah18("738272621", "Algoritma", 3, 2);

        mk.tambahDosen(dosen1);
        mk.tambahDosen(dosen2);
        mk.tampilkanInfo();
        mk.ubahNamaMK("Algoritma dan Struktur Data");
        mk.ubahSKS(4);

        System.out.println("Setelah diubah:");
        mk.tampilkanInfo();
    }
}

