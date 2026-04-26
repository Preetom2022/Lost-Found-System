import java.util.ArrayList;

public class ItemService {

    // ১. নতুন আইটেম যোগ করা (AddItemUI থেকে কল হয়)
    public static void addItem(String n, String d, String s) {
        // ফরম্যাট: Name | Description | Status | isClaimed
        // trim() ব্যবহার করা হয়েছে যাতে অতিরিক্ত স্পেস ঝামেলা না করে
        String record = n.trim() + "|" + d.trim() + "|" + s.trim() + "|false";
        FileManager.write("items.txt", record);
    }

    // ২. সব আইটেম লিস্ট আকারে পড়া (ViewItemsUI থেকে কল হয়)
    public static ArrayList<Item> getAllItems() {
        ArrayList<Item> list = new ArrayList<>();
        ArrayList<String> lines = FileManager.read("items.txt");

        for (String line : lines) {
            // পাইপ (|) দিয়ে ডাটা আলাদা করা
            String[] d = line.split("\\|");
            if (d.length >= 4) {
                // ডাটা মডেল অবজেক্টে কনভার্ট করা
                String name = d[0];
                String desc = d[1];
                String status = d[2];
                boolean isClaimed = Boolean.parseBoolean(d[3]);
                
                list.add(new Item(name, desc, status, isClaimed));
            }
        }
        return list;
    }

    // ৩. নির্দিষ্ট আইটেমকে ক্লেইমড হিসেবে আপডেট করা
    public static void markAsClaimed(ArrayList<Item> allItems) {
        // পুরো লিস্টটি পুনরায় ফাইলে লিখে আপডেট করা
        FileManager.overwriteItems(allItems);
    }

    // ৪. সার্চ করার লজিক (ভবিষ্যতে কাজে লাগবে)
    public static ArrayList<Item> searchItems(String query) {
        ArrayList<Item> allItems = getAllItems();
        ArrayList<Item> filtered = new ArrayList<>();
        
        for (Item item : allItems) {
            if (item.getName().toLowerCase().contains(query.toLowerCase()) && !item.isClaimed()) {
                filtered.add(item);
            }
        }
        return filtered;
    }
}