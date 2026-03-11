public class Main {

public void main() {

    MediaPlayer player = new MediaPlayer(); //Objekt


    player.add(new Song("Comfortably Numb by", "Pink Floyd",6));
    player.add(new Song("Hello by", "Adele", 5));
    player.add(new Podcast("Lex Fridman #400 by med Lex Fridman (1:42:17)"));
    player.add(new Podcast("Chunkz Show with guest HP by Chunkz (43:55)"));
    player.add(new Audiobook("\"Dune\" af Frank Herbert (21:14:00)"));
    player.add(new Audiobook("Ronaldo by Jefferson (34:57"));

    player.printPlaylist();
    player.playAll();

    System.out.println("Total duration: " + player.getTotalDuration() + " sek");


}

}
