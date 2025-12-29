package penumpangreguler;

import java.util.Scanner;
import java.util.ArrayList;


/**
 *
 * @author nazwafandisa
 */
abstract class Penumpang {
    protected String nama;
    protected String noTiket;
    
    // Constructor class Penumpang
    public Penumpang(String nama, String noTiket) {
        this.nama = nama;
        this.noTiket = noTiket;
    }
    
    // Method abstract
    // WAJIB dioverride oleh class turunan (Reguler & VIP)
    public abstract double hitungHargaTiket();
    
    // Method menampilkan data penumpang
    public void tampilkanData() {
        System.out.println("Nama        : " + nama);
        System.out.println("No Tiket    : " + noTiket);
        System.out.println("Harga Tiket : Rp " + hitungHargaTiket());
    }

    // OVERLOADING
    public void tampilkanData(String jenis) {
        tampilkanData();
        System.out.println("Jenis       : " + jenis);
    }
}

// OVERRIDING
// Class PenumpangReguler mewarisi class Penumpang
// dan mengimplementasikan method hitungHargaTiket()
class PenumpangReguler extends Penumpang {

    public PenumpangReguler(String nama, String noTiket) {
        super(nama, noTiket);
    }

    // Override method abstract
    @Override
    public double hitungHargaTiket() {
        return 175000; // harga tiket reguler
    }
}

// OVERRIDING
// Class PenumpangVIP mewarisi class Penumpang
class PenumpangVIP extends Penumpang {

    public PenumpangVIP(String nama, String noTiket) {
        super(nama, noTiket);
    }

    // Override method abstract
    @Override
    public double hitungHargaTiket() {
        return 250000; // harga tiket VIP
    }
}

// Class InputPenumpang digunakan untuk menerima input dari pengguna menggunakan Scanner
class InputPenumpang {
    protected Scanner input = new Scanner(System.in);
}

class Main {
    public static void main(String[] args) {

        InputPenumpang ip = new InputPenumpang();
        ArrayList<Penumpang> daftarPenumpang = new ArrayList<>();

        char lanjut;

        do {
            System.out.print("Masukkan Nama      : ");
            String nama = ip.input.nextLine();

            System.out.print("Masukkan No Tiket  : ");
            String noTiket = ip.input.nextLine();

            System.out.print("Jenis Penumpang (1. Reguler, 2. VIP): ");
            int pilihan = ip.input.nextInt();
            ip.input.nextLine(); // membersihkan buffer

            Penumpang penumpang;

            if (pilihan == 1) {
                penumpang = new PenumpangReguler(nama, noTiket);
            } else {
                penumpang = new PenumpangVIP(nama, noTiket);
            }

            // simpan data penumpang
            daftarPenumpang.add(penumpang);

            System.out.print("Tambah penumpang lagi? (y/n): ");
            lanjut = ip.input.nextLine().charAt(0);

            System.out.println();

        } while (lanjut == 'y' || lanjut == 'Y');

        System.out.println("===== DATA SELURUH PENUMPANG =====");

        int no = 1;
        for (Penumpang p : daftarPenumpang) {
            System.out.println("Penumpang ke-" + no);

            if (p instanceof PenumpangReguler) {
                p.tampilkanData("Reguler");
            } else {
                p.tampilkanData("VIP");
            }

            System.out.println("-----------------------------------");
            no++;
        }
    }
}
