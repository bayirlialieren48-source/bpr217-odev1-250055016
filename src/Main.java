// BPR217 Ödev 1 | Ali Eren Bayırlı | 250055016
public class Main {
    public static void main(String[] args) {
        Misafir misafir1 = new Misafir("Ali Eren", "Bayırlı", "05551234567");
        Oda oda1 = new Oda(101, "Standart", 1500.0);
        Rezervasyon rez1 = new Rezervasyon("REZ-001", misafir1, oda1, 3);

        System.out.println("Rezervasyon Kodu: " + rez1.getRezervasyonKodu());
        System.out.println("Misafir: " + rez1.getMisafir().tamAd());
        System.out.println("Oda No: " + rez1.getOda().getOdaNumarasi() + " (" + rez1.getOda().getOdaTipi() + ")");
        System.out.println("Gece Sayısı: " + rez1.getGeceSayisi());
        System.out.println("Toplam Tutar: " + rez1.getToplamTutar());
        System.out.println("Oda Müsait mi?: " + rez1.getOda().isMusait());

        rez1.rezervasyonIptalEt();
        System.out.println("İptal Sonrası Oda Müsait mi?: " + rez1.getOda().isMusait());
    }
}
