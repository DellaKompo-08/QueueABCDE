public class Main {
    public static void main(String[] args) {
        // Membuat objek dari class QueueABCDE
        QueueABCDE antreanSaya = new QueueABCDE();

        antreanSaya.insert('A');
        antreanSaya.insert('B');
        antreanSaya.insert('C');
        antreanSaya.insert('D');
        antreanSaya.insert('E');

        antreanSaya.tampilkan();

        antreanSaya.remove();
        antreanSaya.tampilkan();
    }
}
