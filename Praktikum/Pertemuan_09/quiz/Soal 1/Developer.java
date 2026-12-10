public class Developer extends Employee {

    private String programmingLanguage;

    public Developer(String name, double salary,
                     String programmingLanguage) {
        super(name, salary);
        this.programmingLanguage = programmingLanguage;
    }

    public void tampilkanDetail() {
        System.out.println("=== DATA DEVELOPER ===");
        tampilkanInformasi();
        System.out.println("Bahasa : " + programmingLanguage);
    }

    @Override
    public void bekerja() {
        System.out.println(name + " sedang membuat program menggunakan "
                + programmingLanguage + ".");
    }
}
