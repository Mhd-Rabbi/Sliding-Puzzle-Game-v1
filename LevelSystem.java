public class LevelSystem {

    public static final int EASY = 1;
    public static final int MEDIUM = 2;
    public static final int HARD = 3;

    int level = 1;
    int mode;

    public LevelSystem(int m){
        mode = m;
    }

    public int getLevel(){
        return level;
    }

    public void nextLevel(){
        level++;
    }

    public int maxLevel(){
        if(mode==EASY) return 25;
        if(mode==MEDIUM) return 50;
        return 100;
    }

    public boolean finished(){
        return level > maxLevel();
    }

    public int getMode(){
        return mode;
    }
}