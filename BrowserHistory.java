import java.util.Stack;

public class BrowserHistory {

    // Stack untuk menyimpan riwayat halaman
    private Stack<String> riwayat;
    // Stack untuk menyimpan halaman yang bisa maju
    private Stack<String> maju;

    // Constructor
    public BrowserHistory() {
        riwayat = new Stack<>();
        maju = new Stack<>();
    }

    // Method untuk membuka halaman baru
    public void kunjungi(String url) {
        riwayat.push(url);
        maju.clear(); // jika buka halaman baru, riwayat maju dihapus
        System.out.println("Membuka halaman: " + url);
    }

    // Method untuk kembali ke halaman sebelumnya
    public String kembali() {
        if (riwayat.size() > 1) {
            String halamanSekarang = riwayat.pop();
            maju.push(halamanSekarang);
            System.out.println("Kembali ke halaman: " + riwayat.peek());
            return riwayat.peek();
        } else {
            System.out.println("Tidak bisa kembali lagi.");
            return null;
        }
    }

    // Method untuk maju ke halaman berikutnya
    public String lanjut() {
        if (!maju.isEmpty()) {
            String halamanBerikut = maju.pop();
            riwayat.push(halamanBerikut);
            System.out.println("Maju ke halaman: " + halamanBerikut);
            return halamanBerikut;
        } else {
            System.out.println("Tidak ada halaman untuk dilanjutkan.");
            return null;
        }
    }

    // Method main untuk mencoba program
    public static void main(String[] args) {
        BrowserHistory browser = new BrowserHistory();

        browser.kunjungi("google.com");
        browser.kunjungi("youtube.com");
        browser.kunjungi("github.com");

        browser.kembali();   // kembali ke youtube.com
        browser.kembali();   // kembali ke google.com

        browser.lanjut();    // maju ke youtube.com

        browser.kunjungi("stackoverflow.com"); // buka halaman baru

        browser.lanjut();    // tidak ada halaman maju
    }
}
