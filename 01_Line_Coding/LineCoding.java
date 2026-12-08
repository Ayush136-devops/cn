import java.util.Scanner;

public class LineCoding {

    // Every bit is split into 2 halves. Each half stores a level:
    //  +1 = +V,  0 = zero,  -1 = -V

    // Draws the levels as a waveform:
    //  '-' = high (+V)   '_' = low   ' ' = zero (3-level codes)   '|' = transition
    // threeLevel = true  -> +V, 0, -V   (0 drawn as space)
    // threeLevel = false -> only 2 levels (low drawn as '_')
    static String draw(int[] level, boolean threeLevel) {
        String out = "";
        for (int i = 0; i < level.length; i++) {
            char c;
            if (level[i] == 1)
                c = '-';
            else if (level[i] == -1 || !threeLevel)
                c = '_';
            else
                c = ' ';

            // '|' when the level changes from the previous half
            if (i > 0 && level[i] != level[i - 1])
                out += "|" + c + c;
            else
                out += "" + c + c + c;
        }
        return out;
    }

    // ---------------- a) Unipolar and Polar ----------------

    // Unipolar NRZ: 1 -> +V, 0 -> 0
    static int[] unipolarNRZ(String bits) {
        int[] lv = new int[bits.length() * 2];
        for (int i = 0; i < bits.length(); i++) {
            int v = (bits.charAt(i) == '1') ? 1 : 0;
            lv[2 * i] = v;
            lv[2 * i + 1] = v;
        }
        return lv;
    }

    // Polar NRZ: 1 -> +V, 0 -> -V (whole bit)
    static int[] polarNRZ(String bits) {
        int[] lv = new int[bits.length() * 2];
        for (int i = 0; i < bits.length(); i++) {
            int v = (bits.charAt(i) == '1') ? 1 : -1;
            lv[2 * i] = v;
            lv[2 * i + 1] = v;
        }
        return lv;
    }

    // Polar RZ: 1 -> +V then 0, 0 -> -V then 0 (returns to zero mid-bit)
    static int[] polarRZ(String bits) {
        int[] lv = new int[bits.length() * 2];
        for (int i = 0; i < bits.length(); i++) {
            lv[2 * i] = (bits.charAt(i) == '1') ? 1 : -1;
            lv[2 * i + 1] = 0;
        }
        return lv;
    }

    // ---------------- b) NRZ, NRZ-I, Bipolar ----------------

    // NRZ-L: level depends on the bit -> 1 -> +V, 0 -> -V
    static int[] nrzL(String bits) {
        return polarNRZ(bits);          // NRZ-L is the polar NRZ scheme
    }

    // NRZ-I: 1 -> invert the level, 0 -> keep the same level
    static int[] nrzI(String bits) {
        int[] lv = new int[bits.length() * 2];
        int v = 1;                      // assume line starts at +V
        for (int i = 0; i < bits.length(); i++) {
            if (bits.charAt(i) == '1')
                v = -v;                 // invert on 1
            lv[2 * i] = v;
            lv[2 * i + 1] = v;
        }
        return lv;
    }

    // Bipolar AMI: 0 -> 0, 1 -> alternates between +V and -V
    static int[] bipolarAMI(String bits) {
        int[] lv = new int[bits.length() * 2];
        int next = 1;                   // first 1 is +V
        for (int i = 0; i < bits.length(); i++) {
            int v = 0;
            if (bits.charAt(i) == '1') {
                v = next;
                next = -next;
            }
            lv[2 * i] = v;
            lv[2 * i + 1] = v;
        }
        return lv;
    }

    // ---------------- c) Manchester ----------------

    // Manchester (IEEE 802.3): 0 -> High to Low, 1 -> Low to High
    static int[] manchester(String bits) {
        int[] lv = new int[bits.length() * 2];
        for (int i = 0; i < bits.length(); i++) {
            int first = (bits.charAt(i) == '1') ? -1 : 1;
            lv[2 * i] = first;
            lv[2 * i + 1] = -first;
        }
        return lv;
    }

    // Differential Manchester: always a transition in the middle.
    // 0 -> transition at the start of the bit, 1 -> no transition at start
    static int[] differentialManchester(String bits) {
        int[] lv = new int[bits.length() * 2];
        int v = 1;                      // assume line was high before first bit
        for (int i = 0; i < bits.length(); i++) {
            if (bits.charAt(i) == '0')
                v = -v;                 // transition at start for 0
            lv[2 * i] = v;
            lv[2 * i + 1] = -v;         // mid-bit transition
            v = -v;
        }
        return lv;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String bits;
        while (true) {
            System.out.print("Enter bits (only 0 and 1): ");
            bits = sc.next();
            if (bits.matches("[01]+"))
                break;
            System.out.println("Invalid input, try again.");
        }

        // Each bit is 6 characters wide, so print each bit centred above its wave
        String header = "";
        for (char b : bits.toCharArray())
            header += "  " + b + "   ";

        System.out.println();
        System.out.println("'-' = +V   '_' = -V (or 0 in Unipolar)   ' ' = 0   '|' = transition");
        System.out.println();
        System.out.println("Bits                    : " + header);
        System.out.println("--- a) Unipolar & Polar ---");
        System.out.println("Unipolar NRZ            : " + draw(unipolarNRZ(bits), false));
        System.out.println("Polar NRZ               : " + draw(polarNRZ(bits), false));
        System.out.println("Polar RZ                : " + draw(polarRZ(bits), true));
        System.out.println("--- b) NRZ, NRZ-I, Bipolar ---");
        System.out.println("NRZ-L                   : " + draw(nrzL(bits), false));
        System.out.println("NRZ-I                   : " + draw(nrzI(bits), false));
        System.out.println("Bipolar AMI             : " + draw(bipolarAMI(bits), true));
        System.out.println("--- c) Manchester ---");
        System.out.println("Manchester              : " + draw(manchester(bits), false));
        System.out.println("Differential Manchester : " + draw(differentialManchester(bits), false));

        sc.close();
    }
}
