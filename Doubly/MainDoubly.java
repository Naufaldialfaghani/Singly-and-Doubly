package Doubly;

public class MainDoubly {

    public static void main(String[] args) {

        System.out.println("DEMO DOUBLY LINKED LIST");
        DoublyLinkedList list = new DoublyLinkedList();

        // Kondisi awal
        System.out.println("\n-> KONDISI AWAL:");
        list.printList();
        System.out.println("Ukuran list: " + list.size());

        // Menambahkan data awal
        System.out.println("\n-> MENAMBAH 3 DATA AWAL (10, 20, 30)");
        list.addLast(new Node2P(10));
        list.addLast(new Node2P(20));
        list.addLast(new Node2P(30));
        list.printList();
        System.out.println("Ukuran list: " + list.size());

        // Operasi Sesuai Tugas
        System.out.println("\n-> OPERASI SESUAI TUGAS:");

        // insertAt
        System.out.println("\nMenambah '15' di indeks ke-1 (setelah 10):");
        list.insertAt(1, 15);
        list.printList();
        System.out.println("Ukuran list: " + list.size());

        // get
        System.out.println("\nMengambil data dari indeks ke-2:");
        System.out.println("Data pada indeks 2 adalah: " + list.get(2));

        // contains
        System.out.println("\nMengecek apakah ada data '20' dan '50':");
        System.out.println("Apakah list mengandung '20'? " + list.contains(20));
        System.out.println("Apakah list mengandung '50'? " + list.contains(50));

        // indexOf
        System.out.println("\nMencari indeks dari data '30':");
        System.out.println("Indeks dari data '30' adalah: " + list.indexOf(30));

        // removeAt
        System.out.println("\nMenghapus data di indeks ke-1:");
        list.removeAt(1);
        list.printList();
        System.out.println("Ukuran list: " + list.size());
    }
}