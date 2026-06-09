public class User {
    String username;
    String password;
    int coins;
    int level;
    int xp;
    int bestTime3x3;  
    int bestTime4x4;
    int bestTime5x5;

    public User(String u, String p) {
        username = u;
        password = p;
        coins = 0;
        level = 1;
        xp = 0;
        bestTime3x3 = 0;
        bestTime4x4 = 0;
        bestTime5x5 = 0;
    }

    public User(String u, String p, int c, int lv, int xp,
                int bt3, int bt4, int bt5) {
        username = u;
        password = p;
        coins = c;
        level = lv;
        this.xp = xp;
        bestTime3x3 = bt3;
        bestTime4x4 = bt4;
        bestTime5x5 = bt5;
    }
}