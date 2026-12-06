
public class day97 {

    static int faktorial(int angka) {
        if (angka == 1) {
            return 1;
        } else {
            return angka * faktorial(angka - 1);
        }
    }

    public static void main(String[] args) {
        int hasil = faktorial(5);

        System.out.println("Hasil faktorial: " + hasil);
    }
}
