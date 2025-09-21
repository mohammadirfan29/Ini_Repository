public class Mahasiswa {

    String namaMahasiswa;
    int nimMahasiswa;

    void tampilkanData() {
        System.out.println("Nama Mahasiswa : " + namaMahasiswa);
        System.out.println("NIM Mahasiswa  : " + nimMahasiswa);
    }
    public static void main(String[] args) {
        // Membuat objek mahasiswa
        Mahasiswa mhs1 = new Mahasiswa();
        mhs1.namaMahasiswa = "Budi";
        mhs1.nimMahasiswa = 12345;
        mhs1.tampilkanData();}
}
