package projectmandiri;

public class memorymanagement {
    public static void demoCallingSequence(menuroti roti) {
        System.out.println("Starting demoCallingSequence");
        System.out.println("demoCallingSequence calling prosesPesanan");
        prosesPesanan(roti);
        System.out.println("demoCallingSequence calling infoStatic");
        infoStatic();
        System.out.println("Leaving demoCallingSequence");
    }
 
    public static void prosesPesanan(menuroti roti) {
        System.out.println("Starting prosesPesanan");
        System.out.println("prosesPesanan calling hitungTotalSederhana");
        int total = hitungTotalSederhana(roti.getHarga(), 12);
        System.out.println("Total 12 " + roti.getNama() + " = Rp " + total);
        System.out.println("Leaving prosesPesanan");
    }
 
    public static void infoStatic() {
        System.out.println("Starting infoStatic");
        System.out.println("Jumlah objek menuroti di heap : " + menuroti.getJumlahMenu());
        System.out.println("Leaving infoStatic");
    }
 
    public static int hitungTotalSederhana(int harga, int jumlah) {
        int temp;
        temp = harga * jumlah;
        return temp;
    }
 
    public static void demoSimpleVariables() {
        int x = 5000;
        int y;
        y = hitungTotalSederhana(x, 3);
        System.out.println("Harga " + x + " x 3 = " + y);
    }
 
    public static void tampilkanSemua(menuroti r1, menuroti r2, menuroti r3) {
        System.out.println(r1.getNama() + " - Rp " + r1.getHarga());
        System.out.println(r2.getNama() + " - Rp " + r2.getHarga());
        System.out.println(r3.getNama() + " - Rp " + r3.getHarga());
    }
 
    public static void demoReferenceVariables() {
        menuroti a, b, c;
        a = new menuroti("Roti Tawar", 6000);
        b = new menuroti("Roti Manis", 4500);
        c = a;
        tampilkanSemua(a, b, c);
 
        c.setHarga(7000);
        System.out.println("Harga a setelah c diubah : Rp " + a.getHarga());
 
        a = null;
        b = null;
        c = null;
        System.gc();
    }
 
    public static void jalankanDemo(menuroti roti1, menuroti roti2, menuroti roti3) {
        System.out.println();
        System.out.println("===== A. Typical Calling Sequence =====");
        demoCallingSequence(roti1);
 
        System.out.println();
        System.out.println("===== B. Call Frames - Simple Variables =====");
        demoSimpleVariables();
 
        System.out.println();
        System.out.println("===== C. Call Frames - Reference Variables =====");
        tampilkanSemua(roti1, roti2, roti3);
        demoReferenceVariables();
    }
    
}
