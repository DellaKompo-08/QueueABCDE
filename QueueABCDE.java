public class QueueABCDE {
private char[] queue = new char[5];
    private int belakang = 0;

    // Menambahkan huruf ke antrean
    public void insert(char huruf) {
        if (belakang == queue.length) {
            System.out.println("Queue penuh");
            return;
        }

        queue[belakang] = huruf;
        belakang++;
        System.out.println("Insert: " + huruf);
    }

    // Menghapus huruf paling depan
    public void remove() {
        if (belakang == 0) {
            System.out.println("Queue kosong");
            return;
        }

        char keluar = queue[0];

        for (int i = 0; i < belakang - 1; i++) {
            queue[i] = queue[i + 1];
        }

        belakang--;
        System.out.println("Remove: " + keluar);
    }

    // Menampilkan isi antrean
    public void tampilkan() {
        System.out.print("Isi queue sekarang: ");

        for (int i = 0; i < belakang; i++) {
            System.out.print(queue[i] + " ");
        }

        System.out.println();
    }
}



