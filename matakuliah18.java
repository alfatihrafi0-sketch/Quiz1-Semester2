public class matakuliah18 {
    String kodeMK;
    String namaMK;
    int sks;
    dosen18[] dosenPengampu;
    int jumlahDosen = 0;

    public matakuliah18(String kodeMK, String namaMK, int sks, int jumlahDosenMax) {
        this.kodeMK = kodeMK;
        this.namaMK = namaMK;
        this.sks = sks;
        dosenPengampu = new dosen18[jumlahDosenMax];
    }
    public void tampilkanInfo() {
        System.out.println("Kode MK: " + kodeMK);
        System.out.println("Nama MK: " + namaMK);
        System.out.println("SKS: " + sks);
        System.out.println("Dosen Pengampu:");

        for (int i = 0; i < jumlahDosen; i++) {
            dosenPengampu[i].tampilkanInfo();
        }
    }
    public void ubahNamaMK(String namaMKBaru) {
        namaMK = namaMKBaru;
    }
    public void ubahSKS(int SKS) {
        if (SKS > 2) {
            sks = SKS;
        } else {
            System.out.println("SKS tidak boleh kurang dari 2");
        }
    }
    public void tambahDosen(dosen18 dosen) {
        if (jumlahDosen < dosenPengampu.length) {
            dosenPengampu[jumlahDosen] = dosen;
            jumlahDosen++;
        } else {
            System.out.println("Dosen pengampu sudah penuh");
        }
    }
}
