/*
 * Tugas Praktikum 1 - Personal (Week 5)
 * Nama : Mohamad Reza
 * NIM  : 2902843904
 */

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Random;

/**
 * Program utama untuk membandingkan operasi dasar Array (int[]) dan ArrayList<Integer>.
 */
public class Comparison {

    public static void main(String[] args) {
        // ===== Data uji kecil (5 elemen) =====
        int[] arrKecil = {10, 20, 30, 40, 50};
        ArrayList<Integer> listKecil = new ArrayList<>(Arrays.asList(10, 20, 30, 40, 50));

        // 1. Traversal
        ArrayOperations.traversal(arrKecil);
        ArrayListOperations.traversal(listKecil);
        System.out.println();

        // 2. Pencarian linear (target 30) dan pengukuran waktu
        long mulai = System.nanoTime();
        int idxArr = ArrayOperations.linearSearch(arrKecil, 30);
        double waktuCariArr = (System.nanoTime() - mulai) / 1_000_000.0;

        mulai = System.nanoTime();
        int idxList = ArrayListOperations.search(listKecil, 30);
        double waktuCariList = (System.nanoTime() - mulai) / 1_000_000.0;

        System.out.println("Pencarian 30 dalam Array: Ditemukan di indeks " + idxArr);
        System.out.println("Pencarian 30 dalam ArrayList: Ditemukan di indeks " + idxList);
        System.out.println();

        // 3. Penyisipan elemen 25 di indeks 2 (menggunakan salinan agar data asli utuh)
        int[] arrSisip = ArrayOperations.insert(Arrays.copyOf(arrKecil, arrKecil.length), 25, 2);
        ArrayList<Integer> listSisip = new ArrayList<>(listKecil);
        ArrayListOperations.add(listSisip, 25, 2);

        System.out.println("Array setelah penyisipan elemen 25: " + Arrays.toString(arrSisip));
        System.out.println("ArrayList setelah penyisipan elemen 25: " + listSisip);
        System.out.println();

        System.out.printf("Waktu eksekusi pencarian pada Array: %.4f ms%n", waktuCariArr);
        System.out.printf("Waktu eksekusi pencarian pada ArrayList: %.4f ms%n", waktuCariList);
        System.out.println();

        // 4. Demo singkat operasi tambahan (Binary Search, Deletion, Sorting)
        int idxBin = ArrayOperations.binarySearch(arrKecil, 30);
        int[] arrHapus = ArrayOperations.delete(Arrays.copyOf(arrKecil, arrKecil.length), 2);
        ArrayList<Integer> listHapus = new ArrayList<>(listKecil);
        ArrayListOperations.remove(listHapus, 2);
        ArrayList<Integer> listAcakKecil = new ArrayList<>(Arrays.asList(40, 10, 50, 20, 30));
        ArrayListOperations.sort(listAcakKecil);

        System.out.println("Binary Search 30 dalam Array: Ditemukan di indeks " + idxBin);
        System.out.println("Array setelah penghapusan indeks 2: " + Arrays.toString(arrHapus));
        System.out.println("ArrayList setelah penghapusan indeks 2: " + listHapus);
        System.out.println("ArrayList acak setelah diurutkan: " + listAcakKecil);
        System.out.println();

        // ===== Data uji besar (1000 elemen) =====
        int n = 1000;
        int[] arrBesar = new int[n];
        ArrayList<Integer> listBesar = new ArrayList<>(n);
        for (int i = 0; i < n; i++) {
            arrBesar[i] = i + 1;
            listBesar.add(i + 1);
        }

        Random rand = new Random(42);
        ArrayList<Integer> listAcakBesar = new ArrayList<>(n);
        for (int i = 0; i < n; i++) {
            listAcakBesar.add(rand.nextInt(10000));
        }

        // Traversal (penjumlahan elemen tanpa cetak ke konsol)
        long total = 0;
        mulai = System.nanoTime();
        for (int i = 0; i < arrBesar.length; i++) {
            total += arrBesar[i];
        }
        double tTravArr = (System.nanoTime() - mulai) / 1_000_000.0;

        mulai = System.nanoTime();
        for (int i = 0; i < listBesar.size(); i++) {
            total += listBesar.get(i);
        }
        double tTravList = (System.nanoTime() - mulai) / 1_000_000.0;

        // Linear Search (target 750)
        mulai = System.nanoTime();
        ArrayOperations.linearSearch(arrBesar, 750);
        double tLinArr = (System.nanoTime() - mulai) / 1_000_000.0;

        mulai = System.nanoTime();
        ArrayListOperations.search(listBesar, 750);
        double tLinList = (System.nanoTime() - mulai) / 1_000_000.0;

        // Binary Search pada Array (target 750)
        mulai = System.nanoTime();
        ArrayOperations.binarySearch(arrBesar, 750);
        double tBinArr = (System.nanoTime() - mulai) / 1_000_000.0;

        // Insertion di indeks 500 (salinan ArrayList dibuat sebelum timer)
        mulai = System.nanoTime();
        ArrayOperations.insert(arrBesar, 9999, 500);
        double tInsArr = (System.nanoTime() - mulai) / 1_000_000.0;

        ArrayList<Integer> salinIns = new ArrayList<>(listBesar);
        mulai = System.nanoTime();
        ArrayListOperations.add(salinIns, 9999, 500);
        double tInsList = (System.nanoTime() - mulai) / 1_000_000.0;

        // Deletion di indeks 500 (salinan ArrayList dibuat sebelum timer)
        mulai = System.nanoTime();
        ArrayOperations.delete(arrBesar, 500);
        double tDelArr = (System.nanoTime() - mulai) / 1_000_000.0;

        ArrayList<Integer> salinDel = new ArrayList<>(listBesar);
        mulai = System.nanoTime();
        ArrayListOperations.remove(salinDel, 500);
        double tDelList = (System.nanoTime() - mulai) / 1_000_000.0;

        // Sorting ArrayList dengan Collections.sort()
        mulai = System.nanoTime();
        ArrayListOperations.sort(listAcakBesar);
        double tSortList = (System.nanoTime() - mulai) / 1_000_000.0;

        // Gunakan nilai total secara diam agar variabel tidak dianggap mubazir
        if (total == -1) {
            System.out.println(total);
        }

        // ===== Tabel perbandingan ringkas (1000 elemen) =====
        String garis = "+-----------------+------------+----------------+";
        System.out.println("Perbandingan Waktu Eksekusi (1000 elemen):");
        System.out.println(garis);
        System.out.printf("| %-15s | %-10s | %-14s |%n", "Operasi", "Array (ms)", "ArrayList (ms)");
        System.out.println(garis);
        System.out.printf("| %-15s | %10.4f | %14.4f |%n", "Traversal", tTravArr, tTravList);
        System.out.printf("| %-15s | %10.4f | %14.4f |%n", "Linear Search", tLinArr, tLinList);
        System.out.printf("| %-15s | %10.4f | %14s |%n", "Binary Search", tBinArr, "-");
        System.out.printf("| %-15s | %10.4f | %14.4f |%n", "Insertion (500)", tInsArr, tInsList);
        System.out.printf("| %-15s | %10.4f | %14.4f |%n", "Deletion (500)", tDelArr, tDelList);
        System.out.printf("| %-15s | %10s | %14.4f |%n", "Sorting (acak)", "-", tSortList);
        System.out.println(garis);
    }
}
