package Sub;
public class Waktu {
    int detik;
    int menit;
    int jam;

    public Waktu(int jam, int menit, int detik) {
        this.jam = jam;
        this.menit = menit;
        this.detik = detik;
    }

    public static void main(String[] args) {
        
        Waktu mulai = new Waktu(8, 12, 15);
        Waktu selesai = new Waktu(12, 34, 55);
        Waktu selisih;

        selisih = perbedaan(mulai, selesai);
        System.out.printf("selisih waktu adalah %d jam %d menit %d detik\n", mulai.jam, mulai.menit, mulai.detik);
        System.out.printf("selisih waktu adalah %d jam %d menit %d detik\n", selesai.jam, selesai.menit, selesai.detik);
        System.out.printf("selisih waktu adalah %d jam %d menit %d detik\n", selisih.jam, selisih.menit, selisih.detik);
    }
    public static Waktu perbedaan (Waktu mulai, Waktu selesai)
    {
        Waktu selisih = new Waktu(0, 0, 0);
        if (mulai.detik > selesai.detik) {
            --selesai.menit;
            selesai.detik += 60;
        }
        selisih.detik = selesai.detik - mulai.detik;
        if (mulai.menit > selesai.menit) {
            --selesai.jam;
            selesai.menit += 60;
        }
        selisih.menit = selesai.menit - mulai.menit;
        selisih.jam = selesai.jam - mulai.jam;
        return (selisih);
    }
}