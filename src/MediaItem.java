public class MediaItem {

    String title;
    int durationSeconds;

    MediaItem(String title, int durationSeconds){
        this.title = title;
        this.durationSeconds = durationSeconds;
    }

    public String getTitle() {
        return title;
    }
}
