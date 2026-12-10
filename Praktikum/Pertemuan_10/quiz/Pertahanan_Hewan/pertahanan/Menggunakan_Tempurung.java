package pertahanan;

public class Menggunakan_Tempurung extends Hewan {

    public Menggunakan_Tempurung(String nama, int umur, String jenisKelamin, String habitat) {
        super(nama, umur, jenisKelamin, habitat);
    }

    @Override
    public void bertahan() {
        System.out.println("Mekanisme Pertahanan : Menggunakan Tempurung");
        System.out.println(getNama() + " melindungi diri dengan masuk ke dalam tempurung.");
    }
}