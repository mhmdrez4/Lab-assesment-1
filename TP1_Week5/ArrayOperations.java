/*
 * Tugas Praktikum 1 - Personal (Week 5)
 * Mata Kuliah : COSC6025036 Data Structures and Algorithm Analysis
 * Nama        : Mohamad Reza
 * NIM         : 2902843904
 */

import java.util.Arrays;

/**
 * Kelas utilitas yang menyediakan operasi-operasi dasar pada struktur data
 * Array statis bertipe primitif (int[]) dengan indeks berbasis 0.
 *
 * Seluruh operasi yang mengubah ukuran array (insert/delete) akan membentuk
 * array baru menggunakan System.arraycopy() sehingga data uji asli tidak
 * ikut bermutasi (menghindari efek samping pass-by-reference di Java).
 */
public class ArrayOperations {

    /**
     * Menelusuri seluruh elemen array dari indeks 0 sampai length - 1
     * menggunakan perulangan for, lalu menampilkannya dalam format
     * [e1, e2, ...] dengan Arrays.toString().
     *
     * Kompleksitas Waktu : O(n)
     * Kompleksitas Ruang : O(n) (salinan tampilan sementara)
     */
    public static void traversal(int[] arr) {
        if (arr == null) {
            System.out.println("Array Traversal: null");
            return;
        }

        int[] salinan = new int[arr.length];
        for (int i = 0; i < arr.length; i++) {
            salinan[i] = arr[i];
        }
        System.out.println("Array Traversal: " + Arrays.toString(salinan));
    }

    /**
     * Menelusuri seluruh elemen array tanpa mencetak ke konsol.
     * Digunakan untuk pengukuran waktu traversal murni di memori agar tidak
     * terdistorsi oleh latensi output konsol. Mengembalikan jumlah elemen
     * (checksum) untuk mencegah optimasi dead-code elimination oleh JVM.
     *
     * Kompleksitas Waktu : O(n)
     */
    public static long traverseOnly(int[] arr) {
        if (arr == null) {
            return 0L;
        }

        long checksum = 0L;
        for (int i = 0; i < arr.length; i++) {
            checksum += arr[i];
        }
        return checksum;
    }

