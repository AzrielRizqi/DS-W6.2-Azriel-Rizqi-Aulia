import java.util.Scanner;


public class App {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter length: ");
        int length = sc.nextInt();
        sc.nextLine();
        System.out.println();

        System.out.println("Enter Person's name: ");
        String name = sc.nextLine();
        String[] names =name.split(" ");
        System.out.println();

        System.out.println("Enter chance: ");
        String chance = sc.nextLine();
        String[] chances = chance.split(" ");
        System.out.println();

        int[] chancesInt = new int[length];
        for (int i = 0; i < length; i++) {
            chancesInt[i] = Integer.parseInt(chances[i]);
        } System.out.println("Output: ");

        boolean masihAntri = true;

        while (masihAntri) {
            masihAntri = false;
            for (int i = 0; i < length; i++) {
                if (chancesInt[i] > 0) {
                    chancesInt[i]--;
                    if (chancesInt[i] > 0) {
                        System.out.println(names[i] + "|Coba Lagi|" + chancesInt[i]);
                        masihAntri = true;
                    } else {
                        System.out.println(names[i] + "|Keluar|0");
                    }
                    
                }
            }
        } sc.close();

    }
}
