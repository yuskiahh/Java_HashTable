import java.util.Scanner;

// Nama : Yuskiah Azizah Pangestu
// NIM : 250401010364
// Kelas : IF207


class Node {
    String key;
    int value;
    Node next;

    Node(String key, int value) {
        this.key = key;
        this.value = value;
        this.next = null;
    }
}

// Deklarasi Function Per Menu
class HashTableFunc {
    private Node[] table = new Node[10]; // ukuran awal array = 10

    private int hash(String key) {
        int jumlah = 0;
        for (int i = 0; i < key.length(); i++) {
            jumlah += key.charAt(i);
        }
        return jumlah % table.length;
    }

    // 1. insert
    public void insert(String key, int value) {
        int index = hash(key);
        Node newNode = new Node(key, value);

        if (table[index] == null) {
            table[index] = newNode; // bucket masih kosong
        } else { // jika sudah ada isi
            Node current = table[index];
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
        }
    }

    // 2. search
    public void search(String key) {
        int index = hash(key);
        Node current = table[index];

        while (current != null) {
            if (current.key.equals(key)) {
                System.out.println("Key " + key + " adalah " + current.value);
                return;
            }
            current = current.next;
        }
        System.out.println("Key " + key + " tidak ditemukan ");
    }

    // remove(key)
    public void remove(String key) {
        int index = hash(key);
        Node current = table[index];
        Node sebelumnya = null;

        while (current != null) {
            if (current.key.equals(key)) {
                if (sebelumnya == null) {
                    table[index] = current.next; // hapus node pertama
                } else {
                    sebelumnya.next = current.next; // lewati node yang dihapus
                }
                System.out.println("Berhasil hapus key: " + key);
                return;
            }
            sebelumnya = current;
            current = current.next;
        }
        System.out.println("Gagal hapus, " + key + " tidak ditemukan: ");
    }

    // display()
    public void display() {
        for (int i = 0; i < table.length; i++) {
            System.out.print("Indeks ke-" + i + ": ");
            Node current = table[i];
            while (current != null) {
                System.out.print("(" + current.key + " -> " + current.value + ") ");
                current = current.next;
            }
            System.out.println();
        }
    }
}

// MAIN PROGRAM
public class HashTable {
    public static void main(String[] args) {
        HashTableFunc hashTable = new HashTableFunc();
        Scanner scanner = new Scanner(System.in);
        int pilihan = -1;
 
        while (pilihan != 0) {
            System.out.println("\n===== MENU HASH TABLE =====");
            System.out.println("1. Insert (key, value)");
            System.out.println("2. Search (key)");
            System.out.println("3. Remove (key)");
            System.out.println("4. Display seluruh isi Hash Table");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = scanner.nextInt();
 
            if (pilihan == 1) {
                System.out.print("Masukkan key: ");
                String keyInsert = scanner.next();
                System.out.print("Masukkan value: ");
                int valueInsert = scanner.nextInt();
                hashTable.insert(keyInsert, valueInsert);
            } else if (pilihan == 2) {
                System.out.print("Masukkan key yang dicari: ");
                hashTable.search(scanner.next());
            } else if (pilihan == 3) {
                System.out.print("Masukkan key yang ingin dihapus: ");
                hashTable.remove(scanner.next());
            } else if (pilihan == 4) {
                hashTable.display();
            } else if (pilihan == 0) {
                System.out.println("Program selesai.");
            } else {
                System.out.println("Pilihan tidak valid.");
            }
        }

        scanner.close();
    }
}