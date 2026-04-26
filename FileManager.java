import java.io.*;
import java.util.ArrayList;

public class FileManager {
    // ডাটা ফাইলে যোগ করা (Append mode)
    public static void write(String file, String data) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(file, true))) {
            bw.write(data);
            bw.newLine();
        } catch (IOException e) {
            ExecptionHandler.handle(e);
        }
    }

    // ফাইল থেকে ডাটা পড়া (Safe read)
    public static ArrayList<String> read(String fileName) {
        ArrayList<String> lines = new ArrayList<>();
        File file = new File(fileName);
        if (!file.exists()) return lines;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().length() > 0) {
                    lines.add(line.trim());
                }
            }
        } catch (IOException e) {
            ExecptionHandler.handle(e);
        }
        return lines;
    }
    
    // আইটেম আপডেট করার জন্য (Overwrite mode)
    public static void overwriteItems(ArrayList<Item> items) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("items.txt"))) {
            for (Item i : items) {
                bw.write(i.getName() + "|" + i.getDescription() + "|" + i.getStatus() + "|" + i.isClaimed());
                bw.newLine();
            }
        } catch (IOException e) {
            ExecptionHandler.handle(e);
        }
    }
}