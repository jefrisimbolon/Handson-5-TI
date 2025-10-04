import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

public class CollectionsPractice {
    public static void main(String[] args) {
        /*
         * PRAKTIK HANDS-ON: Collections
         *
         * Instruksi: Lengkapi semua latihan di bawah ini untuk menguasai
         * ArrayList, generics, operasi CRUD, dan iterasi collections.
         */

        // ===== PERBEDAAN ARRAY VS ARRAYLIST =====
        System.out.println("=== PERBEDAAN ARRAY VS ARRAYLIST ===");

        // Latihan 1: Demonstrasi keterbatasan array vs keunggulan ArrayList
        // - Buat array integer dengan ukuran tetap 3
        int[] arr = new int[3];

        // - Buat ArrayList<Integer> kosong
        ArrayList<Integer> arrList = new ArrayList<>();

        // - Coba tambahkan 5 elemen ke array (akan error/terbatas)
        arr[0] = 1;
        arr[1] = 2;
        arr[2] = 3;
        // arr[3] = 4; // error jika dibuka

        // - Tambahkan 5 elemen ke ArrayList (dinamis)
        arrList.add(1);
        arrList.add(2);
        arrList.add(3);
        arrList.add(4);
        arrList.add(5);

        // - Print ukuran keduanya dan jelaskan perbedaannya dalam komentar
        System.out.println("Array length: " + arr.length);
        System.out.println("ArrayList size: " + arrList.size());

        // ===== GENERICS DASAR =====
        System.out.println("\n=== GENERICS DASAR ===");

        // Latihan 2: Memahami generics dan type safety
        // - Buat ArrayList tanpa generics (raw type) dan tambahkan berbagai tipe data
        ArrayList rawList = new ArrayList();
        rawList.add("Teks");
        rawList.add(123);
        rawList.add(45.6);

        // - Buat ArrayList<String> dengan generics dan tambahkan hanya String
        ArrayList<String> stringList = new ArrayList<>();
        stringList.add("welcome");
        stringList.add("party");

        // - Buat ArrayList<Double> untuk menyimpan nilai desimal
        ArrayList<Double> doubleList = new ArrayList<>();
        doubleList.add(3.74);
        doubleList.add(2.81);

        // - Demonstrasikan type safety dengan mencoba menambahkan tipe yang salah
        // stringList.add(123); // error kalau dibuka

        // ===== OPERASI CRUD PADA ARRAYLIST =====
        System.out.println("\n=== OPERASI CRUD PADA ARRAYLIST ===");

        // Latihan 3: Create - Menambah data
        ArrayList<String> daftarMahasiswa = new ArrayList<>();

        // - Tambahkan 5 nama mahasiswa menggunakan add()
        daftarMahasiswa.add("aril");
        daftarMahasiswa.add("haikel");
        daftarMahasiswa.add("cucuk");
        daftarMahasiswa.add("Donike");
        daftarMahasiswa.add("Ekalao");

        // - Tambahkan mahasiswa di posisi tertentu menggunakan add(index, element)
        daftarMahasiswa.add(2, "Fajar");

        // - Print daftar mahasiswa
        System.out.println("Daftar mahasiswa: " + daftarMahasiswa);

        // Latihan 4: Read - Membaca data
        // - Baca mahasiswa pertama menggunakan get(0)
        System.out.println("Mahasiswa pertama: " + daftarMahasiswa.get(0));

        // - Baca mahasiswa terakhir
        System.out.println("Mahasiswa terakhir: " + daftarMahasiswa.get(daftarMahasiswa.size()-1));

        // - Cek apakah ada mahasiswa dengan nama tertentu menggunakan contains()
        System.out.println("Apakah ada Ekalao? " + daftarMahasiswa.contains("Ekalao"));

        // - Temukan index mahasiswa tertentu menggunakan indexOf()
        System.out.println("Index aril: " + daftarMahasiswa.indexOf("aril"));

        // - Print ukuran ArrayList menggunakan size()
        System.out.println("Ukuran daftar: " + daftarMahasiswa.size());

        // Latihan 5: Update - Mengubah data
        // - Ubah nama mahasiswa di index tertentu menggunakan set()
        daftarMahasiswa.set(1, "haikel");

        // - Print daftar setelah update
        System.out.println("Setelah update: " + daftarMahasiswa);

        // Latihan 6: Delete - Menghapus data
        // - Hapus mahasiswa berdasarkan index menggunakan remove(index)
        daftarMahasiswa.remove(0);

        // - Hapus mahasiswa berdasarkan nama menggunakan remove(object)
        daftarMahasiswa.remove("cucuk");

        // - Hapus semua mahasiswa menggunakan clear()
        daftarMahasiswa.clear();

        // - Cek apakah ArrayList kosong menggunakan isEmpty()
        System.out.println("Apakah daftar kosong? " + daftarMahasiswa.isEmpty());

        // ===== ITERASI ARRAYLIST =====
        System.out.println("\n=== ITERASI ARRAYLIST ===");

        // Latihan 7: Berbagai cara iterasi
        ArrayList<Integer> angka = new ArrayList<>();
        // Isi dengan angka 10, 20, 30, 40, 50
        Collections.addAll(angka, 10, 20, 30, 40, 50);

        // - Iterasi menggunakan traditional for loop
        for (int i = 0; i < angka.size(); i++) {
            System.out.println("For loop: " + angka.get(i));
        }

        // - Iterasi menggunakan enhanced for loop (for-each)
        for (int a : angka) {
            System.out.println("For-each: " + a);
        }

        // - Iterasi menggunakan while loop
        int i = 0;
        while (i < angka.size()) {
            System.out.println("While loop: " + angka.get(i));
            i++;
        }

        // - Iterasi menggunakan Iterator
        Iterator<Integer> it = angka.iterator();
        while (it.hasNext()) {
            System.out.println("Iterator: " + it.next());
        }

        // ===== ARRAYLIST DENGAN TIPE DATA KOMPLEKS =====
        System.out.println("\n=== ARRAYLIST DENGAN TIPE DATA KOMPLEKS ===");

        // Latihan 8: ArrayList of Arrays (simulasi objects)
        // - Buat ArrayList<String[]> untuk menyimpan data mahasiswa (nama, nim, jurusan)
        ArrayList<String[]> dataMahasiswa = new ArrayList<>();

        // - Tambahkan 3 data mahasiswa
        // TODO: Tambahkan data mahasiswa
        dataMahasiswa.add(new String[]{"Andi", "123", "Informatika"});
        dataMahasiswa.add(new String[]{"Budi", "124", "Sistem Informasi"});
        dataMahasiswa.add(new String[]{"Cici", "125", "Teknik Komputer"});

        // - Print semua data dengan format tabel
        // TODO: Print dalam format tabel
        System.out.println("Nama\tNIM\tJurusan");
        for (String[] mhs : dataMahasiswa) {
            System.out.println(mhs[0] + "\t" + mhs[1] + "\t" + mhs[2]);
        }

        // ===== UTILITY METHODS COLLECTIONS =====
        System.out.println("\n=== UTILITY METHODS COLLECTIONS ===");

        // Latihan 9: Eksplorasi Collections utility
        ArrayList<Integer> numbers = new ArrayList<>();
        // TODO: Isi dengan angka: 64, 34, 25, 12, 22, 11, 90
        Collections.addAll(numbers, 64, 34, 25, 12, 22, 11, 90);

        // - Gunakan Collections.sort() untuk mengurutkan
        // TODO: Sort list
        Collections.sort(numbers);
        System.out.println("Sorted: " + numbers);

        // - Gunakan Collections.reverse() untuk membalik urutan
        // TODO: Reverse list
        Collections.reverse(numbers);
        System.out.println("Reversed: " + numbers);

        // - Gunakan Collections.shuffle() untuk mengacak
        // TODO: Shuffle list
        Collections.shuffle(numbers);
        System.out.println("Shuffled: " + numbers);

        // - Gunakan Collections.max() dan Collections.min()
        // TODO: Find max dan min
        System.out.println("Max: " + Collections.max(numbers));
        System.out.println("Min: " + Collections.min(numbers));

        // - Gunakan Collections.frequency() untuk menghitung kemunculan elemen
        // TODO: Count frequency
        System.out.println("Frequency 22: " + Collections.frequency(numbers, 22));

        // ===== SEARCHING DAN SORTING =====
        System.out.println("\n=== SEARCHING DAN SORTING ===");

        // Latihan 10: Implementasi search dan sort
        ArrayList<String> buah = new ArrayList<>();
        // TODO: Isi dengan: "Apel", "Jeruk", "Mangga", "Pisang", "Anggur"
        Collections.addAll(buah, "Apel", "Jeruk", "Mangga", "Pisang", "Anggur");

        // - Sort secara alfabetis
        // TODO: Sort alphabetically
        Collections.sort(buah);
        System.out.println("Sorted buah: " + buah);

        // - Implementasikan binary search pada list yang sudah diurutkan
        // TODO: Binary search
        int idx = Collections.binarySearch(buah, "Mangga");
        System.out.println("Index Mangga (binary search): " + idx);

        // - Implementasikan linear search untuk list yang tidak diurutkan
        // TODO: Linear search
        System.out.println("Index Pisang (linear search): " + linearSearch(buah, "Pisang"));

        // ===== ARRAYLIST 2D =====
        System.out.println("\n=== ARRAYLIST 2D ===");

        // Latihan 11: ArrayList of ArrayList (2D dynamic array)
        // - Buat ArrayList<ArrayList<Integer>> untuk merepresentasikan matriks dinamis
        ArrayList<ArrayList<Integer>> matrix2D = new ArrayList<>();

        // - Buat 3 baris dengan panjang yang berbeda-beda
        // TODO: Create jagged 2D ArrayList
        for (int r = 0; r < 3; r++) {
            matrix2D.add(new ArrayList<>());
            for (int c = 0; c < r + 2; c++) {
                matrix2D.get(r).add((r+1)*(c+1));
            }
        }

        // - Isi dengan nilai dan print dalam format matriks
        // TODO: Fill dan print matrix
        printMatrix2D(matrix2D);

        // ===== SKENARIO APLIKASI NYATA =====
        System.out.println("\n=== SKENARIO APLIKASI NYATA ===");

        // Latihan 12: Sistem manajemen perpustakaan sederhana
        ArrayList<String[]> daftarBuku = new ArrayList<>();
        // Format: [judul, pengarang, tahun, status] // status: "tersedia" atau "dipinjam"

        // - Tambahkan 5 buku
        // TODO: Tambahkan data buku
        daftarBuku.add(new String[]{"Laskar Pelangi", "Andrea Hirata", "2005", "tersedia"});
        daftarBuku.add(new String[]{"Bumi Manusia", "Pramoedya", "1980", "tersedia"});
        daftarBuku.add(new String[]{"Negeri 5 Menara", "Ahmad Fuadi", "2009", "tersedia"});
        daftarBuku.add(new String[]{"Dilan", "Pidi Baiq", "2014", "tersedia"});
        daftarBuku.add(new String[]{"Pulang", "Leila Chudori", "2012", "tersedia"});

        // - Implementasikan fungsi pinjam buku (ubah status)
        // TODO: Implementasikan pinjam buku
        pinjamBuku(daftarBuku, "Dilan");

        // - Implementasikan fungsi kembalikan buku
        // TODO: Implementasikan kembalikan buku
        kembalikanBuku(daftarBuku, "Dilan");

        // - Implementasikan pencarian buku berdasarkan judul
        // TODO: Implementasikan search buku
        String[] dicari = cariBuku(daftarBuku, "Bumi Manusia");
        if (dicari != null) {
            System.out.println("Ditemukan: " + dicari[0] + " oleh " + dicari[1]);
        }

        // - Print daftar buku yang tersedia
        // TODO: Print available books
        for (String[] b : daftarBuku) {
            if (b[3].equals("tersedia")) {
                System.out.println("Buku tersedia: " + b[0]);
            }
        }

        // Latihan 13: Sistem nilai mahasiswa dinamis
        // TODO: Implementasikan sistem nilai yang bisa menambah mahasiswa dinamis
        ArrayList<Integer> nilai = new ArrayList<>();
        Collections.addAll(nilai, 80, 90, 70, 85);
        System.out.println("Rata-rata nilai: " + hitungRataRata(nilai));

        // ===== PERFORMANCE COMPARISON =====
        System.out.println("\n=== PERFORMANCE COMPARISON ===");

        // Latihan 14: Bandingkan performa Array vs ArrayList
        // TODO: Implementasikan comparison waktu akses, insert, search
        int[] arrayPerf = new int[1000000];
        ArrayList<Integer> arrayListPerf = new ArrayList<>();
        for (int j = 0; j < 1000000; j++) {
            arrayPerf[j] = j;
            arrayListPerf.add(j);
        }
        long start = System.nanoTime();
        int a = arrayPerf[500000];
        long end = System.nanoTime();
        System.out.println("Array access time: " + (end-start) + " ns");

        start = System.nanoTime();
        int b = arrayListPerf.get(500000);
        end = System.nanoTime();
        System.out.println("ArrayList access time: " + (end-start) + " ns");
    }

