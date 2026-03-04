import threading
import time

# ================= NODE =================
class Node:
    def __init__(self, berita):
        self.berita = berita
        self.next = None
        self.prev = None


# ================= NEWS CDLL =================
class NewsCDLL:
    def __init__(self):
        self.head = None
        self.count = 0
        self.running = False

    # ========== INSERT ==========
    def insert(self, berita):
        new_node = Node(berita)

        if self.head is None:
            self.head = new_node
            new_node.next = new_node
            new_node.prev = new_node
        else:
            tail = self.head.prev

            tail.next = new_node
            new_node.prev = tail
            new_node.next = self.head
            self.head.prev = new_node

        self.count += 1
        print("✔ Berita berhasil ditambahkan!")

    # ========== DELETE ==========
    def delete(self, posisi):
        if self.head is None or posisi < 1 or posisi > self.count:
            print("✖ Posisi tidak valid!")
            return

        if self.count == 1:
            self.head = None
        else:
            current = self.head
            for _ in range(posisi - 1):
                current = current.next

            current.prev.next = current.next
            current.next.prev = current.prev

            if current == self.head:
                self.head = current.next

        self.count -= 1
        print("✔ Berita berhasil dihapus!")

    # ========== FORWARD LOOP ==========
    def tampil_forward(self):
        if self.head is None:
            print("⚠ Tidak ada berita.")
            return

        self.running = True

        def ticker():
            current = self.head
            nomor = 1

            print("\n===== NEWS TICKER FORWARD =====")
            print("Tekan ENTER untuk berhenti...\n")

            while self.running:
                print(f"{nomor}. {current.berita}")
                time.sleep(2)

                current = current.next
                nomor += 1
                if nomor > self.count:
                    nomor = 1

            print("\nTicker dihentikan.\n")

        thread = threading.Thread(target=ticker)
        thread.start()

        input()
        self.running = False
        thread.join()

    # ========== BACKWARD LOOP ==========
    def tampil_backward(self):
        if self.head is None:
            print("⚠ Tidak ada berita.")
            return

        self.running = True

        def ticker():
            current = self.head.prev
            nomor = self.count

            print("\n===== NEWS TICKER BACKWARD =====")
            print("Tekan ENTER untuk berhenti...\n")

            while self.running:
                print(f"{nomor}. {current.berita}")
                time.sleep(2)

                current = current.prev
                nomor -= 1
                if nomor < 1:
                    nomor = self.count

            print("\nTicker dihentikan.\n")

        thread = threading.Thread(target=ticker)
        thread.start()

        input()
        self.running = False
        thread.join()

    # ========== TAMPIL TERTENTU ==========
    def tampil_tertentu(self, posisi):
        if self.head is None or posisi < 1 or posisi > self.count:
            print("✖ Posisi tidak valid!")
            return

        current = self.head
        for _ in range(posisi - 1):
            current = current.next

        print("\n===== DETAIL BERITA =====")
        print(f"Berita ke-{posisi}")
        print("--------------------------")
        print(current.berita)
        print("==========================\n")

    # ========== MENU ==========
    def menu(self):
        while True:
            print("---------------------------------")
            print(f"Jumlah Berita : {self.count}")
            print("---------------------------------")
            print("1. Tambah Berita")
            print("2. Hapus Berita")
            print("3. Tampilkan Forward")
            print("4. Tampilkan Backward")
            print("5. Tampilkan Berita Tertentu")
            print("6. Exit")
            print("=================================")

            pilihan = input("Pilih menu: ")

            if pilihan == "1":
                berita = input("Masukkan teks berita: ")
                self.insert(berita)

            elif pilihan == "2":
                try:
                    pos = int(input("Masukkan nomor urut yang dihapus: "))
                    self.delete(pos)
                except:
                    print("Input harus angka!")

            elif pilihan == "3":
                self.tampil_forward()

            elif pilihan == "4":
                self.tampil_backward()

            elif pilihan == "5":
                try:
                    pos = int(input("Masukkan nomor urut berita: "))
                    self.tampil_tertentu(pos)
                except:
                    print("Input harus angka!")

            elif pilihan == "6":
                print("Program selesai.")
                break

            else:
                print("✖ Pilihan tidak valid!")


# ================= MAIN =================
if __name__ == "__main__":
    app = NewsCDLL()
    app.menu()