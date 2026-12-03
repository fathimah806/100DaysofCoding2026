
import java.util.Scanner;

public class Day93 {

    
    static void biodata(String nama, int umur, String alamat) {
        System.out.println("===== BIODATA =====");
        System.out.println("Nama   : " + nama);
        System.out.println("Umur   : " + umur + " tahun");
        System.out.println("Alamat : " + alamat);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("nama   : ");
        String nama = input.nextLine();

        System.out.print("umur   : ");
        int umur = input.nextInt();
        input.nextLine();

        System.out.print("alamat : ");
        String alamat = input.nextLine();

        biodata(nama, umur, alamat);

        
    }
}
