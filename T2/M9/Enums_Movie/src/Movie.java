public class Movie {
    // Attributes
    private String title;
    private int year;
    private Format format;
    private Audio audio;

    // Constructor
    Movie(String title, int year, Format format, Audio audio) {
        this.title = title;
        this.year = year;
        this.format = format;
        this.audio = audio;
    }

    @Override
    public String toString() {
        return String.format("%s\t%d\t%s\t%s", this.title, this.year, this.format, this.audio);
    }
}
