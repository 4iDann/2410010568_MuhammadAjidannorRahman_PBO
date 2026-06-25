package perizinan;

import java.util.ArrayList;
import javax.swing.JOptionPane;

/**
 *
 * @author heyda
 */
public class Pemohon {

    private String nikPemohon, namaPemohon, tempatLahir, tanggalLahir,
                   alamat, pendidikan, pekerjaan, status, noTelepon;

    private ArrayList<String> dataNikPemohon;
    private ArrayList<String> dataNamaPemohon;
    private ArrayList<String> dataTempatLahir;
    private ArrayList<String> dataTanggalLahir;
    private ArrayList<String> dataAlamat;
    private ArrayList<String> dataPendidikan;
    private ArrayList<String> dataPekerjaan;
    private ArrayList<String> dataStatus;
    private ArrayList<String> dataNoTelepon;

    // Constructor 1
    public Pemohon() {
        this.dataNikPemohon   = new ArrayList<>();
        this.dataNamaPemohon  = new ArrayList<>();
        this.dataTempatLahir  = new ArrayList<>();
        this.dataTanggalLahir = new ArrayList<>();
        this.dataAlamat       = new ArrayList<>();
        this.dataPendidikan   = new ArrayList<>();
        this.dataPekerjaan    = new ArrayList<>();
        this.dataStatus       = new ArrayList<>();
        this.dataNoTelepon    = new ArrayList<>();
    }

    // Constructor 2 ( Overload Constructor )
    public Pemohon(String nikPemohon, String namaPemohon,
                   String tempatLahir, String tanggalLahir,
                   String alamat, String pendidikan,
                   String pekerjaan, String status,
                   String noTelepon) {

        this.nikPemohon   = nikPemohon;
        this.namaPemohon  = namaPemohon;
        this.tempatLahir  = tempatLahir;
        this.tanggalLahir = tanggalLahir;
        this.alamat       = alamat;
        this.pendidikan   = pendidikan;
        this.pekerjaan    = pekerjaan;
        this.status       = status;
        this.noTelepon    = noTelepon;

        this.dataNikPemohon   = new ArrayList<>();
        this.dataNamaPemohon  = new ArrayList<>();
        this.dataTempatLahir  = new ArrayList<>();
        this.dataTanggalLahir = new ArrayList<>();
        this.dataAlamat       = new ArrayList<>();
        this.dataPendidikan   = new ArrayList<>();
        this.dataPekerjaan    = new ArrayList<>();
        this.dataStatus       = new ArrayList<>();
        this.dataNoTelepon    = new ArrayList<>();
    }

    public void inputDataNik(String data) {
        this.dataNikPemohon.add(data);
    }

    public ArrayList<String> listDataNik() {
        return this.dataNikPemohon;
    }

    public void inputDataNama(String data) {
        this.dataNamaPemohon.add(data);
    }

    public ArrayList<String> listDataNama() {
        return this.dataNamaPemohon;
    }

    public void inputDataTempatLahir(String data) {
        this.dataTempatLahir.add(data);
    }

    public ArrayList<String> listDataTempatLahir() {
        return this.dataTempatLahir;
    }

    public void inputDataTanggalLahir(String data) {
        this.dataTanggalLahir.add(data);
    }

    public ArrayList<String> listDataTanggalLahir() {
        return this.dataTanggalLahir;
    }

    public void inputDataAlamat(String data) {
        this.dataAlamat.add(data);
    }

    public ArrayList<String> listDataAlamat() {
        return this.dataAlamat;
    }

    public void inputDataPendidikan(String data) {
        this.dataPendidikan.add(data);
    }

    public ArrayList<String> listDataPendidikan() {
        return this.dataPendidikan;
    }

    public void inputDataPekerjaan(String data) {
        this.dataPekerjaan.add(data);
    }

    public ArrayList<String> listDataPekerjaan() {
        return this.dataPekerjaan;
    }

    public void inputDataStatus(String data) {
        this.dataStatus.add(data);
    }

    public ArrayList<String> listDataStatus() {
        return this.dataStatus;
    }

    public void inputDataTelepon(String data) {
        this.dataNoTelepon.add(data);
    }

    public ArrayList<String> listDataTelepon() {
        return this.dataNoTelepon;
    }

    // Mengembalikan NIK Pemohon
    public String getNikPemohon() {
        return this.nikPemohon;
    }

    // Mengembalikan Nama Pemohon
    public String getNamaPemohon() {
        return this.namaPemohon;
    }

    // Mengembalikan Tempat Lahir
    public String getTempatLahir() {
        return this.tempatLahir;
    }

