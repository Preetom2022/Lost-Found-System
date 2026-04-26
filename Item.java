public class Item {
    private String name, description, status;
    private boolean isClaimed;

    public Item(String name, String description, String status, boolean isClaimed) {
        this.name = name; this.description = description; this.status = status; this.isClaimed = isClaimed;
    }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public String getStatus() { return status; }
    public boolean isClaimed() { return isClaimed; }
    public void setClaimed(boolean claimed) { isClaimed = claimed; }
}