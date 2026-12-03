import java.util.Locale;
import java.util.Scanner;

public class KalkulatorResistorLED {

    // Fungsi baca bilangan bulat, ulang terus sampai input berupa angka
    static int bacaInt(Scanner input, String pesan) {
        System.out.print(pesan);
        while (!input.hasNextInt()) {
            System.out.println("Error: input harus berupa angka bulat!");
            input.next();
            System.out.print(pesan);
        }
        return input.nextInt();
    }

    // Fungsi baca bilangan desimal, ulang terus sampai input berupa angka
    static double bacaDouble(Scanner input, String pesan) {
        System.out.print(pesan);
        while (!input.hasNextDouble()) {
            System.out.println("Error: input harus berupa angka (desimal pakai titik)!");
            input.next();
            System.out.print(pesan);
        }
        return input.nextDouble();
    }

    // Fungsi pilih warna LED, mengembalikan tegangan kerja LED (Vf) dalam Volt
    static double pilihWarna(Scanner input) {
        System.out.println("Warna LED:");
        System.out.println("1. Merah");
        System.out.println("2. Kuning");
        System.out.println("3. Hijau");
        System.out.println("4. Biru");
        System.out.println("5. Putih");
        int warna = bacaInt(input, "Pilih warna (1-5): ");
        while (warna < 1 || warna > 5) {
            System.out.println("Error: pilihan warna harus 1 sampai 5!");
            warna = bacaInt(input, "Pilih warna (1-5): ");
        }

        double vf = 0;
        switch (warna) {
            case 1:
                vf = 2.0;
                break;
            case 2:
                vf = 2.1;
                break;
            case 3:
                vf = 2.2;
                break;
            case 4:
                vf = 3.0;
                break;
            case 5:
                vf = 3.0;
                break;
        }
        System.out.printf("Tegangan kerja LED (Vf) : %.1f V%n", vf);
        return vf;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        input.useLocale(Locale.US); // supaya desimal pakai titik, contoh 4.5

        // Konstanta batas arus LED (dalam mA)
        final double ARUS_MIN = 5.0;
        final double ARUS_MAKS = 20.0;

        int pilihan;

        do {
            // Tampilan menu utama
            System.out.println();
            System.out.println("   KALKULATOR RESISTOR LED");
            System.out.println("1. Hitung resistor pembatas LED");
            System.out.println("2. Cek arus LED (resistor sudah diketahui)");
            System.out.println("3. Tampilkan informasi program");
            System.out.println("4. Keluar");
            pilihan = bacaInt(input, "Pilih menu (1-4): ");
            input.nextLine(); // buang sisa enter

            switch (pilihan) {

                case 1: {
                    System.out.println("\n--- HITUNG RESISTOR PEMBATAS LED ---");
                    double vf = pilihWarna(input);

                    // Tegangan sumber harus lebih besar dari Vf
                    double vs = bacaDouble(input, "Tegangan sumber (Volt): ");
                    while (vs <= vf) {
                        System.out.println("Error: tegangan sumber harus lebih besar dari " + vf + " V!");
                        vs = bacaDouble(input, "Tegangan sumber (Volt): ");
                    }

                    // Arus tidak boleh nol atau negatif (R = V / I, pembagi tidak boleh nol)
                    double arusmA = bacaDouble(input, "Arus LED yang diinginkan (mA): ");
                    while (arusmA <= 0) {
                        System.out.println("Error: arus harus lebih dari 0!");
                        arusmA = bacaDouble(input, "Arus LED yang diinginkan (mA): ");
                    }

                    // Hukum Ohm: R = (Vs - Vf) / I   (I dalam Ampere)
                    double arusA = arusmA / 1000.0;
                    double r = (vs - vf) / arusA;
                    double daya = arusA * arusA * r; // P = I x I x R

                    System.out.println("\n--- HASIL ---");
                    System.out.printf("Tegangan pada resistor : %.2f V%n", vs - vf);
                    System.out.printf("Resistor yang dibutuhkan: %.2f Ohm%n", r);
                    System.out.printf("Daya pada resistor      : %.4f Watt%n", daya);

                    // Rekomendasi daya resistor
                    if (daya <= 0.25) {
                        System.out.println("Rekomendasi resistor    : 1/4 Watt");
                    } else if (daya <= 0.5) {
                        System.out.println("Rekomendasi resistor    : 1/2 Watt");
                    } else {
                        System.out.println("Rekomendasi resistor    : 1 Watt atau lebih");
                    }

                    // Klasifikasi arus LED
                    if (arusmA < ARUS_MIN) {
                        System.out.println("Kondisi arus            : RENDAH (LED redup)");
                    } else if (arusmA <= ARUS_MAKS) {
                        System.out.println("Kondisi arus            : AMAN");
                    } else {
                        System.out.println("Kondisi arus            : TINGGI (LED bisa cepat rusak)");
                    }
                    input.nextLine(); // buang sisa enter dari input terakhir
                    break;
                }

                case 2: {
                    System.out.println("\n--- CEK ARUS LED ---");
                    double vf2 = pilihWarna(input);

                    double vs2 = bacaDouble(input, "Tegangan sumber (Volt): ");
                    while (vs2 < 0) {
                        System.out.println("Error: tegangan tidak boleh negatif!");
                        vs2 = bacaDouble(input, "Tegangan sumber (Volt): ");
                    }

                    // Resistor tidak boleh nol atau negatif (I = V / R, pembagi tidak boleh nol)
                    double r2 = bacaDouble(input, "Nilai resistor (Ohm): ");
                    while (r2 <= 0) {
                        System.out.println("Error: resistor harus lebih dari 0!");
                        r2 = bacaDouble(input, "Nilai resistor (Ohm): ");
                    }

                    System.out.println("\n--- HASIL ---");
                    if (vs2 <= vf2) {
                        System.out.println("Tegangan sumber belum cukup, LED TIDAK MENYALA.");
                    } else {
                        // Hukum Ohm: I = (Vs - Vf) / R
                        double arus2mA = (vs2 - vf2) / r2 * 1000.0;
                        System.out.printf("Arus LED : %.2f mA%n", arus2mA);

                        if (arus2mA < ARUS_MIN) {
                            System.out.println("Kondisi  : RENDAH (LED redup)");
                        } else if (arus2mA <= ARUS_MAKS) {
                            System.out.println("Kondisi  : AMAN");
                        } else {
                            System.out.println("Kondisi  : TINGGI (LED bisa cepat rusak, perbesar resistor)");
                        }
                    }
                    input.nextLine(); // buang sisa enter dari input terakhir
                    break;
                }

                case 3:
                    System.out.println("\n--- INFORMASI PROGRAM ---");
                    System.out.println("Program menghitung resistor pembatas arus LED dengan Hukum Ohm.");
                    System.out.println("Rumus resistor : R = (Vs - Vf) / I");
                    System.out.println("Rumus arus     : I = (Vs - Vf) / R");
                    System.out.println("Rumus daya     : P = I x I x R");
                    System.out.println("Vf: Merah 2.0 V, Kuning 2.1 V, Hijau 2.2 V, Biru 3.0 V, Putih 3.0 V");
                    System.out.println("Arus aman LED  : 5 mA sampai 20 mA");
                    break;

                case 4:
                    System.out.println("\nProgram selesai. Terima kasih!");
                    break;

                default:
                    System.out.println("\nError: pilihan menu tidak valid, masukkan angka 1-4!");
            }

            // Kembali ke menu utama setelah proses selesai
            if (pilihan != 4) {
                System.out.print("\nTekan Enter untuk kembali ke menu utama...");
                input.nextLine();
            }

        } while (pilihan != 4);

        input.close();
    }
}