    // Mengembalikan Tanggal Lahir
    public String getTanggalLahir() {
        return this.tanggalLahir;
    }

    // Mengembalikan Alamat
    public String getAlamat() {
        return this.alamat;
    }

    // Mengembalikan Pendidikan
    public String getPendidikan() {
        return this.pendidikan;
    }

    // Mengembalikan Pekerjaan
    public String getPekerjaan() {
        return this.pekerjaan;
    }

    // Mengembalikan Status
    public String getStatus() {
        return this.status;
    }

    // Mengembalikan Nomor Telepon
    public String getNoTelepon() {
        return this.noTelepon;
    }

    // Mengisi nilai nikPemohon
    public void setNikPemohon(String nikPemohon) {
        this.nikPemohon = nikPemohon;
    }

    // Mengisi nilai namaPemohon
    public void setNamaPemohon(String namaPemohon) {
        this.namaPemohon = namaPemohon;
    }

    // Mengisi nilai tempatLahir
    public void setTempatLahir(String tempatLahir) {
        this.tempatLahir = tempatLahir;
    }

    // Mengisi nilai tanggalLahir
    public void setTanggalLahir(String tanggalLahir) {
        this.tanggalLahir = tanggalLahir;
    }

    // Mengisi nilai alamat
    public void setAlamat(String alamat) {
        this.alamat = alamat;
    }

    // Mengisi nilai pendidikan
    public void setPendidikan(String pendidikan) {
        this.pendidikan = pendidikan;
    }

    // Mengisi nilai pekerjaan
    public void setPekerjaan(String pekerjaan) {
        this.pekerjaan = pekerjaan;
    }

    // Mengisi nilai status
    public void setStatus(String status) {
        this.status = status;
    }

    // Mengisi nilai noTelepon
    public void setNoTelepon(String noTelepon) {
        this.noTelepon = noTelepon;
    }

    public int getIndexData(String nik) {
        int index = this.dataNikPemohon.indexOf(nik);

        if (index < 0) {
            JOptionPane.showMessageDialog(null, "Data tidak ditemukan!");
        }

        return index;
    }

    public void searchData(String nik) {
        int i = getIndexData(nik);

        String nama       = this.dataNamaPemohon.get(i);
        String tempat     = this.dataTempatLahir.get(i);
        String tanggal    = this.dataTanggalLahir.get(i);
        String alamat     = this.dataAlamat.get(i);
        String pendidikan = this.dataPendidikan.get(i);
        String pekerjaan  = this.dataPekerjaan.get(i);
        String status     = this.dataStatus.get(i);
        String telepon    = this.dataNoTelepon.get(i);

        String pesan =
                "NIK : " + nik +
                "\nNama : " + nama +
                "\nTempat Lahir : " + tempat +
                "\nTanggal Lahir : " + tanggal +
                "\nAlamat : " + alamat +
                "\nPendidikan : " + pendidikan +
                "\nPekerjaan : " + pekerjaan +
                "\nStatus : " + status +
                "\nNo Telepon : " + telepon;

        JOptionPane.showMessageDialog(null, pesan);
    }

    public void ubahDataPemohon(
            String nik,
            String nama,
            String tempat,
            String tanggal,
            String alamat,
            String pendidikan,
            String pekerjaan,
            String status,
            String telepon) {

        int i = getIndexData(nik);

        this.listDataNik().set(i, nik);
        this.listDataNama().set(i, nama);
        this.listDataTempatLahir().set(i, tempat);
        this.listDataTanggalLahir().set(i, tanggal);
        this.listDataAlamat().set(i, alamat);
        this.listDataPendidikan().set(i, pendidikan);
        this.listDataPekerjaan().set(i, pekerjaan);
        this.listDataStatus().set(i, status);
        this.listDataTelepon().set(i, telepon);

        JOptionPane.showMessageDialog(null, "Data Berhasil Diubah!");
    }

    public void hapusDataPemohon(
            String nik,
            String nama,
            String tempat,
            String tanggal,
            String alamat,
            String pendidikan,
            String pekerjaan,
            String status,
            String telepon) {

        int i = getIndexData(nik);

        this.listDataNik().remove(i);
        this.listDataNama().remove(i);
        this.listDataTempatLahir().remove(i);
        this.listDataTanggalLahir().remove(i);
        this.listDataAlamat().remove(i);
        this.listDataPendidikan().remove(i);
        this.listDataPekerjaan().remove(i);
        this.listDataStatus().remove(i);
        this.listDataTelepon().remove(i);

        JOptionPane.showMessageDialog(null, "Data Berhasil Dihapus!");
    }
}