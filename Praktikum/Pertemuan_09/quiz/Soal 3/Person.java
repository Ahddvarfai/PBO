public class Person {

    protected String name;
    protected int age;
    protected String address;

    public Person(String name, int age, String address) {
        this.name = name;
        this.age = age;
        this.address = address;
    }

    public void tampilkanInformasi() {
        System.out.println("Nama   : " + name);
        System.out.println("Usia   : " + age + " tahun");
        System.out.println("Alamat : " + address);
    }

    public void perkenalan() {
        System.out.println("Perkenalkan, saya " + name + ".");
    }
}
