/*
 * Tugas Praktikum 1 - Personal (Week 5)
 * Mata Kuliah : COSC6025036 Data Structures and Algorithm Analysis
 * Nama        : Mohamad Reza
 * NIM         : 2902843904
 */

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Random;

/**
 * Kelas utama untuk mendemonstrasikan dan membandingkan performa operasi dasar
 * antara Array statis (int[]) dan ArrayList dinamis (ArrayList<Integer>) pada
 * dua skenario data uji: kecil (5 elemen) dan besar (1000 elemen).
 *
 * Seluruh pengukuran waktu menggunakan System.nanoTime() yang dikonversi ke
 * milidetik (selisih / 1_000_000.0). Untuk menjaga keadilan pengujian, data
 * uji asli tidak dimutasi langsung melainkan disalin terlebih dahulu.
 */
public class Comparison {

    private static final int WARMUP_ITERASI = 1000;
    private static final int JUMLAH_ITERASI = 5000;
    private static final long RANDOM_SEED = 42L;

    // Sink volatile untuk mencegah JIT mengeliminasi hasil operasi selama benchmark
    private static volatile long sink = 0L;

    public static void main(String[] args) {
        // =====================================================================
        // DATA UJI 1 (Kecil - 5 elemen)
        // =====================================================================
        final int[] dataArrayKecil = {10, 20, 30, 40, 50};
        final ArrayList<Integer> dataListKecil = buatArrayListDariArray(dataArrayKecil);
        final int targetKecil = 30;
        final int nilaiSisipKecil = 25;
        final int indeksSisipKecil = 2;

        // 1. Traversal (mengikuti format output soal secara tepat)
        ArrayOperations.traversal(dataArrayKecil);
        ArrayListOperations.traversal(dataListKecil);
        System.out.println();

        // 2. Pencarian Linear (mengukur waktu sekaligus menampilkan indeks)
        long mulaiCariArrKecil = System.nanoTime();
        int idxCariArrKecil = ArrayOperations.linearSearch(dataArrayKecil, targetKecil);
        long selesaiCariArrKecil = System.nanoTime();
        double waktuCariArrKecil = keMilidetik(selesaiCariArrKecil - mulaiCariArrKecil);

        long mulaiCariListKecil = System.nanoTime();
        int idxCariListKecil = ArrayListOperations.search(dataListKecil, targetKecil);
        long selesaiCariListKecil = System.nanoTime();
        double waktuCariListKecil = keMilidetik(selesaiCariListKecil - mulaiCariListKecil);

        System.out.println("Pencarian " + targetKecil + " dalam Array: " + formatHasilCari(idxCariArrKecil));
        System.out.println("Pencarian " + targetKecil + " dalam ArrayList: " + formatHasilCari(idxCariListKecil));
        System.out.println();

        // 3. Penyisipan pada indeks 2 (menggunakan salinan agar data asli tetap utuh)
        int[] salinanArrSisipKecil = Arrays.copyOf(dataArrayKecil, dataArrayKecil.length);
        int[] hasilArrSisipKecil = ArrayOperations.insert(salinanArrSisipKecil, nilaiSisipKecil, indeksSisipKecil);

        ArrayList<Integer> salinanListSisipKecil = new ArrayList<>(dataListKecil);
        ArrayListOperations.add(salinanListSisipKecil, nilaiSisipKecil, indeksSisipKecil);

        System.out.println("Array setelah penyisipan elemen " + nilaiSisipKecil + ": " + Arrays.toString(hasilArrSisipKecil));
        System.out.println("ArrayList setelah penyisipan elemen " + nilaiSisipKecil + ": " + salinanListSisipKecil);
        System.out.println();

        // 4. Waktu eksekusi pencarian tunggal Data Uji 1
        System.out.printf("Waktu eksekusi pencarian pada Array: %.5f ms%n", waktuCariArrKecil);
        System.out.printf("Waktu eksekusi pencarian pada ArrayList: %.5f ms%n", waktuCariListKecil);

        // =====================================================================
        // DEMONSTRASI OPERASI TAMBAHAN (Data Uji 1 & Contoh Pengurutan Acak)
        // =====================================================================
        System.out.println();
        System.out.println("-------------------------------------------------------------------------------------------------------");
        System.out.println("DEMONSTRASI OPERASI TAMBAHAN");
        System.out.println("-------------------------------------------------------------------------------------------------------");

        // Binary Search pada Array (memastikan data terurut tanpa memutasi aslinya)
        int[] arrUntukBinary = ArrayOperations.isSorted(dataArrayKecil)
            ? dataArrayKecil
            : ArrayOperations.sortCopy(dataArrayKecil);
        int idxBinaryKecil = ArrayOperations.binarySearch(arrUntukBinary, targetKecil);
        System.out.println("Binary Search " + targetKecil + " dalam Array (terurut): " + formatHasilCari(idxBinaryKecil));

        // Penghapusan elemen pada indeks 2 (salinan data asli agar data uji utuh)
        final int indeksHapusKecil = 2;
        int[] hasilArrHapusKecil = ArrayOperations.delete(dataArrayKecil, indeksHapusKecil);
        ArrayList<Integer> salinanListHapusKecil = new ArrayList<>(dataListKecil);
        int elemenDihapus = ArrayListOperations.remove(salinanListHapusKecil, indeksHapusKecil);

        System.out.println("Penghapusan indeks " + indeksHapusKecil + " (nilai " + elemenDihapus + "):");
        System.out.println("  Array sebelum dihapus     : " + Arrays.toString(dataArrayKecil));
        System.out.println("  Array setelah dihapus     : " + Arrays.toString(hasilArrHapusKecil));
        System.out.println("  ArrayList sebelum dihapus : " + dataListKecil);
        System.out.println("  ArrayList setelah dihapus : " + salinanListHapusKecil);

        // Helper penghapusan berdasarkan nilai pada Array
        int[] hasilHapusNilai = ArrayOperations.deleteByValue(dataArrayKecil, 40);
        System.out.println("  Array hapus nilai 40      : " + Arrays.toString(hasilHapusNilai));

        // Verifikasi bahwa data uji asli tetap tidak berubah
        System.out.println("Verifikasi data asli utuh   : Array=" + Arrays.toString(dataArrayKecil) + ", ArrayList=" + dataListKecil);

        // Pengurutan ArrayList dari data acak menggunakan Collections.sort()
        ArrayList<Integer> listAcakContoh = new ArrayList<>(Arrays.asList(42, 7, 19, 3, 28, 15, 50, 11));
        ArrayList<Integer> listAcakTerurut = new ArrayList<>(listAcakContoh);
        ArrayListOperations.sort(listAcakTerurut);
        System.out.println();
        System.out.println("Pengurutan ArrayList (Collections.sort()):");
        System.out.println("  Sebelum diurutkan         : " + listAcakContoh);
        System.out.println("  Sesudah diurutkan         : " + listAcakTerurut);

        // =====================================================================
        // DATA UJI 2 (Besar - 1000 elemen)
        // =====================================================================
        final int ukuranBesar = 1000;
        final int[] dataArrayBesar = new int[ukuranBesar];
        for (int i = 0; i < ukuranBesar; i++) {
            dataArrayBesar[i] = i + 1; // Data terurut 1 s.d. 1000
        }
        final ArrayList<Integer> dataListBesar = buatArrayListDariArray(dataArrayBesar);

        final int targetBesar = 750;
        final int nilaiSisipBesar = 9999;
        final int indeksTengahBesar = 500;

        // Siapkan salinan terurut khusus untuk binarySearch
        final int[] arrBesarTerurut = ArrayOperations.isSorted(dataArrayBesar)
            ? dataArrayBesar
            : ArrayOperations.sortCopy(dataArrayBesar);

        // Siapkan data acak 1000 elemen untuk pengujian Collections.sort()
        final ArrayList<Integer> listAcakBesar = buatArrayListAcak(ukuranBesar, 10_000, RANDOM_SEED);

        // =====================================================================
        // BENCHMARK RATA-RATA (WARM-UP + JUMLAH_ITERASI)
        // =====================================================================
        warmUp(dataArrayKecil, dataListKecil, targetKecil, nilaiSisipKecil, indeksSisipKecil,
               dataArrayBesar, arrBesarTerurut, dataListBesar, listAcakBesar, targetBesar, nilaiSisipBesar, indeksTengahBesar);

        // --- Pengukuran Data Uji Kecil (5 elemen) ---
        double tTravArrKecil = ukurTraversalArray(dataArrayKecil);
        double tTravListKecil = ukurTraversalList(dataListKecil);
        double tLinArrKecil = ukurLinearSearchArray(dataArrayKecil, targetKecil);
        double tLinListKecil = ukurSearchList(dataListKecil, targetKecil);
        double tBinArrKecil = ukurBinarySearchArray(arrUntukBinary, targetKecil);
        double tInsArrKecil = ukurInsertArray(dataArrayKecil, nilaiSisipKecil, indeksSisipKecil);
        double tInsListKecil = ukurInsertList(dataListKecil, nilaiSisipKecil, indeksSisipKecil);
        double tDelArrKecil = ukurDeleteArray(dataArrayKecil, indeksHapusKecil);
        double tDelListKecil = ukurDeleteList(dataListKecil, indeksHapusKecil);
        double tSortListKecil = ukurSortList(listAcakContoh);

        // --- Pengukuran Data Uji Besar (1000 elemen) ---
        double tTravArrBesar = ukurTraversalArray(dataArrayBesar);
        double tTravListBesar = ukurTraversalList(dataListBesar);
        double tLinArrBesar = ukurLinearSearchArray(dataArrayBesar, targetBesar);
        double tLinListBesar = ukurSearchList(dataListBesar, targetBesar);
        double tBinArrBesar = ukurBinarySearchArray(arrBesarTerurut, targetBesar);
        double tInsArrBesar = ukurInsertArray(dataArrayBesar, nilaiSisipBesar, indeksTengahBesar);
        double tInsListBesar = ukurInsertList(dataListBesar, nilaiSisipBesar, indeksTengahBesar);
        double tDelArrBesar = ukurDeleteArray(dataArrayBesar, indeksTengahBesar);
        double tDelListBesar = ukurDeleteList(dataListBesar, indeksTengahBesar);
        double tSortListBesar = ukurSortList(listAcakBesar);

        // =====================================================================
        // TABEL PERBANDINGAN WAKTU EKSEKUSI
        // =====================================================================
        System.out.println();
        System.out.println("=======================================================================================================");
        System.out.println("TABEL PERBANDINGAN WAKTU EKSEKUSI (rata-rata " + JUMLAH_ITERASI + " iterasi setelah warm-up, satuan ms)");
        System.out.println("=======================================================================================================");
        String garis = "+--------------------------+-------------+------------+----------------+------------------------------+";
        System.out.println(garis);
        System.out.printf("| %-24s | %-11s | %-10s | %-14s | %-28s |%n",
            "Operasi", "Ukuran Data", "Array (ms)", "ArrayList (ms)", "Keterangan / Kompleksitas");
        System.out.println(garis);

        // Baris Data Uji Kecil (5 elemen)
        cetakBaris("Traversal", "5 elemen", fmt(tTravArrKecil), fmt(tTravListKecil), "O(n) - akses tiap elemen");
        cetakBaris("Linear Search (t=30)", "5 elemen", fmt(tLinArrKecil), fmt(tLinListKecil), "O(n) - cari sekuensial");
        cetakBaris("Binary Search (t=30)", "5 elemen", fmt(tBinArrKecil), "-", "O(log n) - data terurut");
        cetakBaris("Insertion (indeks 2)", "5 elemen", fmt(tInsArrKecil), fmt(tInsListKecil), "O(n) - geser elemen");
        cetakBaris("Deletion (indeks 2)", "5 elemen", fmt(tDelArrKecil), fmt(tDelListKecil), "O(n) - geser elemen");
        cetakBaris("Sorting (data acak)", "8 elemen", "-", fmt(tSortListKecil), "O(n log n) Collections.sort");
        System.out.println(garis);

        // Baris Data Uji Besar (1000 elemen)
        cetakBaris("Traversal", "1000 elemen", fmt(tTravArrBesar), fmt(tTravListBesar), "O(n) - akses tiap elemen");
        cetakBaris("Linear Search (t=750)", "1000 elemen", fmt(tLinArrBesar), fmt(tLinListBesar), "O(n) - cari sekuensial");
        cetakBaris("Binary Search (t=750)", "1000 elemen", fmt(tBinArrBesar), "-", "O(log n) - data terurut");
        cetakBaris("Insertion (indeks 500)", "1000 elemen", fmt(tInsArrBesar), fmt(tInsListBesar), "O(n) - arraycopy vs add()");
        cetakBaris("Deletion (indeks 500)", "1000 elemen", fmt(tDelArrBesar), fmt(tDelListBesar), "O(n) - arraycopy vs remove()");
        cetakBaris("Sorting (data acak)", "1000 elemen", "-", fmt(tSortListBesar), "O(n log n) Collections.sort");
        System.out.println(garis);

        // Catatan pengujian & kesimpulan dinamis berdasarkan hasil eksekusi aktual
        System.out.println("Catatan: Pada data uji 1000 elemen, target pencarian adalah 750 (indeks 749),");
        System.out.println("         penyisipan/penghapusan dilakukan di tengah (indeks 500), dan waktu traversal");
        System.out.println("         diukur tanpa pencetakan konsol agar mencerminkan performa memori murni.");
        System.out.println();
        System.out.println("KESIMPULAN PERBANDINGAN KECEPATAN (berdasarkan hasil eksekusi aktual):");

        System.out.printf("1. Traversal (1000 elemen)    : %s lebih cepat (%.5f ms vs %.5f ms).%n",
            pemenangNama(tTravArrBesar, tTravListBesar), tTravArrBesar, tTravListBesar);
        System.out.printf("2. Linear Search (1000 elemen): %s lebih cepat (%.5f ms vs %.5f ms).%n",
            pemenangNama(tLinArrBesar, tLinListBesar), tLinArrBesar, tLinListBesar);
        System.out.printf("3. Binary Search vs Linear    : Pada Array 1000 elemen, Binary Search (%.5f ms) jauh lebih%n"
                        + "                                efisien daripada Linear Search (%.5f ms) - sekitar %.2fx lebih cepat.%n",
            tBinArrBesar, tLinArrBesar, rasio(tLinArrBesar, tBinArrBesar));
        System.out.printf("4. Insertion tengah (1000 el) : %s lebih cepat (%.5f ms vs %.5f ms).%n",
            pemenangNama(tInsArrBesar, tInsListBesar), tInsArrBesar, tInsListBesar);
        System.out.printf("5. Deletion tengah (1000 el)  : %s lebih cepat (%.5f ms vs %.5f ms).%n",
            pemenangNama(tDelArrBesar, tDelListBesar), tDelArrBesar, tDelListBesar);
        System.out.printf("6. Sorting ArrayList (1000 el): Collections.sort() menyelesaikan pengurutan dalam rata-rata %.5f ms%n"
                        + "                                sesuai kompleksitas O(n log n) pada data acak.%n",
            tSortListBesar);
        System.out.println("7. Ringkasan                  : Array primitif (int[]) unggul dalam efisiensi memori dan akses");
        System.out.println("                                karena tanpa overhead autoboxing/unboxing Integer, sedangkan");
        System.out.println("                                ArrayList lebih fleksibel dan menghapus elemen secara in-place");
        System.out.println("                                tanpa alokasi array baru setiap kali ukuran berubah.");
    }

