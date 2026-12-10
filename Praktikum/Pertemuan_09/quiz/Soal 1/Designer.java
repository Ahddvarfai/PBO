public class Designer extends Employee {

    private double projectBonus;

    public Designer(String name, double salary, double projectBonus) {
        super(name, salary);
        this.projectBonus = projectBonus;
    }

    public void tampilkanDetail() {
        System.out.println("=== DATA DESIGNER ===");
        tampilkanInformasi();
        System.out.println("Bonus Proyek : Rp" + projectBonus);
    }

    @Override
    public void bekerja() {
        System.out.println(name + " sedang membuat desain.");
    }
}