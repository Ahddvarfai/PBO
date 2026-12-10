public class MainFruits {
    public static void main(String[] args) {
        Apple apel = new Apple();
        apel.rasaApel();

        System.out.println();

        Mango mangga = new Mango("Mangga");
        mangga.infoBuah();
        mangga.rasaMangga();

        System.out.println();

        Orange jeruk = new Orange();
        jeruk.infoBuah();
        jeruk.rasaJeruk();
    }
}