    // -------------------------------------------------------------------------
    // Helper Pembentukan Data & Pemformatan
    // -------------------------------------------------------------------------

    private static ArrayList<Integer> buatArrayListDariArray(int[] arr) {
        ArrayList<Integer> list = new ArrayList<>(arr.length);
        for (int i = 0; i < arr.length; i++) {
            list.add(arr[i]);
        }
        return list;
    }

    private static ArrayList<Integer> buatArrayListAcak(int jumlah, int batasAtas, long seed) {
        Random random = new Random(seed);
        ArrayList<Integer> list = new ArrayList<>(jumlah);
        for (int i = 0; i < jumlah; i++) {
            list.add(random.nextInt(batasAtas));
        }
        return list;
    }

    private static double keMilidetik(long selisihNano) {
        return selisihNano / 1_000_000.0;
    }

    private static String fmt(double nilaiMs) {
        return String.format("%.5f", nilaiMs);
    }

    private static String formatHasilCari(int indeks) {
        return indeks >= 0 ? "Ditemukan di indeks " + indeks : "Tidak ditemukan";
    }

    private static void cetakBaris(String operasi, String ukuran, String waktuArr, String waktuList, String ket) {
        System.out.printf("| %-24s | %-11s | %10s | %14s | %-28s |%n",
            operasi, ukuran, waktuArr, waktuList, ket);
    }

