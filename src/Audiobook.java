public class Audiobook implements Playable {
//nedarver fra MediaItem, implementerer Playable

    String author;

    Audiobook(String author){
        this.title = title;
        this.author = author;
        this.durationSeconds = durationSeconds;
    }

    public void play(){
        System.out.println("Afspiller lydbog: " + title);
                //Dune af Frank Herbert (21:14:00)"
    }

}
