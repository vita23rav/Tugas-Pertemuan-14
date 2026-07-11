public class SistemTiket {

    private int tiketTersedia = 10;

    // Method synchronized digunakan agar hanya satu thread yang bisa
    // mengakses proses pembelian tiket dalam satu waktu sehingga
    // tidak terjadi perebutan data (Race Condition).
    public synchronized void beliTiket(int jumlah, String namaBot) {

        System.out.println(namaBot + " mencoba membeli " + jumlah + " tiket.");

        if (tiketTersedia >= jumlah) {

            try {
                Thread.sleep(100); // simulasi loading server
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            tiketTersedia -= jumlah;

            System.out.println(namaBot + " BERHASIL membeli "
                    + jumlah + " tiket.");

            System.out.println("Sisa tiket = " + tiketTersedia);

        } else {

            System.out.println(namaBot
                    + " GAGAL membeli tiket. Tiket tidak mencukupi.");

        }
    }
}