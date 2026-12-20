/*
 * Tugas Praktikum 1 - Personal (Week 5)
 * Mata Kuliah : COSC6025036 Data Structures and Algorithm Analysis
 * Nama        : Mohamad Reza
 * NIM         : 2902843904
 */

import java.util.ArrayList;
import java.util.Collections;

/**
 * Kelas utilitas yang menyediakan operasi-operasi dasar pada struktur data
 * dinamis ArrayList<Integer> dengan indeks berbasis 0.
 */
public class ArrayListOperations {

    /**
     * Menelusuri seluruh elemen ArrayList dari indeks 0 sampai size() - 1
     * menggunakan perulangan for, lalu menampilkannya dalam format
     * [e1, e2, ...].
     *
     * Kompleksitas Waktu : O(n)
     * Kompleksitas Ruang : O(n) (salinan tampilan sementara)
     */
    public static void traversal(ArrayList<Integer> list) {
        if (list == null) {
            System.out.println("ArrayList Traversal: null");
            return;
        }

        ArrayList<Integer> salinan = new ArrayList<>(list.size());
        for (int i = 0; i < list.size(); i++) {
            salinan.add(list.get(i));
        }
        System.out.println("ArrayList Traversal: " + salinan.toString());
    }

    /**
     * Menelusuri seluruh elemen ArrayList tanpa mencetak ke konsol.
     * Digunakan untuk pengukuran waktu traversal murni di memori agar tidak
     * terdistorsi oleh latensi output konsol. Mengembalikan jumlah elemen
     * (checksum) untuk mencegah optimasi dead-code elimination oleh JVM.
     *
     * Kompleksitas Waktu : O(n)
     */
    public static long traverseOnly(ArrayList<Integer> list) {
        if (list == null) {
            return 0L;
        }

        long checksum = 0L;
        for (int i = 0; i < list.size(); i++) {
            Integer nilai = list.get(i);
            if (nilai != null) {
                checksum += nilai;
            }
        }
        return checksum;
    }

    /**
     * Menambahkan elemen baru di bagian akhir ArrayList.
     *
     * Kompleksitas Waktu : O(1) teramortisasi (O(n) saat kapasitas internal diperbesar)
     */
    public static void add(ArrayList<Integer> list, int value) {
        if (list == null) {
            throw new IllegalArgumentException("ArrayList tidak boleh bernilai null.");
        }
        list.add(value);
    }

    /**
     * Menyisipkan elemen baru pada posisi indeks tertentu (method overload).
     * Elemen mulai dari posisi index akan digeser satu langkah ke kanan
     * secara otomatis oleh ArrayList.
     *
     * Kompleksitas Waktu : O(n)
     */
    public static void add(ArrayList<Integer> list, int value, int index) {
        if (list == null) {
            throw new IllegalArgumentException("ArrayList tidak boleh bernilai null.");
        }
        if (index < 0 || index > list.size()) {
            throw new IndexOutOfBoundsException(
                "Indeks penyisipan tidak valid: " + index + " (rentang valid: 0 s.d. " + list.size() + ")"
            );
        }
        list.add(index, value);
    }

    /**
     * Menghapus elemen pada posisi indeks tertentu setelah memvalidasi batas
     * indeks agar tidak memicu IndexOutOfBoundsException tanpa pesan jelas.
     * Elemen di sebelah kanan indeks akan digeser satu langkah ke kiri.
     *
     * Kompleksitas Waktu : O(n)
     *
     * @param list  ArrayList sasaran
     * @param index posisi elemen yang akan dihapus (0 s.d. list.size() - 1)
     * @return nilai elemen yang berhasil dihapus
     */
    public static int remove(ArrayList<Integer> list, int index) {
        if (list == null) {
            throw new IllegalArgumentException("ArrayList tidak boleh bernilai null.");
        }
        if (list.isEmpty()) {
            throw new IllegalArgumentException("Tidak dapat menghapus elemen dari ArrayList kosong.");
        }
        if (index < 0 || index >= list.size()) {
            throw new IndexOutOfBoundsException(
                "Indeks penghapusan tidak valid: " + index + " (rentang valid: 0 s.d. " + (list.size() - 1) + ")"
            );
        }
        return list.remove(index);
    }

    /**
     * Mencari nilai target secara linear dengan memeriksa elemen satu per satu
     * mulai dari indeks 0 sampai size() - 1.
     *
     * Kompleksitas Waktu : O(n)
     *
     * @param list   ArrayList yang akan dicari
     * @param target nilai yang dicari
     * @return indeks pertama tempat target ditemukan, atau -1 jika tidak ada
     */
    public static int search(ArrayList<Integer> list, int target) {
        if (list == null) {
            return -1;
        }

        for (int i = 0; i < list.size(); i++) {
            Integer elemen = list.get(i);
            if (elemen != null && elemen == target) {
                return i;
            }
        }
        return -1;
    }

    /**
     * Mengurutkan seluruh elemen ArrayList secara menaik (ascending)
     * menggunakan metode standar Collections.sort() (algoritma TimSort).
     *
     * Kompleksitas Waktu : O(n log n)
     */
    public static void sort(ArrayList<Integer> list) {
        if (list == null) {
            throw new IllegalArgumentException("ArrayList tidak boleh bernilai null.");
        }
        Collections.sort(list);
    }
}