    // ===== HELPER METHODS =====
    // TODO: Implementasikan method-method pembantu di sini

    public static void printArrayList(ArrayList<?> list, String title) {
        // TODO: Print ArrayList dengan title
        System.out.println(title + ": " + list);
    }

    public static int linearSearch(ArrayList<String> list, String target) {
        // TODO: Implementasi linear search
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).equals(target)) {
                return i;
            }
        }
        return -1;
    }

    public static void printMatrix2D(ArrayList<ArrayList<Integer>> matrix) {
        // TODO: Print 2D ArrayList matrix
        for (ArrayList<Integer> row : matrix) {
            for (int val : row) {
                System.out.print(val + "\t");
            }
            System.out.println();
        }
    }

    public static boolean pinjamBuku(ArrayList<String[]> daftarBuku, String judul) {
        // TODO: Implementasi pinjam buku
        for (String[] b : daftarBuku) {
            if (b[0].equalsIgnoreCase(judul) && b[3].equals("tersedia")) {
                b[3] = "dipinjam";
                System.out.println(judul + " berhasil dipinjam");
                return true;
            }
        }
        return false;
    }

    public static boolean kembalikanBuku(ArrayList<String[]> daftarBuku, String judul) {
        // TODO: Implementasi kembalikan buku
        for (String[] b : daftarBuku) {
            if (b[0].equalsIgnoreCase(judul) && b[3].equals("dipinjam")) {
                b[3] = "tersedia";
                System.out.println(judul + " berhasil dikembalikan");
                return true;
            }
        }
        return false;
    }

    public static String[] cariBuku(ArrayList<String[]> daftarBuku, String judul) {
        // TODO: Implementasi cari buku
        for (String[] b : daftarBuku) {
            if (b[0].equalsIgnoreCase(judul)) {
                return b;
            }
        }
        return null;
    }

    public static double hitungRataRata(ArrayList<Integer> values) {
        // TODO: Hitung rata-rata
        if (values.isEmpty()) return 0.0;
        int sum = 0;
        for (int v : values) sum += v;
        return (double) sum / values.size();
    }
}
