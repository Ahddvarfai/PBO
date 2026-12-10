public class DemoPerson {

    public static void main(String[] args) {

        Student student = new Student(
                "Ahmad Dava Rifai",
                20,
                "Tangerang",
                "2026-2027"
        );

        Teacher teacher = new Teacher(
                "Qori Halimatul Hidayah, S.Pd., M.Kom",
                32,
                "Tangerang",
                "Basis Data",
                6
        );

        student.tampilkanDetail();
        student.perkenalan();
        student.mengikutiPerkuliahan();

        System.out.println();

        teacher.tampilkanDetail();
        teacher.perkenalan();
        teacher.memberiMateri();
    }
}
