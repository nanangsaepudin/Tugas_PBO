/*
* Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
* Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
*/

/**
 *
 * @author LENOVO LOQ
 */

class Nilai {
    String npm;
    String nama;

    float nAbsen, nTugas, nUts, nUas, akhir;

    Nilai(String npm, String nama) {
        this.npm = npm;
        this.nama = nama;
    }

    void nilai(float absen, float tugas, float uts, float uas) {
        nAbsen = absen * 0.1f;
        nTugas = tugas * 0.2f;
        nUts = uts * 0.3f;
        nUas = uas * 0.4f;

        akhir = nAbsen + nTugas + nUts + nUas;
    }

    void cetakNilai() {
        System.out.println("NPM         : " + npm);
        System.out.println("Nama        : " + nama);
        System.out.println("Nilai Absen : " + nAbsen);
        System.out.println("Nilai Tugas : " + nTugas);
        System.out.println("Nilai UTS   : " + nUts);
        System.out.println("Nilai UAS   : " + nUas);
        System.out.println("Nilai Akhir : " + akhir);
    }
}

public class DemoNilai {
    public static void main(String[] args) {
        Nilai Nanang = new Nilai("2510631170011", "Nanang Saepudin");

        Nanang.nilai(98, 100, 87, 94);
        Nanang.cetakNilai();
    }
}
