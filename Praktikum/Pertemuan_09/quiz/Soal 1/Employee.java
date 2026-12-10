public class Employee {

    protected String name;
    protected double salary;

    public Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    public void tampilkanInformasi() {
        System.out.println("Nama : " + name);
        System.out.println("Gaji : Rp" + salary);
    }

    public void bekerja() {
        System.out.println(name + " sedang bekerja.");
    }
}
