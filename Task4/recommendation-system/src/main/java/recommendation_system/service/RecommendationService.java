package recommendation_system.service;

import recommendation_system.model.Product;
import recommendation_system.model.Rating;
import recommendation_system.model.RecommendationResult;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class RecommendationService {


private final List<Rating> ratings = List.of(

        new Rating(1, 101, 5),
        new Rating(1, 102, 3),
        new Rating(1, 103, 4),

        new Rating(2, 101, 4),
        new Rating(2, 102, 5),
        new Rating(2, 104, 3),

        new Rating(3, 101, 2),
        new Rating(3, 103, 5),
        new Rating(3, 104, 5),

        new Rating(4, 102, 5),
        new Rating(4, 103, 3),
        new Rating(4, 104, 4)
);

private final Map<Integer, Product> products = Map.of(
        101, new Product(101, "Laptop"),
        102, new Product(102, "Smartphone"),
        103, new Product(103, "Smart Watch"),
        104, new Product(104, "Wireless Headphones")
);

public List<RecommendationResult> recommend(int userId) {

    Set<Integer> userItems = new HashSet<>();

    for (Rating r : ratings) {
        if (r.getUserId() == userId) {
            userItems.add(r.getItemId());
        }
    }

    Map<Integer, Double> scoreMap = new HashMap<>();

    for (Rating r : ratings) {

        if (userItems.contains(r.getItemId())) {
            continue;
        }

        scoreMap.put(
                r.getItemId(),
                scoreMap.getOrDefault(r.getItemId(), 0.0)
                        + r.getRating()
        );
    }

    List<RecommendationResult> results =
            new ArrayList<>();

    for (Map.Entry<Integer, Double> entry : scoreMap.entrySet()) {

        Product product =
                products.get(entry.getKey());

        results.add(
                new RecommendationResult(
                        product.getProductId(),
                        product.getProductName(),
                        entry.getValue()
                )
        );
    }

    results.sort(
            (a, b) ->
                    Double.compare(
                            b.getScore(),
                            a.getScore()
                    )
    );

    return results;
}


}
