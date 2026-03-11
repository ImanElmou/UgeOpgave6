public abstract class Playable {

    protected int durationSeconds;
    public String title;


    abstract void play();

    abstract String getTitle();

    abstract int getDurationSeconds();

}

