/*
 * Tugas Praktikum 1 - Personal (Week 5)
 * Nama : Mohamad Reza
 * NIM  : 2902843904
 */

/**
 * Kelas utilitas berisi operasi dasar pada Array statis (int[]).
 */
public class ArrayOperations {

    // Menelusuri seluruh elemen array dari indeks 0 sampai length - 1 lalu mencetaknya.
    // Kompleksitas waktu: O(n)
    public static void traversal(int[] arr) {
        StringBuilder hasil = new StringBuilder("[");
        for (int i = 0; i < arr.length; i++) {
            hasil.append(arr[i]);
            if (i < arr.length - 1) {
                hasil.append(", ");
            }
        }
        hasil.append("]");
        System.out.println("Array Traversal: " + hasil);
    }

    // Mencari target secara berurutan dari indeks 0; mengembalikan indeks atau -1 jika tidak ada.
    // Kompleksitas waktu: O(n)
    public static int linearSearch(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                return i;
            }
        }
        return -1;
    }

    // Pencarian biner iteratif (syarat: array harus sudah terurut menaik).
    // Kompleksitas waktu: O(log n)
    public static int binarySearch(int[] arr, int target) {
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

    // Menyisipkan elemen baru pada indeks tertentu menggunakan array baru dan System.arraycopy().
    // Kompleksitas waktu: O(n)
    public static int[] insert(int[] arr, int value, int index) {
        if (index < 0 || index > arr.length) {
            throw new IndexOutOfBoundsException("Indeks penyisipan tidak valid: " + index);
        }

        int[] baru = new int[arr.length + 1];
        System.arraycopy(arr, 0, baru, 0, index);
        baru[index] = value;
        System.arraycopy(arr, index, baru, index + 1, arr.length - index);
        return baru;
    }

    // Menghapus elemen pada indeks tertentu menggunakan array baru dan System.arraycopy().
    // Kompleksitas waktu: O(n)
    public static int[] delete(int[] arr, int index) {
        if (index < 0 || index >= arr.length) {
            throw new IndexOutOfBoundsException("Indeks penghapusan tidak valid: " + index);
        }

        int[] baru = new int[arr.length - 1];
        System.arraycopy(arr, 0, baru, 0, index);
        System.arraycopy(arr, index + 1, baru, index, arr.length - index - 1);
        return baru;
    }
}
