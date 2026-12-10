public class Teacher extends Person {

    private String subject;
    private int yearsExperience;

    public Teacher(String name, int age, String address,
                   String subject, int yearsExperience) {
        super(name, age, address);
        this.subject = subject;
        this.yearsExperience = yearsExperience;
    }

    public void tampilkanDetail() {
        System.out.println("=== DATA PENGAJAR ===");
        tampilkanInformasi();
        System.out.println("Mata Kuliah : " + subject);
        System.out.println("Pengalaman  : " + yearsExperience + " tahun");
    }

    public void memberiMateri() {
        System.out.println(name + " sedang menyampaikan materi "
                + subject + ".");
    }
}
