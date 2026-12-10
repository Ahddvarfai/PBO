public class Student extends Person {

    private String academicYear;

    public Student(String name, int age, String address,
                   String academicYear) {
        super(name, age, address);
        this.academicYear = academicYear;
    }

    public void tampilkanDetail() {
        System.out.println("=== DATA MAHASISWA ===");
        tampilkanInformasi();
        System.out.println("Tahun Akademik : " + academicYear);
    }

    public void mengikutiPerkuliahan() {
        System.out.println(name + " sedang mengikuti perkuliahan.");
    }
}