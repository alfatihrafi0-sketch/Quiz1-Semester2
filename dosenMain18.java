public class dosenMain18 {
    public static void main(String[] args) {
            dosen18 dosen = new dosen18("19343226", "Wahyuningtyas", 2015, "S2", "Informatika");
        dosen.tampilkanInfo();
 
        dosen.ubahProdi("Sistem Informasi");

        dosen.ubahPendidikan("S3");

        System.out.println("Setelah diubah:");
        dosen.tampilkanInfo();
    }
}
