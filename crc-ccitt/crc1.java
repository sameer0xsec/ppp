import java.util.Scanner;

/**
 * Error detecting code using CRC-CCITT (16-bit).
 */
public class crc1 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        System.out.println("Enter no of bits:");
        int n = s.nextInt();
        int[] data = new int[n];

        System.out.println("Enter data bits:");
        for (int i = 0; i < n; i++) {
            data[i] = s.nextInt();
        }

        System.out.println("Enter no of divisor bits:");
        int m = s.nextInt();
        int[] divisor = new int[m];

        System.out.println("Enter divisor bits:");
        for (int j = 0; j < m; j++) {
            divisor[j] = s.nextInt();
        }

        int len = n + m - 1;
        int[] div = new int[len];
        int[] rem = new int[len];
        int[] crc = new int[len];
        int[] crc1 = new int[len];

        for (int i = 0; i < data.length; i++) {
            div[i] = data[i];
        }

        System.out.println("Dividend after appending zero:");
        for (int i = 0; i < div.length; i++) {
            System.out.print(div[i] + "\t");
        }

        for (int j = 0; j < div.length; j++) {
            rem[j] = div[j];
        }
        rem = divide(divisor, rem);

        for (int i = 0; i < div.length; i++) {
            crc[i] = div[i] ^ rem[i];
        }

        System.out.println("\n\nCodeword after appending remainder:");
        for (int i = 0; i < div.length; i++) {
            System.out.print(crc[i] + "\t");
        }

        System.out.println("\nReceived CRC code:");
        for (int i = 0; i < crc1.length; i++) {
            crc1[i] = s.nextInt();
        }

        for (int j = 0; j < crc1.length; j++) {
            rem[j] = crc1[j];
        }
        rem = divide(divisor, rem);

        boolean hasError = false;
        for (int i = 0; i < rem.length; i++) {
            if (rem[i] != 0) {
                hasError = true;
                break;
            }
        }

        if (hasError) {
            System.out.println("ERROR!!!!!");
        } else {
            System.out.println("NO ERROR");
        }

        s.close();
    }

    static int[] divide(int[] divisor, int[] rem) {
        int cur = 0;
        while (true) {
            while (cur < rem.length && rem[cur] == 0) {
                cur++;
            }
            if ((rem.length - cur) < divisor.length) {
                break;
            }
            for (int i = 0; i < divisor.length; i++) {
                rem[cur + i] = rem[cur + i] ^ divisor[i];
            }
        }
        return rem;
    }
}
