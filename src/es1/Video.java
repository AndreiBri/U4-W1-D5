package es1;

public class Video extends ElementoMultimedia implements Riproducibile {

    private int durata;
    private int volume;
    private int luminosita;

    public Video(String titolo, int durata, int volume, int luminosita) {
        super(titolo);
        this.durata = durata;
        this.luminosita = luminosita;
        this.volume = volume;
    }

    public void alzaVolume() {
        volume++;
    }

    public void abbassaVolume() {
        if (volume > 0) {
            volume--;
        }
    }

    public void alzaLuminosita() {
        luminosita++;
    }

    public void abbassaLuminosita() {
        if (luminosita > 0) {
            luminosita--;
        }
    }

    @Override
    public void play() {
        for (int i = 0; i < durata; i++) {
            System.out.print(titolo);

            for (int v = 0; v < volume; v++) {
                System.out.print("!");
            }

            for (int l = 0; l < luminosita; l++) {
                System.out.print("*");
            }

            System.out.println();
        }
    }

    @Override
    public String toString() {
        return "Video{" +
                "durata=" + durata +
                ", volume=" + volume +
                ", luminosita=" + luminosita +
                '}';
    }
}
