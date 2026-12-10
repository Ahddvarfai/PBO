public class DemoEmployee {

    public static void main(String[] args) {

        Developer developer = new Developer(
                "Ahmad Dava Rifai",
                7500000,
                "Java"
        );

        Designer designer = new Designer(
                "Azalika Meilani",
                6800000,
                1500000
        );

        developer.tampilkanDetail();
        developer.bekerja();

        System.out.println();

        designer.tampilkanDetail();
        designer.bekerja();
    }
}
