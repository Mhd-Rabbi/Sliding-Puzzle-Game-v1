import java.io.*;

public class AuthManager {

    public static boolean register(String u, String p) {
        try {
            FileWriter fw = new FileWriter("Database.txt", true);
            
            fw.write(u + "," + p + ",0,1,0,0,0,0\n");
            fw.close();
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public static User login(String u, String p) {
        try {
            BufferedReader br = new BufferedReader(new FileReader("Database.txt"));
            String line;
            while ((line = br.readLine()) != null) {
                String[] d = line.split(",");
                if (d[0].equals(u) && d[1].equals(p)) {
                    br.close();
                    return new User(
                        d[0], d[1],
                        Integer.parseInt(d[2]),  
                        Integer.parseInt(d[3]),  
                        Integer.parseInt(d[4]),  
                        Integer.parseInt(d[5]),  
                        Integer.parseInt(d[6]),  
                        Integer.parseInt(d[7])   
                    );
                }
            }
            br.close();
        } catch (Exception e) {}
        return null;
    }
}