    private static String pemenangNama(double waktuArr, double waktuList) {
        if (waktuArr < waktuList) {
            return String.format("Array (~%.2fx)", rasio(waktuList, waktuArr));
        } else if (waktuList < waktuArr) {
            return String.format("ArrayList (~%.2fx)", rasio(waktuArr, waktuList));
        }
        return "Keduanya seimbang";
    }

    private static double rasio(double lebihLambat, double lebihCepat) {
        return lebihCepat > 0 ? lebihLambat / lebihCepat : 0.0;
    }

    // -------------------------------------------------------------------------
    // Helper Warm-up & Pengukuran Waktu Rata-rata (System.nanoTime)
    // -------------------------------------------------------------------------

    private static void warmUp(int[] arrKecil, ArrayList<Integer> listKecil, int targetKecil,
                               int valKecil, int idxKecil, int[] arrBesar, int[] arrBesarUrut,
                               ArrayList<Integer> listBesar, ArrayList<Integer> listAcakBesar,
                               int targetBesar, int valBesar, int idxBesar) {
        for (int i = 0; i < WARMUP_ITERASI; i++) {
            sink += ArrayOperations.traverseOnly(arrKecil);
            sink += ArrayListOperations.traverseOnly(listKecil);
            sink += ArrayOperations.linearSearch(arrBesar, targetBesar);
            sink += ArrayOperations.binarySearch(arrBesarUrut, targetBesar);
            sink += ArrayListOperations.search(listBesar, targetBesar);
            sink += ArrayOperations.insert(arrKecil, valKecil, idxKecil).length;
            sink += ArrayOperations.delete(arrBesar, idxBesar).length;
            ArrayList<Integer> salinInsert = new ArrayList<>(listKecil);
            ArrayListOperations.add(salinInsert, valKecil, idxKecil);
            ArrayList<Integer> salinDelete = new ArrayList<>(listBesar);
            sink += ArrayListOperations.remove(salinDelete, idxBesar);
            ArrayList<Integer> salinSort = new ArrayList<>(listAcakBesar);
            ArrayListOperations.sort(salinSort);
            sink += salinSort.get(0);
        }
    }

