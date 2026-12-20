/*
 * Tugas Praktikum 1 - Personal (Week 5)
 * Nama : Mohamad Reza
 * NIM  : 2902843904
 */

import java.util.ArrayList;
import java.util.Collections;

/**
 * Kelas utilitas berisi operasi dasar pada ArrayList<Integer>.
 */
public class ArrayListOperations {

    // Menelusuri seluruh elemen ArrayList dari indeks 0 sampai size() - 1 lalu mencetaknya.
    // Kompleksitas waktu: O(n)
    public static void traversal(ArrayList<Integer> list) {
        StringBuilder hasil = new StringBuilder("[");
        for (int i = 0; i < list.size(); i++) {
            hasil.append(list.get(i));
            if (i < list.size() - 1) {
                hasil.append(", ");
            }
        }
        hasil.append("]");
        System.out.println("ArrayList Traversal: " + hasil);
    }

    // Menambahkan elemen baru di bagian akhir ArrayList.
    // Kompleksitas waktu: O(1) teramortisasi
    public static void add(ArrayList<Integer> list, int value) {
        list.add(value);
    }

    // Menyisipkan elemen baru pada indeks tertentu (method overload).
    // Kompleksitas waktu: O(n)
    public static void add(ArrayList<Integer> list, int value, int index) {
        if (index < 0 || index > list.size()) {
            throw new IndexOutOfBoundsException("Indeks penyisipan tidak valid: " + index);
        }
        list.add(index, value);
    }

    // Menghapus elemen pada indeks tertentu.
    // Kompleksitas waktu: O(n)
    public static int remove(ArrayList<Integer> list, int index) {
        if (index < 0 || index >= list.size()) {
            throw new IndexOutOfBoundsException("Indeks penghapusan tidak valid: " + index);
        }
        return list.remove(index);
    }

    // Mencari target secara linear dari indeks 0; mengembalikan indeks atau -1 jika tidak ada.
    // Kompleksitas waktu: O(n)
    public static int search(ArrayList<Integer> list, int target) {
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i) == target) {
                return i;
            }
        }
        return -1;
    }

    // Mengurutkan elemen ArrayList secara menaik menggunakan Collections.sort().
    // Kompleksitas waktu: O(n log n)
    public static void sort(ArrayList<Integer> list) {
        Collections.sort(list);
    }
}
