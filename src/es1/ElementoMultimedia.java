package es1;

public abstract class ElementoMultimedia {
    protected String titolo;

    public ElementoMultimedia(String titolo) {
        this.titolo = titolo;
    }

    public String getTitolo() {
        return titolo;
    }

    @Override
    public String toString() {
        return "ElementoMultimedia{" +
                "titolo='" + titolo + '\'' +
                '}';
    }
}
