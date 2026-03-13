package es1;

public class RegistrazioneAudio extends ElementoMultimedia implements Riproducibile {
    private int durata;
    private int volume;

    public RegistrazioneAudio(String titolo, int durata, int volume) {
        super(titolo);
        this.durata = durata;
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


    @Override
    public void play() {

        for (int i = 0; i < durata; i++) {
            System.out.println(titolo);

            for (int v = 0; v < volume; v++) {
                System.out.print("!");
            }
        }
        System.out.println();
    }

    @Override
    public String toString() {
        return "RegistrazioneAudio{" +
                "durata=" + durata +
                ", volume=" + volume +
                '}';
    }
}