    private static double ukurTraversalArray(int[] arr) {
        long mulai = System.nanoTime();
        for (int i = 0; i < JUMLAH_ITERASI; i++) {
            sink += ArrayOperations.traverseOnly(arr);
        }
        return keMilidetik(System.nanoTime() - mulai) / JUMLAH_ITERASI;
    }

    private static double ukurTraversalList(ArrayList<Integer> list) {
        long mulai = System.nanoTime();
        for (int i = 0; i < JUMLAH_ITERASI; i++) {
            sink += ArrayListOperations.traverseOnly(list);
        }
        return keMilidetik(System.nanoTime() - mulai) / JUMLAH_ITERASI;
    }

    private static double ukurLinearSearchArray(int[] arr, int target) {
        long mulai = System.nanoTime();
        for (int i = 0; i < JUMLAH_ITERASI; i++) {
            sink += ArrayOperations.linearSearch(arr, target);
        }
        return keMilidetik(System.nanoTime() - mulai) / JUMLAH_ITERASI;
    }

    private static double ukurSearchList(ArrayList<Integer> list, int target) {
        long mulai = System.nanoTime();
        for (int i = 0; i < JUMLAH_ITERASI; i++) {
            sink += ArrayListOperations.search(list, target);
        }
        return keMilidetik(System.nanoTime() - mulai) / JUMLAH_ITERASI;
    }

