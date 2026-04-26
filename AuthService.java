import java.io.*;
import java.util.Scanner;

public class AuthService {

    public static String loggedInUser = "";

    // 🔥 LOGIN
    public static boolean login(String username, String password) {

        if (username.isEmpty() || password.isEmpty()) {
            return false;
        }

        try {
            File file = new File("users.txt");

            if (!file.exists()) {
                return false;
            }

            Scanner sc = new Scanner(file);

            while (sc.hasNextLine()) {
                String line = sc.nextLine();
                String[] parts = line.split("\\|");

                if (parts.length == 2) {
                    if (parts[0].trim().equals(username.trim())
                            && parts[1].trim().equals(password.trim())) {

                        loggedInUser = username;
                        sc.close();
                        return true;
                    }
                }
            }

            sc.close();

        } catch (IOException e) {
            e.printStackTrace();
        }

        return false;
    }

    // 🔥 REGISTER
    public static boolean register(String username, String password) {

        if (username.isEmpty() || password.isEmpty()) {
            return false;
        }

        try {
            File file = new File("users.txt");

            if (!file.exists()) {
                file.createNewFile();
            }

            // ❌ duplicate check
            Scanner sc = new Scanner(file);
            while (sc.hasNextLine()) {
                String line = sc.nextLine();
                String[] parts = line.split("\\|");

                if (parts.length == 2) {
                    if (parts[0].trim().equalsIgnoreCase(username.trim())) {
                        sc.close();
                        return false; // user exists
                    }
                }
            }
            sc.close();

            // ✅ save user
            BufferedWriter bw = new BufferedWriter(new FileWriter(file, true));
            bw.write(username + "|" + password);
            bw.newLine();
            bw.close();

            return true;

        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }
}