package pertahanan;

public abstract class Hewan {

    private String nama;
    private int umur;
    private String jenisKelamin;
    private String habitat;

    public Hewan(String nama, int umur, String jenisKelamin, String habitat) {
        this.nama = nama;
        this.umur = umur;
        this.jenisKelamin = jenisKelamin;
        this.habitat = habitat;
    }

    // Getter
    public String getNama() {
        return nama;
    }

    public int getUmur() {
        return umur;
    }

    public String getJenisKelamin() {
        return jenisKelamin;
    }

    public String getHabitat() {
        return habitat;
    }

    // Menampilkan informasi hewan
    public void tampilkanData() {
        System.out.println("Nama          : " + nama);
        System.out.println("Umur          : " + umur + " tahun");
        System.out.println("Jenis Kelamin : " + jenisKelamin);
        System.out.println("Habitat       : " + habitat);
    }

    // Method abstract
    public abstract void bertahan();
}