    private static double ukurBinarySearchArray(int[] sortedArr, int target) {
        long mulai = System.nanoTime();
        for (int i = 0; i < JUMLAH_ITERASI; i++) {
            sink += ArrayOperations.binarySearch(sortedArr, target);
        }
        return keMilidetik(System.nanoTime() - mulai) / JUMLAH_ITERASI;
    }

    private static double ukurInsertArray(int[] arr, int value, int index) {
        long mulai = System.nanoTime();
        for (int i = 0; i < JUMLAH_ITERASI; i++) {
            sink += ArrayOperations.insert(arr, value, index).length;
        }
        return keMilidetik(System.nanoTime() - mulai) / JUMLAH_ITERASI;
    }

    private static double ukurInsertList(ArrayList<Integer> list, int value, int index) {
        long totalNano = 0L;
        for (int i = 0; i < JUMLAH_ITERASI; i++) {
            // Salinan dibuat di luar timer agar hanya waktu penyisipan yang terukur
            ArrayList<Integer> salinan = new ArrayList<>(list);
            long mulai = System.nanoTime();
            ArrayListOperations.add(salinan, value, index);
            totalNano += (System.nanoTime() - mulai);
            sink += salinan.size();
        }
        return keMilidetik(totalNano) / JUMLAH_ITERASI;
    }

