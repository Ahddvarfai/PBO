public class Orange extends Fruits {

    private double diameter;

    public Orange(String name, String color, double diameter) {
        super(name, color);
        this.diameter = diameter;
    }

    public void tampilkanDetail() {
        System.out.println("=== DETAIL JERUK ===");
        tampilkanInformasi();
        System.out.println("Diameter : " + diameter + " cm");
    }

    public void jatuhMatang() {
        System.out.println("Jeruk yang matang memiliki warna cerah dan siap dipetik.");
    }
}
