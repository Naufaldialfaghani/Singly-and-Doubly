package Singly;
public class SinglyLinkedList {
    Node head, tail;
    int size = 0;

    void inisialisasi() {
        head = tail = null;
    }

    boolean isEmpty() {
        return (size == 0);
    }

    int size() {
        return size;
    }

    void addFirst(Node input) {
        if (isEmpty()) {
            head = input;
            tail = input;
        } else {
            input.next = head;
            head = input;
        }
        size++;
    }

    void addLast(Node input) {
        if (isEmpty()) {
            head = input;
            tail = input;
        } else {
            tail.next = input;
            tail = input;
        } size++;
    }

    void insertAfter(Object key, Node input) {
        Node temp = head;
        do {
            if (temp.data == key) {
                input.next = temp.next;
                temp.next = input;
                size++;
                System.out.println("Insert data is succeed");
                break;
            }
            temp = temp.next;
        } while (temp != null);
    }

    void insertBefore(Object key, Node input) {
        Node temp = head;
        while (temp != null) {
            if ((temp.data == key) && (temp == head)) {
                this.addFirst(input);
                System.out.println("Insert data is succeed.");
                break;
            } else if (temp.next.data == key) {
                input.next = temp.next;
                temp.next = input;
                System.out.println("Insert data is succeed.");
                break;
            }
            temp = temp.next;
        }
    }

    void removeFirst() {
        Node temp = head;
        if (!isEmpty()) {
            if (head == tail)
                head = tail = null;
            else {
                temp = temp.next;
            }
            size--;
            System.out.println("Data is empty!");
        }
    }

    void removeLast() {
        Node temp = head;
        if (!isEmpty()) {
            if (head == tail) {
                head = tail = null;
            } else {
                while (temp.next != tail) {
                    temp = temp.next;
                }
                tail.next = null;
                tail = temp;
                temp = null;
            }
            size--;
            System.out.println("RemoveLast succeed");
        }
    }

    void remove(Object key) {
        if (!isEmpty()) {
            if (head.data.equals(key)){
                removeFirst();
                return;
            }
            Node temp = head;
            while (temp.next != null && temp.next != null) {
                if (temp.next.data == key) {
                    temp.next = temp.next.next;
                    if (temp.next == null) {
                        tail = temp;
                    }
                    size--;
                    return;
                }
                temp = temp.next;
            }
        }
    }


    void checkIndex(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index=" + index + "size=" + size);
        }
    }



    public Object remove(int index) {
        checkIndex(index);
        Object removeElement;
        if (index == 0) {
            removeElement = head.data;
            head = head.next;
        } else {
            Node q = head;
            for (int i = 0; i < index - 1; i++)
                q = q.next;
            removeElement = q.next.data;
            q.next = q.next.next;
            tail = q;
        }
        size--;
        return removeElement;
    }

    public void add(int index, Object theElement){
        if (index < 0 || index > size)
        // invalid list position
        throw new IndexOutOfBoundsException("index = + index + size = " + size);
        if (index == 0)
        // insert at front
        head = new Node (theElement, head);
        else { // find predecessor of new element
        Node p = head;
        for (int i = 0 ; i < index - 1; i++)
        p = p.next;
        // insert after p
        p.next = new Node (theElement, p.next);
        } size++;
    }

    public void printList() {
    Node temp = head;
    while (temp != null) {
        System.out.print(temp.data + " -> ");
        temp = temp.next;
    }
    System.out.println("null");
}


    // --- Metode Tambahan untuk Tugas ---

    /**
    Menambahkan node pada indeks tertentu
    Algoritma:
    1. Periksa validitas indeks
    2. Jika indeks 0, maka gunakan addFirst
    3. Jika indeks sama dengan size, maka gunakan addLast
    4. Jika di tengah, cari node sebelum indeks, sisipkan node baru, dan perbarui pointer
    */
    public void insertAt(int index, Object data) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Index=" + index + " size=" + size);
        }
        if (index == 0) {
            addFirst(new Node(data));
            return;
        }
        if (index == size) {
            addLast(new Node(data));
            return;
        }
        Node p = head;
        for (int i = 0; i < index - 1; i++) {
            p = p.next;
        }
        Node newNode = new Node(data, p.next);
        p.next = newNode;
        size++;
    }

    /**
    Menghapus node pada indeks tertentu
    Algoritma:
    1. Periksa validitas indeks
    2. Jika indeks 0, maka gunakan removeFirst
    3. Jika indeks sama dengan size-1, maka gunakan removeLast
    4. Jika di tengah, cari node sebelum indeks, lewati node yang akan dihapus, dan perbarui pointer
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
        Node p = head;
        for (int i = 0; i < index - 1; i++) {
            p = p.next;
        }
        p.next = p.next.next;
        size--;
    }

    /**
    Mengambil data dari node pada indeks tertentu
    Algoritma:
    1. Periksa validitas indeks
    2. Perulangan dari head hingga mencapai indeks
    3. Kembalikan data dari node tersebut
    */
    public Object get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index=" + index + " size=" + size);
        }
        Node currentNode = head;
        for (int i = 0; i < index; i++) {
            currentNode = currentNode.next;
        }
        return currentNode.data;
    }

    /**
    Memeriksa apakah list mengandung data tertentu.
    Algoritma:
    1. Perulangan dari head
    2. Melakukan perbandingan setiap data node dengan data yang dicari
    3. Jika cocok, kembalikan true
    4. Jika tidak ada yang cocok sampai akhir, kembalikan false
    */
    public boolean contains(Object data) {
        Node currentNode = head;
        while (currentNode != null) {
            if (currentNode.data.equals(data)) {
                return true;
            }
            currentNode = currentNode.next;
        }
        return false;
    }

    /**
    Mengembalikan indeks dari data pertama yang ditemukan.
    Algoritma:
    1. Perulangan dari head dengan melacak indeks
    2. Bandingkan setiap data node dengan data yang dicari
    3. Jika cocok, kembalikan indeks saat ini
    4. Jika perulangan selesai, kembalikan -1
    */
    public int indexOf(Object data) {
        Node currentNode = head;
        int index = 0;
        while (currentNode != null) {
            if (currentNode.data.equals(data)) {
                return index;
            }
            currentNode = currentNode.next;
            index++;
        }
        return -1;
    }

}