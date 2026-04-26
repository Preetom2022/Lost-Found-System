public class claim {
    private String itemName, claimantName, proof;
    public claim(String itemName, String claimantName, String proof) {
        this.itemName = itemName; this.claimantName = claimantName; this.proof = proof;
    }
    public String getItemName() { return itemName; }
    public String getClaimantName() { return claimantName; }
    public String getProof() { return proof; }
}