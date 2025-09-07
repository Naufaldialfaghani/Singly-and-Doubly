package Doubly;

public class DoublyLinkedList {
    Node2P head, tail;
    int size = 0;

    void inisialisasi() {
        head = tail = null;
    }

    boolean isEmpty() {
        return size == 0;
    }

    int size() {
        return size;
    }

    void addFirst(Node2P input) {
        if (isEmpty()) {
            head = input;
            tail = input;
        } else {
            input.next = head;
            head.previous = input;
            head = input;
        }
        size++;
    }

    void addLast(Node2P input) {
        if (isEmpty()) {
            head = input;
            tail = input;
        } else {
            input.previous = tail;
            tail.next = input;
            tail = input;
        }
        size++;
    }

    void insertAfter(int key, Node2P input) {
        Node2P temp = head;
        do {
            if (temp.data == key) {
                input.previous = temp;
                input.next = temp.next;
                temp.next.previous = input;
                temp.next = input;
                size++;
                System.out.println("Insert data succeed");
                break;
            }
            temp = temp.next;
        } while (temp != null);
    }

    void insertBefore(int key, Node2P input) {
        Node2P temp = head;
        while (temp != null) {
            if (temp.data == key) {
                if (temp == head) {
                    this.addFirst(input);
                } else {
                    input.previous = temp.previous;
                    input.next = temp;
                    temp.previous.next = input;
                    temp.previous = input;
                    size++;
                }
                System.out.println("Insert data succeed");
                break;
            }
            temp = temp.next;
        }
    }

    void removeFirst() {
        Node2P temp = head;
        if (!isEmpty()) {
            if (head == tail)
                head = tail = null;
            else {
                head.next.previous = null;
                head = temp.next;
            }
            size--;
        } else {
            System.out.println("Data is empty!");
        }
    }

    void removeLast() {
        Node2P temp = tail;
        if (!isEmpty()) {
            if (tail == head) {
                head = tail = null;
            } else {
                tail.previous.next = null;
                tail = temp.previous;
            }
            size--;
        } else {
            System.out.println("Data is empty!");
        }
    }

    void remove(int key) {
        Node2P temp = head;
        if (!isEmpty()) {
            while (temp != null) {
                if (temp.data == key) {
                    if (temp == head) {
                        this.removeFirst();
                        size--;
                        break;
                    } else {
                        if (temp.next == null) {
                            tail = temp.previous;
                            tail.next = null;
                        } else {
                            temp.previous.next = temp.next;
                            temp.next.previous = temp.previous;
                        }
                        size--;
                        break;
                    }
                }
                temp = temp.next;
            }
        } else
            System.out.println("Data is empty!");
    }

    public void printList() {
        Node2P temp = head;
        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }

    // Tugas

    /**
     * Menambahkan node pada indeks tertentu
     * Algoritma:
     * 1. Periksa validitas indeks dahulu
     * 2. Jika indeks == 0, maka panggil addFirst
     * 3. Jika indeks sama dengan size, maka panggil addLast
     * 4. Jika di tengah, cari node sebelum indeks, masukan node baru, dan perbarui
     * pointer previous dan next
     */
    public void insertAt(int index, int data) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Index=" + index + " size=" + size);
        }
        if (index == 0) {
            addFirst(new Node2P(data));
            return;
        }
        if (index == size) {
            addLast(new Node2P(data));
            return;
        }
        Node2P temp = head;
        for (int i = 0; i < index - 1; i++) {
            temp = temp.next;
        }
        Node2P newNode = new Node2P(data, temp, temp.next);
        temp.next.previous = newNode;
        temp.next = newNode;
        size++;
    }

    /**
     * Menghapus node pada indeks tertentu.
     * Algoritma:
     * 1. Periksa validitas indeks
     * 2. Jika indeks 0, maka panggil removeFirst
     * 3. Jika indeks sama dengan size-1, maka panggil removeLast
     * 4. Jika di tengah, cari node pada indeks, perbarui pointer previous dan next
     * dari node sekitarnya
     */
    public void removeAt(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index=" + index + " size=" + size);
        }
        if (index == 0) {
            removeFirst();
            return;
        }
        if (index == size - 1) {
            removeLast();
            return;
        }
        Node2P temp = head;
        for (int i = 0; i < index; i++) {
            temp = temp.next;
        }
        temp.previous.next = temp.next;
        temp.next.previous = temp.previous;
        size--;
    }

    /**
     * Mengambil data dari node pada indeks tertentu.
     * Algoritma:
     * 1. Periksa validitas indeks
     * 2. Pengulangan dari head hingga mencapai indeks
     * 3. Kembalikan data dari node tersebut
     */
    public Object get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index=" + index + " size=" + size);
        }
        Node2P currentNode = head;
        for (int i = 0; i < index; i++) {
            currentNode = currentNode.next;
        }
        return currentNode.data;
    }

    /**
     * Memeriksa apakah list mengandung data tertentu.
     * Algoritma:
     * 1. Pengulangan dari head
     * 2. Bandingkan setiap data node dengan data yang dicari.
     * 3. Jika cocok, kembalikan true.
     * 4. Jika tidak ada yang cocok sampai akhir, kembalikan false.
     */
    public boolean contains(Object data) {
        Node2P currentNode = head;
        while (currentNode != null) {
            if (currentNode.data == (int) data) {
                return true;
            }
            currentNode = currentNode.next;
        }
        return false;
    }

    /**
     * Mengembalikan indeks dari data pertama yang ditemukan.
     * Algoritma:
     * 1. Pengulangan dari head dengan melacak indeks
     * 2. Bandingkan setiap data node dengan data yang dicari
     * 3. Jika cocok, kembalikan indeks saat ini
     * 4. Jika perulangan selesai, kembalikan -1
     */
    public int indexOf(Object data) {
        Node2P currentNode = head;
        int index = 0;
        while (currentNode != null) {
            if (currentNode.data == (int) data) {
                return index;
            }
            currentNode = currentNode.next;
            index++;
        }
        return -1;
    }
}
