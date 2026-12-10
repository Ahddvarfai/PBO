public class Mango extends Fruits {

    private String aroma;

    public Mango(String name, String color, String aroma) {
        super(name, color);
        this.aroma = aroma;
    }

    public void tampilkanDetail() {
        System.out.println("=== DETAIL MANGGA ===");
        tampilkanInformasi();
        System.out.println("Aroma : " + aroma);
    }

    public void jatuhMatang() {
        System.out.println("Buah mangga yang matang dapat jatuh dari pohon.");
    }
}
