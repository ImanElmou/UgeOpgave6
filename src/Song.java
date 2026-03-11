public class Song implements Playable{
    //Nedarvning fra MediaItem implements Playable

    String artist;

    Song(String title, String artist, int durationSeconds){
        this.title= title;
        this.artist= artist;
        this.durationSeconds = durationSeconds;
    }

    public void play(){
        System.out.println("Afspiller sang: " + title);
                //"\"Comfortably Numb\" af Pink Floyd (6:22)"
    }

    @Override
    String getTitle() {
        return title;
    }

    @Override
    int getDurationSeconds() {
        return durationSeconds;
    }

}
