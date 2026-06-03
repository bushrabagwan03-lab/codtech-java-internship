package recommendation_system.model;

public class Rating {

    private int userId;
    private int itemId;
    private double rating;

    public Rating(int userId, int itemId, double rating) {
        this.userId = userId;
        this.itemId = itemId;
        this.rating = rating;
    }

    public int getUserId() {
        return userId;
    }

    public int getItemId() {
        return itemId;
    }

    public double getRating() {
        return rating;
    }
}
