/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author LENOVO LOQ
 */

class Mahasiswa {
    void membaca() {
        System.out.println("Membaca Al - Qur'an");
    }

    void nyontek() {
        System.out.println("Menyontek pas mengerjakan soal");
    }

    void modifikasi() {
        System.out.println("Debugging sampe subuh");
    }

    void tidur() {
        System.out.println("Tidur pas kelaazzz");
    }
}

public class MahasiswaBeraksi {
    public static void main(String[] args) {
        Mahasiswa Nanang = new Mahasiswa();

        System.out.println("               -------- Kegiatan Nanang --------                  ");
        System.out.print("Hobi                                     : ");
        Nanang.membaca();
        System.out.print("Kegiatan yang tidak pernah dilakukan     : ");
        Nanang.nyontek();
        System.out.print("Kegiatan yang sering dilakukan           : ");
        Nanang.modifikasi();
        System.out.print("Pernah dilakukan, tapi tidak setiap hari : ");
        Nanang.tidur();
    }
}
