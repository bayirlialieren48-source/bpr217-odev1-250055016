public class Rezervasyon {
    private String rezervasyonKodu;
    private Misafir misafir;
    private Oda oda;
    private int geceSayisi;
    private double toplamTutar;

    public Rezervasyon(String rezervasyonKodu, Misafir misafir, Oda oda, int geceSayisi) {
        if (rezervasyonKodu == null || rezervasyonKodu.isBlank()) {
            throw new IllegalArgumentException("Rezervasyon kodu boş olamaz.");
        }
        if (misafir == null) {
            throw new IllegalArgumentException("Misafir boş olamaz.");
        }
        if (oda == null) {
            throw new IllegalArgumentException("Oda boş olamaz.");
        }
        if (geceSayisi <= 0) {
            throw new IllegalArgumentException("Gece sayısı pozitif olmalı.");
        }
        oda.rezerveEt();
        this.rezervasyonKodu = rezervasyonKodu;
        this.misafir = misafir;
        this.oda = oda;
        this.geceSayisi = geceSayisi;
        this.toplamTutar = hesaplaToplamTutar();
    }

    public double hesaplaToplamTutar() {
        return oda.getGecelikUcret() * geceSayisi;
    }

    public void rezervasyonIptalEt() {
        oda.musaitYap();
    }

    public String getRezervasyonKodu() {
        return rezervasyonKodu;
    }

    public Misafir getMisafir() {
        return misafir;
    }

    public Oda getOda() {
        return oda;
    }

    public int getGeceSayisi() {
        return geceSayisi;
    }

    public double getToplamTutar() {
        return toplamTutar;
    }
}
