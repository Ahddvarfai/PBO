package pertahanan;

public class Menggunakan_Duri extends Hewan {

    public Menggunakan_Duri(String nama, int umur, String jenisKelamin, String habitat) {
        super(nama, umur, jenisKelamin, habitat);
    }

    @Override
    public void bertahan() {
        System.out.println("Mekanisme Pertahanan : Menggunakan Duri");
        System.out.println(getNama() + " melindungi diri menggunakan duri.");
    }
}