    /**
     * Mencari nilai target secara linear dengan memeriksa elemen satu per satu
     * mulai dari indeks 0 hingga length - 1.
     *
     * Kompleksitas Waktu : O(n) (kasus terbaik O(1), kasus terburuk O(n))
     *
     * @param arr    array integer yang akan dicari
     * @param target nilai yang dicari
     * @return indeks pertama tempat target ditemukan, atau -1 jika tidak ada
     */
    public static int linearSearch(int[] arr, int target) {
        if (arr == null) {
            return -1;
        }

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                return i;
            }
        }
        return -1;
    }

    /**
     * Mencari nilai target menggunakan algoritma Binary Search secara iteratif.
     *
     * SYARAT WAJIB:
     * Array masukan HARUS sudah terurut menaik (ascending). Metode ini sengaja
     * tidak menjalankan pengecekan/pengurutan ulang di dalamnya agar tetap
     * bekerja pada kompleksitas murni O(log n). Gunakan isSorted() dan
     * sortCopy() terlebih dahulu apabila sumber data belum pasti terurut.
     *
     * Alur logika:
     * Membagi rentang pencarian menjadi dua bagian di titik tengah (mid).
     * Jika nilai tengah sama dengan target, kembalikan indeks mid; jika lebih
     * kecil, geser batas kiri; jika lebih besar, geser batas kanan.
     *
     * Kompleksitas Waktu : O(log n)
     * Kompleksitas Ruang : O(1)
     *
     * @param arr    array integer yang SUDAH terurut menaik
     * @param target nilai yang dicari
     * @return indeks target jika ditemukan, atau -1 jika tidak ditemukan
     */
    public static int binarySearch(int[] arr, int target) {
        if (arr == null || arr.length == 0) {
            return -1;
        }

        int kiri = 0;
        int kanan = arr.length - 1;

        while (kiri <= kanan) {
            int tengah = kiri + (kanan - kiri) / 2;

            if (arr[tengah] == target) {
                return tengah;
            } else if (arr[tengah] < target) {
                kiri = tengah + 1;
            } else {
                kanan = tengah - 1;
            }
        }
        return -1;
    }

    /**
     * Memeriksa apakah array sudah terurut secara menaik (ascending).
     *
     * Kompleksitas Waktu : O(n)
     */
    public static boolean isSorted(int[] arr) {
        if (arr == null || arr.length <= 1) {
            return true;
        }

        for (int i = 0; i < arr.length - 1; i++) {
            if (arr[i] > arr[i + 1]) {
                return false;
            }
        }
        return true;
    }

    /**
     * Membuat salinan array lalu mengurutkannya secara menaik menggunakan
     * Arrays.sort() tanpa memodifikasi array asli.
     *
     * Kompleksitas Waktu : O(n log n)
     */
    public static int[] sortCopy(int[] arr) {
        if (arr == null) {
            return new int[0];
        }

        int[] salinan = Arrays.copyOf(arr, arr.length);
        Arrays.sort(salinan);
        return salinan;
    }

    /**
     * Menyisipkan elemen baru pada indeks tertentu dengan membentuk array baru
     * berukuran (length + 1) dan menyalin blok elemen memakai System.arraycopy()
     * agar pergeseran lebih efisien dibanding perulangan manual.
     *
     * Kompleksitas Waktu : O(n)
     * Kompleksitas Ruang : O(n)
     *
     * @param arr   array asal (tidak akan dimodifikasi)
     * @param value nilai integer yang akan disisipkan
     * @param index posisi penyisipan yang valid (0 s.d. arr.length)
     * @return array baru yang sudah berisi elemen sisipan
     */
    public static int[] insert(int[] arr, int value, int index) {
        if (arr == null) {
            throw new IllegalArgumentException("Array tidak boleh bernilai null.");
        }
        if (index < 0 || index > arr.length) {
            throw new IndexOutOfBoundsException(
                "Indeks penyisipan tidak valid: " + index + " (rentang valid: 0 s.d. " + arr.length + ")"
            );
        }

        int[] arrayBaru = new int[arr.length + 1];
        // Salin elemen sebelum indeks sisip
        System.arraycopy(arr, 0, arrayBaru, 0, index);
        // Tempatkan elemen baru
        arrayBaru[index] = value;
        // Geser elemen mulai dari indeks sisip ke kanan satu posisi
        System.arraycopy(arr, index, arrayBaru, index + 1, arr.length - index);

        return arrayBaru;
    }

    /**
     * Menghapus elemen pada indeks tertentu dengan membentuk array baru
     * berukuran (length - 1) dan menyalin sisa elemen memakai
     * System.arraycopy().
     *
     * Kompleksitas Waktu : O(n)
     * Kompleksitas Ruang : O(n)
     *
     * @param arr   array asal (tidak akan dimodifikasi)
     * @param index posisi elemen yang akan dihapus (0 s.d. arr.length - 1)
     * @return array baru tanpa elemen pada posisi index
     */
    public static int[] delete(int[] arr, int index) {
        if (arr == null) {
            throw new IllegalArgumentException("Array tidak boleh bernilai null.");
        }
        if (arr.length == 0) {
            throw new IllegalArgumentException("Tidak dapat menghapus elemen dari array kosong.");
        }
        if (index < 0 || index >= arr.length) {
            throw new IndexOutOfBoundsException(
                "Indeks penghapusan tidak valid: " + index + " (rentang valid: 0 s.d. " + (arr.length - 1) + ")"
            );
        }

        int[] arrayBaru = new int[arr.length - 1];
        // Salin elemen sebelum indeks hapus
        System.arraycopy(arr, 0, arrayBaru, 0, index);
        // Geser elemen setelah indeks hapus ke kiri satu posisi
        System.arraycopy(arr, index + 1, arrayBaru, index, arr.length - index - 1);

        return arrayBaru;
    }

    /**
     * Helper untuk menghapus kemunculan pertama suatu nilai pada array.
     * Jika nilai tidak ditemukan, mengembalikan salinan array asli.
     *
     * Kompleksitas Waktu : O(n)
     */
    public static int[] deleteByValue(int[] arr, int value) {
        if (arr == null) {
            throw new IllegalArgumentException("Array tidak boleh bernilai null.");
        }

        int indeks = linearSearch(arr, value);
        if (indeks == -1) {
            return Arrays.copyOf(arr, arr.length);
        }
        return delete(arr, indeks);
    }
}
