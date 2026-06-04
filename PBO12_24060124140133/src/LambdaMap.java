import java.util.HashMap;
import java.util.Map;

/**
 * File: LambdaMap.java
 * Nama : Muhammad Hafidh Al-Ghifari/24060124140133
 * Deskripsi: Menampilkan key (NIM) dan value (nama mahasiswa) dari Map
 *            menggunakan ekspresi lambda.
 */
public class LambdaMap {
    public static void main(String[] args) {
        Map<String, String> mahasiswaMap = new HashMap<>();
        mahasiswaMap.put("24060124140133", "Muhammad Hafidh Al-Ghifari");
        mahasiswaMap.put("24060124140134", "Adi Pratama");
        mahasiswaMap.put("24060124140135", "Bambang Susilo");
        mahasiswaMap.put("24060124140136", "Cici Rahayu");

        //lambda digunakan untuk menampilkan key dan value dari Map
        mahasiswaMap.forEach((nim, nama) -> System.out.println("NIM: " + nim + " | Nama: " + nama));
    }
}
