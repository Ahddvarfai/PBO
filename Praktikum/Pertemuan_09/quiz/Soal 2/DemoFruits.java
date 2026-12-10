public class DemoFruits {

    public static void main(String[] args) {

        Mango mango = new Mango(
                "Mangga",
                "Hijau kekuningan",
                "Harum"
        );

        Orange orange = new Orange(
                "Jeruk",
                "Oranye",
                7.5
        );

        mango.tampilkanDetail();
        mango.panen();
        mango.jatuhMatang();

        System.out.println();

        orange.tampilkanDetail();
        orange.panen();
        orange.jatuhMatang();
    }
}
