import java.util.Scanner;

class Node {
    String berita;
    Node next;
    Node prev;

    Node(String berita) {
        this.berita = berita;
    }
}

public class NewsCDLL {

    static Node head = null;
    static int count = 0;
    static volatile boolean running = false;

    // ================= INSERT =================
    static void insert(String berita) {
        Node newNode = new Node(berita);

        if (head == null) {
            head = newNode;
            head.next = head;
            head.prev = head;
        } else {
            Node tail = head.prev;

            tail.next = newNode;
            newNode.prev = tail;
            newNode.next = head;
            head.prev = newNode;
        }
        count++;
        System.out.println("✔ Berita berhasil ditambahkan!");
    }

    // ================= DELETE =================
    static void delete(int posisi) {

        if (head == null || posisi < 1 || posisi > count) {
            System.out.println("✖ Posisi tidak valid!");
            return;
        }

        if (count == 1) {
            head = null;
        } else {
            Node current = head;

            for (int i = 1; i < posisi; i++) {
                current = current.next;
            }

            current.prev.next = current.next;
            current.next.prev = current.prev;

            if (current == head) {
                head = current.next;
            }
        }

        count--;
        System.out.println("✔ Berita berhasil dihapus!");
    }

    // ================= FORWARD CONTINUOUS =================
    static void tampilForward() {

        if (head == null) {
            System.out.println("⚠ Tidak ada berita.");
            return;
        }

        running = true;

        Thread ticker = new Thread(() -> {
            Node current = head;
            int nomor = 1;

            System.out.println("\n===== NEWS TICKER FORWARD =====");
            System.out.println("Tekan ENTER untuk berhenti...\n");

            while (running) {
                System.out.println(nomor + ". " + current.berita);

                try {
                    Thread.sleep(2000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }

                current = current.next;
                nomor++;

                if (nomor > count) {
                    nomor = 1;
                }
            }

            System.out.println("\nTicker dihentikan.\n");
        });

        ticker.start();

        Scanner sc = new Scanner(System.in);
        sc.nextLine();
        running = false;
    }

    // ================= BACKWARD CONTINUOUS =================
    static void tampilBackward() {

        if (head == null) {
            System.out.println("⚠ Tidak ada berita.");
            return;
        }

        running = true;

        Thread ticker = new Thread(() -> {
            Node current = head.prev;
            int nomor = count;

            System.out.println("\n===== NEWS TICKER BACKWARD =====");
            System.out.println("Tekan ENTER untuk berhenti...\n");

            while (running) {
                System.out.println(nomor + ". " + current.berita);

                try {
                    Thread.sleep(2000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }

                current = current.prev;
                nomor--;

                if (nomor < 1) {
                    nomor = count;
                }
            }

            System.out.println("\nTicker dihentikan.\n");
        });

        ticker.start();

        Scanner sc = new Scanner(System.in);
        sc.nextLine();
        running = false;
    }

    // ================= TAMPIL TERTENTU =================
    static void tampilTertentu(int posisi) {

        if (head == null || posisi < 1 || posisi > count) {
            System.out.println("✖ Posisi tidak valid!");
            return;
        }

        Node current = head;

        for (int i = 1; i < posisi; i++) {
            current = current.next;
        }

        System.out.println("\n===== DETAIL BERITA =====");
        System.out.println("Berita ke-" + posisi);
        System.out.println("--------------------------");
        System.out.println(current.berita);
        System.out.println("==========================\n");
    }

    // ================= MENU =================
    static void tampilMenu() {
        System.out.println("---------------------------------");
        System.out.println("Jumlah Berita : " + count);
        System.out.println("---------------------------------");
        System.out.println("1. Tambah Berita");
        System.out.println("2. Hapus Berita");
        System.out.println("3. Tampilkan Forward");
        System.out.println("4. Tampilkan Backward");
        System.out.println("5. Tampilkan Berita Tertentu");
        System.out.println("6. Exit");
        System.out.println("=================================");
        System.out.print("Pilih menu: ");
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int pilihan;

        do {
            tampilMenu();
            pilihan = sc.nextInt();
            sc.nextLine();

            switch (pilihan) {

                case 1:
                    System.out.print("Masukkan teks berita: ");
                    String berita = sc.nextLine();
                    insert(berita);
                    break;

                case 2:
                    System.out.print("Masukkan nomor urut yang dihapus: ");
                    int pos = sc.nextInt();
                    delete(pos);
                    break;

                case 3:
                    tampilForward();
                    break;

                case 4:
                    tampilBackward();
                    break;

                case 5:
                    System.out.print("Masukkan nomor urut berita: ");
                    int p = sc.nextInt();
                    tampilTertentu(p);
                    break;

                case 6:
                    System.out.println("Program selesai.");
                    break;

                default:
                    System.out.println("✖ Pilihan tidak valid.");
            }

        } while (pilihan != 6);
    }
}