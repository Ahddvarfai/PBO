import java.util.Scanner;

public class KelilingLingkaran {
   public KelilingLingkaran() {
   }

   public static void main(String[] var0) {
      Scanner var1 = new Scanner(System.in);
      System.out.print("Masukkan jari-jari lingkaran: ");
      double var2 = var1.nextDouble();
      double var4 = (Math.PI * 2D) * var2;
      System.out.println("Keliling lingkaran = " + var4);
      var1.close();
   }
}
