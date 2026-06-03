package recommendation_system.model;

public class RecommendationResult {

    private int productId;
    private String productName;
    private double score;

    public RecommendationResult(int productId,
                                String productName,
                                double score) {
        this.productId = productId;
        this.productName = productName;
        this.score = score;
    }

    public int getProductId() {
        return productId;
    }

    public String getProductName() {
        return productName;
    }

    public double getScore() {
        return score;
    }
}
