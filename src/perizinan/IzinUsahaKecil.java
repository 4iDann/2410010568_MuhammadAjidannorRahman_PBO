package perizinan;

import java.util.ArrayList;
import javax.swing.JOptionPane;

/**
 *
 * @author heyda
 */
public class IzinUsahaKecil extends Pemohon {

    private int kdIuk;
    private String nikPemohon;
    private String alamat;
    private String kecamatan;
    private String luasLokasi;
    private String tanggalPengajuan;

    private ArrayList<Integer> dataKdIuk;
    private ArrayList<String> dataNikPemohon;
    private ArrayList<String> dataAlamat;
    private ArrayList<String> dataKecamatan;
    private ArrayList<String> dataLuasLokasi;
    private ArrayList<String> dataTanggalPengajuan;

    // Constructor 1
    public IzinUsahaKecil() {
        this.dataKdIuk = new ArrayList<>();
        this.dataNikPemohon = new ArrayList<>();
        this.dataAlamat = new ArrayList<>();
        this.dataKecamatan = new ArrayList<>();
        this.dataLuasLokasi = new ArrayList<>();
        this.dataTanggalPengajuan = new ArrayList<>();
    }

    // Constructor 2 (Overload Constructor)
    public IzinUsahaKecil(int kdIuk, String nikPemohon,
            String alamat, String kecamatan,
            String luasLokasi, String tanggalPengajuan) {

        this.kdIuk = kdIuk;
        this.nikPemohon = nikPemohon;
        this.alamat = alamat;
        this.kecamatan = kecamatan;
        this.luasLokasi = luasLokasi;
        this.tanggalPengajuan = tanggalPengajuan;

        this.dataKdIuk = new ArrayList<>();
        this.dataNikPemohon = new ArrayList<>();
        this.dataAlamat = new ArrayList<>();
        this.dataKecamatan = new ArrayList<>();
        this.dataLuasLokasi = new ArrayList<>();
        this.dataTanggalPengajuan = new ArrayList<>();
    }

    // INPUT DATA
    public void inputDataKdIuk(int data) {
        this.dataKdIuk.add(data);
    }

    public ArrayList<Integer> listDataKdIuk() {
        return this.dataKdIuk;
    }

    public void inputDataNikPemohon(String data) {
        this.dataNikPemohon.add(data);
    }

    public ArrayList<String> listDataNikPemohon() {
        return this.dataNikPemohon;
    }

    public void inputDataAlamat(String data) {
        this.dataAlamat.add(data);
    }

    public ArrayList<String> listDataAlamat() {
        return this.dataAlamat;
    }

    public void inputDataKecamatan(String data) {
        this.dataKecamatan.add(data);
    }

    public ArrayList<String> listDataKecamatan() {
        return this.dataKecamatan;
    }

    public void inputDataLuasLokasi(String data) {
        this.dataLuasLokasi.add(data);
    }

    public ArrayList<String> listDataLuasLokasi() {
        return this.dataLuasLokasi;
    }

    public void inputDataTanggalPengajuan(String data) {
        this.dataTanggalPengajuan.add(data);
    }

    public ArrayList<String> listDataTanggalPengajuan() {
        return this.dataTanggalPengajuan;
    }

    // GET
    public int getKdIuk() {
        return this.kdIuk;
    }

    public String getNikPemohon() {
        return this.nikPemohon;
    }

    public String getAlamat() {
        return this.alamat;
    }

    public String getKecamatan() {
        return this.kecamatan;
    }

    public String getLuasLokasi() {
        return this.luasLokasi;
    }

    public String getTanggalPengajuan() {
        return this.tanggalPengajuan;
    }

    // SET
    public void setKdIuk(int kdIuk) {
        this.kdIuk = kdIuk;
    }

    public void setNikPemohon(String nikPemohon) {
        this.nikPemohon = nikPemohon;
    }

    public void setAlamat(String alamat) {
        this.alamat = alamat;
    }

    public void setKecamatan(String kecamatan) {
        this.kecamatan = kecamatan;
    }

    public void setLuasLokasi(String luasLokasi) {
        this.luasLokasi = luasLokasi;
    }

    public void setTanggalPengajuan(String tanggalPengajuan) {
        this.tanggalPengajuan = tanggalPengajuan;
    }

    public int getIndexData(int kdIuk) {
        int index = this.dataKdIuk.indexOf(kdIuk);

        if (index < 0) {
            JOptionPane.showMessageDialog(null, "Data tidak ditemukan!");
        }

        return index;
    }

    public void searchData(int kdIuk) {
        int i = getIndexData(kdIuk);

        String nik = this.dataNikPemohon.get(i);
        String alamat = this.dataAlamat.get(i);
        String kecamatan = this.dataKecamatan.get(i);
        String luas = this.dataLuasLokasi.get(i);
        String tanggal = this.dataTanggalPengajuan.get(i);

        String pesan =
                "Kode Izin : " + kdIuk +
                "\nNIK Pemohon : " + nik +
                "\nAlamat : " + alamat +
                "\nKecamatan : " + kecamatan +
                "\nLuas Lokasi : " + luas +
                "\nTanggal Pengajuan : " + tanggal;

        JOptionPane.showMessageDialog(null, pesan);
    }

    public void ubahDataIzin(
            int kdIuk,
            String nik,
            String alamat,
            String kecamatan,
            String luas,
            String tanggal) {

        int i = getIndexData(kdIuk);

        this.listDataKdIuk().set(i, kdIuk);
        this.listDataNikPemohon().set(i, nik);
        this.listDataAlamat().set(i, alamat);
        this.listDataKecamatan().set(i, kecamatan);
        this.listDataLuasLokasi().set(i, luas);
        this.listDataTanggalPengajuan().set(i, tanggal);

        JOptionPane.showMessageDialog(null, "Data Berhasil Diubah!");
    }

    public void hapusDataIzin(int kdIuk) {

        int i = getIndexData(kdIuk);

        this.listDataKdIuk().remove(i);
        this.listDataNikPemohon().remove(i);
        this.listDataAlamat().remove(i);
        this.listDataKecamatan().remove(i);
        this.listDataLuasLokasi().remove(i);
        this.listDataTanggalPengajuan().remove(i);

        JOptionPane.showMessageDialog(null, "Data Berhasil Dihapus!");
    }
}