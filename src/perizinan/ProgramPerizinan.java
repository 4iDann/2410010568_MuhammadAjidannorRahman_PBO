package perizinan;

import java.util.ArrayList; // Array dinamis
import frame.FrameProgramPerizinan;

/**
 *
 * @author heyda
 */
public class ProgramPerizinan {

    public static void main(String[] args) {
        // TODO code application logic here

        // Pemohon tes = new Pemohon();

        // Array Statis
//        int kodeIzin[] = new int[3];
//        String kecamatan[] = new String[5];
//
//        kodeIzin[0] = 101;
//        kodeIzin[1] = 102;
//        kodeIzin[2] = 103;
//
//        kecamatan[0] = "Banjarmasin Tengah";
//        kecamatan[1] = "Banjarmasin Timur";
//        kecamatan[2] = "Banjarmasin Barat";
//        kecamatan[3] = "Banjarmasin Selatan";
//        kecamatan[4] = "Banjarmasin Utara";
//
//        System.out.println(kodeIzin.length + " " + kecamatan.length);
//        System.out.println(kodeIzin[1] + " " + kecamatan[2]);

        // Array Dinamis
//        ArrayList<String> namaPemohon = new ArrayList<>();
//        ArrayList<String> jenisUsaha = new ArrayList<>();
//
//        namaPemohon.add("Muhammad Ajidan");
//        namaPemohon.add("Rahman");
//        namaPemohon.add("Andi");
//
//        jenisUsaha.add("Toko Kelontong");
//        jenisUsaha.add("Warung Makan");
//        jenisUsaha.add("Laundry");
//        jenisUsaha.add("Percetakan");
//        jenisUsaha.add("Konter HP");
//
//        System.out.println(namaPemohon + " " + jenisUsaha);
//        System.out.println(namaPemohon.size() + " " + jenisUsaha.size());
//        System.out.println(namaPemohon.get(1) + " " + jenisUsaha.get(3));
//
//        namaPemohon.remove(1);
//        jenisUsaha.remove(2);
//
//        System.out.println(namaPemohon + " " + jenisUsaha);
//        System.out.println(namaPemohon.size() + " " + jenisUsaha.size());
//        System.out.println(namaPemohon.get(1) + " " + jenisUsaha.get(3));


//        IzinUsahaKecil tes = new IzinUsahaKecil();
//
//        tes.inputDataKdIuk(594);
//        tes.inputDataKdIuk(595);
//
//        tes.inputDataAlamatUsaha("Jl. Ahmad Yani No.10");
//        tes.inputDataAlamatUsaha("Jl. Cemara Ujung");
//
//        tes.inputDataKecamatan("Banjarmasin Tengah");
//        tes.inputDataKecamatan("Banjarmasin Timur");
//
//        tes.inputDataLuasLokasi("50 m2");
//        tes.inputDataLuasLokasi("100 m2");
//
//        tes.inputDataTanggalPengajuan("2026-04-28");
//        tes.inputDataTanggalPengajuan("2026-05-10");
//
//        System.out.println(tes.listDataKdIuk());
//        System.out.println(tes.listDataAlamatUsaha());
//        System.out.println(tes.listDataKecamatan());
//        System.out.println(tes.listDataLuasLokasi());
//        System.out.println(tes.listDataTanggalPengajuan());
//
//        int i = tes.getIndexData("594");
//        System.out.println(i);
//        tes.searchData("594");

        new FrameProgramPerizinan().setVisible(true);

//        IzinUsahaKecil tes = new IzinUsahaKecil();
//
//        tes.setKdIuk(594);
//        tes.setAlamatUsaha("Jl. Ahmad Yani No.10");
//        tes.setKecamatan("Banjarmasin Tengah");
//        tes.setLuasLokasi("50 m2");
//        tes.setTanggalPengajuan("2026-04-28");
//
//        System.out.println(tes.getKdIuk());
//        System.out.println(tes.getAlamatUsaha());
//        System.out.println(tes.getKecamatan());
//        System.out.println(tes.getLuasLokasi());
//        System.out.println(tes.getTanggalPengajuan());
    }
}