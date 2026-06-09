import java.io.*;

public class SaveManager {

    public static void save(User u) {
        try {
            BufferedReader br = new BufferedReader(new FileReader("Database.txt"));
            StringBuilder sb = new StringBuilder();
            String line;

            while ((line = br.readLine()) != null) {
                String[] d = line.split(",");
                if (d[0].equals(u.username)) {
                    sb.append(u.username + "," + u.password + ","
                        + u.coins + "," + u.level + "," + u.xp + ","
                        + u.bestTime3x3 + "," + u.bestTime4x4 + ","
                        + u.bestTime5x5 + "\n");
                } else {
                    sb.append(line + "\n");
                }
            }
            br.close();

            FileWriter fw = new FileWriter("Database.txt");
            fw.write(sb.toString());
            fw.close();

        } catch (Exception e) {}
    }
}