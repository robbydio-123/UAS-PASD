public class BukuMain22 {
    public static void main(String[] args) {
 
        BinarySearchTreeBuku22 bst = new BinarySearchTreeBuku22();
 
        // Masukkan data awal
        bst.add(new Buku22("BK105", "Struktur Data", "Andi", 2020));
        bst.add(new Buku22("BK102", "Algoritma Dasar", "Budi", 2019));
        bst.add(new Buku22("BK108", "Basis Data", "Citra", 2021));
        bst.add(new Buku22("BK101", "Pemrograman Java", "Dewi", 2018));
        bst.add(new Buku22("BK104", "Sistem Operasi", "Eka", 2022));
        bst.add(new Buku22("BK107", "Jaringan Komputer", "Fajar", 2017));
 
        // 1. Tampilkan in-order traversal
        System.out.println("============================================");
        System.out.println("         DATA BUKU IN-ORDER TRAVERSAL       ");
        System.out.println("============================================");
        bst.traverseInOrder(bst.root);
 
        // 2. Tampilkan pre-order traversal
        System.out.println("============================================");
        System.out.println("        DATA BUKU PRE-ORDER TRAVERSAL       ");
        System.out.println("============================================");
        bst.traversePreOrder(bst.root);
 
        // 3. Pencarian BK104 (ada)
        System.out.println("============================================");
        System.out.println("              PENCARIAN BUKU                ");
        System.out.println("============================================");
        boolean hasil1 = bst.find("BK104");
        System.out.println("Pencarian BK104: " + (hasil1 ? "ditemukan" : "tidak ditemukan"));
 
        // 4. Pencarian BK110 (tidak ada)
        boolean hasil2 = bst.find("BK110");
        System.out.println("Pencarian BK110: " + (hasil2 ? "ditemukan" : "tidak ditemukan"));
 
        // 5. Jumlah buku
        System.out.println("============================================");
        System.out.println("            JUMLAH BUKU DALAM TREE          ");
        System.out.println("============================================");
        int jumlah = bst.hitungJumlahBuku(bst.root);
        System.out.println("Jumlah buku: " + jumlah);
 
        // 6. Buku tertua
        System.out.println("============================================");
        System.out.println("        BUKU DENGAN TAHUN TERBIT TERTUA     ");
        System.out.println("============================================");
        Buku22 tertua = bst.cariBukuTertua(bst.root);
        if (tertua != null) {
            tertua.tampilInformasi();
        }
        System.out.println("============================================");
    }
}
 