package imp.socialnetworkingservice.service;

import imp.socialnetworkingservice.model.Post;
import imp.socialnetworkingservice.model.User;
import imp.socialnetworkingservice.strategy.ChronologicalStrategy;
import imp.socialnetworkingservice.strategy.NewsFeedGenerationStrategy;

import java.util.List;

public class NewsFeedService {
    private NewsFeedGenerationStrategy strategy;

    public NewsFeedService() {
        this.strategy = new ChronologicalStrategy(); // Default strategy
    }

    public void setStrategy(NewsFeedGenerationStrategy strategy) {
        this.strategy = strategy;
    }

    public List<Post> getNewsFeed(User user) {
        return strategy.generateFeed(user);
    }
}