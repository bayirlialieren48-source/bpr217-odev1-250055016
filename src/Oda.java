public class Oda {
    private int odaNumarasi;
    private String odaTipi;
    private double gecelikUcret;
    private boolean musait;

    public Oda(int odaNumarasi, String odaTipi, double gecelikUcret) {
        if (odaNumarasi <= 0) {
            throw new IllegalArgumentException("Oda numarası pozitif olmalı.");
        }
        if (odaTipi == null || odaTipi.isBlank()) {
            throw new IllegalArgumentException("Oda tipi boş olamaz.");
        }
        if (gecelikUcret <= 0) {
            throw new IllegalArgumentException("Gecelik ücret pozitif olmalı.");
        }
        this.odaNumarasi = odaNumarasi;
        this.odaTipi = odaTipi;
        this.gecelikUcret = gecelikUcret;
        this.musait = true;
    }

    public int getOdaNumarasi() {
        return odaNumarasi;
    }

    public String getOdaTipi() {
        return odaTipi;
    }

    public double getGecelikUcret() {
        return gecelikUcret;
    }

    public boolean isMusait() {
        return musait;
    }

    public void setGecelikUcret(double gecelikUcret) {
        if (gecelikUcret <= 0) {
            throw new IllegalArgumentException("Gecelik ücret pozitif olmalı.");
        }
        this.gecelikUcret = gecelikUcret;
    }

    public void rezerveEt() {
        if (!musait) {
            throw new IllegalStateException("Oda zaten rezerve edilmiş: " + odaNumarasi);
        }
        this.musait = false;
    }

    public void musaitYap() {
        this.musait = true;
    }
}
