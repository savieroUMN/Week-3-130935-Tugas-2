package week03.Saviero.id.ac.umn;
import java.util.Scanner;
public class Tugas2 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

        // Input nama
        System.out.print("Masukkan Nama Anda : ");
        String nama = sc.nextLine();

        int pilih;
        do {
            // Tampilkan menu
            System.out.println("\nString anda : " + nama);
            System.out.println("1. charAt");
            System.out.println("2. length");
            System.out.println("3. substring(n)");
            System.out.println("4. substring(m,n)");
            System.out.println("5. contains");
            System.out.println("6. concat");
            System.out.println("7. replace");
            System.out.println("8. split");
            System.out.println("9. lowerCase");
            System.out.println("10. upperCase");
            System.out.println("0. Exit");
            System.out.print("Pilih menu : ");
            pilih = sc.nextInt();
            sc.nextLine(); // buffer

            switch (pilih) {
                case 1:
                    System.out.print("Input indeks : ");
                    int idx = sc.nextInt();
                    sc.nextLine();
                    if (idx >= 0 && idx < nama.length())
                        System.out.println("Hasil : " + nama.charAt(idx));
                    else
                        System.out.println("Indeks di luar range!");
                    break;
                case 2:
                    System.out.println("Panjang string : " + nama.length());
                    break;
                case 3:
                    System.out.print("Input awal : ");
                    int awal = sc.nextInt();
                    sc.nextLine();
                    if (awal >= 0 && awal < nama.length())
                        System.out.println("Hasil : " + nama.substring(awal));
                    else
                        System.out.println("Indeks di luar range!");
                    break;
                case 4:
                    System.out.print("Input awal : ");
                    int start = sc.nextInt();
                    System.out.print("Input akhir : ");
                    int end = sc.nextInt();
                    sc.nextLine();
                    if (start >= 0 && end <= nama.length() && start < end)
                        System.out.println("Hasil : " + nama.substring(start, end));
                    else
                        System.out.println("Range tidak valid!");
                    break;
                case 5:
                    System.out.print("Input kata yang dicek : ");
                    String cek = sc.nextLine();
                    System.out.println("Hasil : " + nama.contains(cek));
                    break;
                case 6:
                    System.out.print("String tambahan : ");
                    String tambah = sc.nextLine();
                    System.out.println("Hasil : " + nama.concat(" " + tambah));
                    break;
                case 7:
                    System.out.print("Input kata yang diganti : ");
                    String target = sc.nextLine();
                    System.out.print("Input kata pengganti : ");
                    String ganti = sc.nextLine();
                    System.out.println("Hasil : " + nama.replace(target, ganti));
                    break;
                case 8:
                    System.out.print("Input pemisah : ");
                    String pemisah = sc.nextLine();
                    String[] arr = nama.split(pemisah);
                    for (String s : arr) {
                        System.out.println("Hasil : " + s);
                    }
                    break;
                case 9:
                    System.out.println("Hasil : " + nama.toLowerCase());
                    break;
                case 10:
                    System.out.println("Hasil : " + nama.toUpperCase());
                    break;
                case 0:
                    System.out.println("Program selesai.");
                    break;
                default:
                    System.out.println("Menu tidak tersedia!");
            }
        } while (pilih != 0);

        sc.close();
    }
}