    private static double ukurDeleteArray(int[] arr, int index) {
        long mulai = System.nanoTime();
        for (int i = 0; i < JUMLAH_ITERASI; i++) {
            sink += ArrayOperations.delete(arr, index).length;
        }
        return keMilidetik(System.nanoTime() - mulai) / JUMLAH_ITERASI;
    }

    private static double ukurDeleteList(ArrayList<Integer> list, int index) {
        long totalNano = 0L;
        for (int i = 0; i < JUMLAH_ITERASI; i++) {
            // Salinan dibuat di luar timer agar hanya waktu penghapusan yang terukur
            ArrayList<Integer> salinan = new ArrayList<>(list);
            long mulai = System.nanoTime();
            int terhapus = ArrayListOperations.remove(salinan, index);
            totalNano += (System.nanoTime() - mulai);
            sink += terhapus;
        }
        return keMilidetik(totalNano) / JUMLAH_ITERASI;
    }

    private static double ukurSortList(ArrayList<Integer> listAcak) {
        long totalNano = 0L;
        for (int i = 0; i < JUMLAH_ITERASI; i++) {
            // Salinan dibuat di luar timer agar hanya waktu pengurutan yang terukur
            ArrayList<Integer> salinan = new ArrayList<>(listAcak);
            long mulai = System.nanoTime();
            ArrayListOperations.sort(salinan);
            totalNano += (System.nanoTime() - mulai);
            sink += salinan.get(0);
        }
        return keMilidetik(totalNano) / JUMLAH_ITERASI;
    }
}
