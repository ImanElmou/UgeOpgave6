public class Podcast implements Playable {
    //nedarver fra MediaItem, implementerer Playable

String host;


Podcast(String host){
    this.title= title;
    this.durationSeconds= durationSeconds;
    this.host = host;
}

public void play(){
    System.out.println("Afspiller podcast: " + title);
//""\"Lex Fridman #400\" med Lex Fridman (1:42:17)"
}

}
