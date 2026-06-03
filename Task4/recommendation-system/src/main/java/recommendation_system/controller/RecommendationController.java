package recommendation_system.controller;
import recommendation_system.model.RecommendationResult;

import recommendation_system.service.RecommendationService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class RecommendationController {

    private final RecommendationService service;

    public RecommendationController(
            RecommendationService service) {

        this.service = service;
    }

    @GetMapping("/recommend/{userId}")
    public List<RecommendationResult> getRecommendations(
            @PathVariable int userId) {

        return service.recommend(userId);
    }
}
