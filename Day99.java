
import java.util.Scanner;

public class day99 {

    static boolean prima(int angka, int pembagi) {
        if (angka < 2) {
            return false;
        }

        if (pembagi > angka / 2) {
            return true;
        }

        if (angka % pembagi == 0) {
            return false;
        }

        return prima(angka, pembagi + 1);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan batas angka: ");
        int n = input.nextInt();

        System.out.println("Deretan bilangan prima:");

        for (int i = 1; i <= n; i++) {
            if (prima(i, 2)) {
                System.out.print(i + " ");
            }
        }
    }
}
