package Singly;

public class MainSingly {

    public static void main(String[] args) {

        System.out.println("SINGLY LINKED LIST");
        SinglyLinkedList list = new SinglyLinkedList();

        // Kondisi awal
        System.out.println("\n-> KONDISI AWAL:");
        list.printList();
        System.out.println("Ukuran list: " + list.size());

        // Menambahkan data awal
        System.out.println("\n-> MENAMBAH 3 DATA AWAL (100, 200, 300)");
        list.addLast(new Node(100));
        list.addLast(new Node(200));
        list.addLast(new Node(300));
        list.printList();
        System.out.println("Ukuran list: " + list.size());

        // Operasi Sesuai Tugas
        System.out.println("\n-> OPERASI SESUAI TUGAS:");
        
        // insertAt
        System.out.println("\n* Menambah '150' di indeks ke-1 (setelah 100):");
        list.insertAt(1, 150);
        list.printList();
        System.out.println("Ukuran list: " + list.size());

        // get
        System.out.println("\n* Mengambil data dari indeks ke-2:");
        System.out.println("Data pada indeks 2 adalah: " + list.get(2));
        
        // contains
        System.out.println("\n* Mengecek apakah ada data '200' dan '500':");
        System.out.println("Apakah list mengandung '200'? " + list.contains(200));
        System.out.println("Apakah list mengandung '500'? " + list.contains(500));

        // indexOf
        System.out.println("\n* Mencari indeks dari data '300':");
        System.out.println("Indeks dari data '300' adalah: " + list.indexOf(300));
        
        // removeAt
        System.out.println("\n* Menghapus data di indeks ke-1:");
        list.removeAt(1);
        list.printList();
        System.out.println("Ukuran list: " + list.size());
    }
}