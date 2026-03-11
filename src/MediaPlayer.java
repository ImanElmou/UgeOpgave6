import java.util.ArrayList;

public class MediaPlayer {
    private ArrayList<Playable> playlist= new ArrayList<>();


    public void add(Playable item){
        playlist.add(item);

    }

    public void playAll(){
        for (Playable p : playlist){
            p.play();
        }

    }

    int getTotalDuration(){
      int total = 0;

      for (Playable p : playlist){
          total += p.getDurationSeconds();
      }
      return total;
    }

    public void printPlaylist(){
        for (Playable p : playlist){
            System.out.println(p.getTitle() + "-" + p.getDurationSeconds() + " sec");
        }

    }



}
