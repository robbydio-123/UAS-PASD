public class BinarySearchTreeBuku22 {
    NodeBuku22 root;
 
    public BinarySearchTreeBuku22() {
        this.root = null;
    }
 
    // Cek apakah tree kosong
    public boolean isEmpty() {
        return root == null;
    }
 
    // Tambah data ke BST berdasarkan kodeBuku (ascending)
    public void add(Buku22 data) {
        NodeBuku22 newNode = new NodeBuku22(data);
        if (isEmpty()) {
            root = newNode;
        } else {
            NodeBuku22 current = root;
            while (true) {
                int cmp = data.kodeBuku.compareTo(current.data.kodeBuku);
                if (cmp < 0) {
                    if (current.left == null) {
                        current.left = newNode;
                        break;
                    } else {
                        current = current.left;
                    }
                } else {
                    if (current.right == null) {
                        current.right = newNode;
                        break;
                    } else {
                        current = current.right;
                    }
                }
            }
        }
    }
 
    // Cari buku beurdasarkan kodeBuku
    public boolean find(String kodeBuku) {
        NodeBuku22 current = root;
        while (current != null) {
            int cmp = kodeBuku.compareTo(current.data.kodeBuku);
            if (cmp == 0) {
                return true;
            } else if (cmp < 0) {
                current = current.left;
            } else {
                current = current.right;
            }
        }
        return false;
    }
 
    // Traversal In-Order (Left - Root - Right) => urut ascending
    public void traverseInOrder(NodeBuku22 node) {
        if (node != null) {
            traverseInOrder(node.left);
            node.data.tampilInformasi();
            System.out.println("----------------------------");
            traverseInOrder(node.right);
        }
    }
 
    // Traversal Pre-Order (Root - Left - Right)
    public void traversePreOrder(NodeBuku22 node) {
        if (node != null) {
            node.data.tampilInformasi();
            System.out.println("----------------------------");
            traversePreOrder(node.left);
            traversePreOrder(node.right);
        }
    }
 
    // Hitung jumlah buku dalam tree
    public int hitungJumlahBuku(NodeBuku22 node) {
        if (node == null) {
            return 0;
        }
        return 1 + hitungJumlahBuku(node.left) + hitungJumlahBuku(node.right);
    }
 
    // Cari buku dengan tahun terbit paling lama (paling kecil)
    public Buku22 cariBukuTertua(NodeBuku22 node) {
        if (node == null) {
            return null;
        }
        Buku22 tertua = node.data;
        Buku22 kiriTertua = cariBukuTertua(node.left);
        Buku22 kananTertua = cariBukuTertua(node.right);
 
        if (kiriTertua != null && kiriTertua.tahunTerbit < tertua.tahunTerbit) {
            tertua = kiriTertua;
        }
        if (kananTertua != null && kananTertua.tahunTerbit < tertua.tahunTerbit) {
            tertua = kananTertua;
        }
        return tertua;
    }
}