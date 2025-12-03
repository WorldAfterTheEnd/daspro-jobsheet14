import java.util.Scanner;

public class kafe16 {
    public static void Menu(String namaPelanggan, boolean isMember) {
        System.out.println("Selamat datang di Kafe Resto, " + namaPelanggan + "!");

        if (isMember) {
            System.out.println("Anda mendapatkan diskon 10% untuk setiap pembelian.");
        }
   
        System.out.println("=== Menu Kafe Resto ===");
        System.out.println("1. Kopi Hitam - Rp 15.000");
        System.out.println("2. Cappuccino - Rp 20.000");
        System.out.println("3. Latte - Rp 25.000");
        System.out.println("4. Teh Tarik - Rp 10.000");
        System.out.println("5. Roti Bakar - Rp 12.000");
        System.out.println("6. Mie Goreng - Rp 18.000");
        System.out.println("==========================");
        System.out.println("Silakan pilih menu yang anda inginkan :");
        Scanner scanner = new Scanner(System.in);
    
        }
    
    public static void main(String[] args) {
        Menu("Andi", true);
    }
}
