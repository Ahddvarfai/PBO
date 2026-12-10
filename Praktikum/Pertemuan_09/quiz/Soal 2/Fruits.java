public class Fruits {

    protected String name;
    protected String color;

    public Fruits(String name, String color) {
        this.name = name;
        this.color = color;
    }

    public void tampilkanInformasi() {
        System.out.println("Nama Buah : " + name);
        System.out.println("Warna     : " + color);
    }

    public void panen() {
        System.out.println(name + " siap dipanen.");
    }
}
