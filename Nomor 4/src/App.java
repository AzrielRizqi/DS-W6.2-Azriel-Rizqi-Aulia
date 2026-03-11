import java.util.Scanner;
import java.util.Arrays;
import java.util.PriorityQueue;
import java.util.Queue;

public class App {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        
        System.out.println("Input jumlah orang: ");
        int inputOrang = sc.nextInt();
        sc.nextLine();
        System.out.println();

        System.out.println("Input nama orang: ");
        String inputNama = sc.nextLine();
        String[] arrayNama = inputNama.split(" ");
        System.out.println();

        System.out.println("Input jumlah uang: ");
        String inputUang = sc.nextLine();
        String[] arrayUang = inputUang.split(" ");
        System.out.println();

        //Ubah uang menjadi integer
        int[] arrayUangInt = new int[inputOrang];

        for (int i = 0; i < inputOrang; i++) {
            arrayUangInt[i] = Integer.parseInt(arrayUang[i]);
        }

        Queue<String> antri = new PriorityQueue<>();

        for (int i = 0; i < inputOrang; i++) {
            String namaSekarang = arrayNama[i];
            int uangSekarang = arrayUangInt[i];

            if (!namaSekarang.equals("Jeff")) {
                int urutan = 1000 - uangSekarang;

                String gabung = urutan + "-" + namaSekarang;
                antri.add(gabung);
            }
        }

        String[] hasil = new String[antri.size()];
        int index = 0;

        while (!antri.isEmpty()) {
            String data = antri.remove();

            hasil[index] = data.split("-")[1];
            index++;
        }

        System.out.println("Output: ");
        System.out.println(Arrays.toString(hasil));

        sc.close();
    }
}