import es1.Immagine;
import es1.RegistrazioneAudio;
import es1.Video;

public class Main {
    static void main(String[] args) {
        RegistrazioneAudio audio = new RegistrazioneAudio("BlueLagoon", 3, 0);
        Video video = new Video("Bleach", 5, 2, 1);
        Immagine img = new Immagine("Ichigo", 5);

        audio.play();
        video.play();
        img.show();
    }
}